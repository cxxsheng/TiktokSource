package X;

import android.content.Context;
import android.os.Environment;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.apm.util.ParseUtils;
import com.bytedance.apm.util.TopK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.slardar.config.IConfigManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283730jOy extends AbstractC1283320jOJ {
    public static String D;
    public static String E;
    public TopK<C1283760jP1> A;
    public TopK<C1283760jP1> B;
    public TopK<C1283770jP2> C;
    public boolean h;
    public boolean i;
    public String n;
    public String o;
    public long p;
    public long q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f3120t;
    public boolean u;
    public List<C1283740jOz> v;
    public long j = 524288000;
    public long k = 524288000;
    public int l = 20;

    /* renamed from: m, reason: collision with root package name */
    public long f3119m = 2592000000L;
    public List<String> w = new ArrayList();
    public List<String> x = new ArrayList();
    public final List<String> y = new ArrayList();
    public final List<String> z = new ArrayList();

    @Override // X.AbstractC1283320jOJ
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.AbstractC1283320jOJ
    public final long LJIIIIZZ() {
        return 120000L;
    }

    @Override // X.AbstractC1283320jOJ
    public final void LJ() {
        boolean z = this.b;
        if (!this.h && z) {
            if (D == null) {
                Context context = ApmContext.getContext();
                try {
                    context.getPackageName();
                    D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent();
                    this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
                    E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getParentFile().getAbsolutePath();
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                        this.o = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                    }
                    List<String> list = this.x;
                    if (list != null) {
                        for (String str : list) {
                            if (str.contains("internal")) {
                                ((ArrayList) this.y).add(str.replace("internal", D));
                            } else if (str.contains("external")) {
                                ((ArrayList) this.y).add(str.replace("external", E));
                            }
                        }
                    }
                    List<String> list2 = this.w;
                    if (list2 != null) {
                        for (String str2 : list2) {
                            if (str2.contains("internal")) {
                                ((ArrayList) this.z).add(str2.replace("internal", D));
                            } else if (str2.contains("external")) {
                                ((ArrayList) this.z).add(str2.replace("external", E));
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.per1.StorageCollector", "initPaths", "java/lang/Exception", ProfileManager.VERSION);
                    this.u = true;
                }
            }
            if (this.u) {
                this.h = true;
                return;
            }
            if (this.i) {
                try {
                    LJIIJJI();
                    LJIILJJIL(this.q + this.p, this.s + this.r, Environment.getRootDirectory().getTotalSpace() + Environment.getDataDirectory().getTotalSpace(), Environment.getDataDirectory().getFreeSpace());
                    C0HT7 c0ht7 = C0HT6.LIZ;
                    c0ht7.LIZ.edit().putLong("check_disk_last_time", System.currentTimeMillis()).apply();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm.per1.StorageCollector", "handleUsedStorageNew", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                try {
                    LJIILJJIL(CommonMonitorUtil.getUsedStorageSize(ApmContext.getContext()), CommonMonitorUtil.getUsedCacheSize(ApmContext.getContext()), CommonMonitorUtil.getDiskTotalSize(), Environment.getDataDirectory().getFreeSpace());
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.apm.per1.StorageCollector", "handleUsedStorageOld", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            this.h = true;
            if (this.d) {
                this.d = false;
                AsyncEventManager.getInstance().removeTimeTask(this);
            }
            ActivityLifeObserver.getInstance().unregister(this);
            ((IConfigManager) ServiceManager.getService(IConfigManager.class)).unregisterConfigListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void LJIIJJI() {
        List<C1283740jOz> list;
        boolean z = false;
        int i = 1;
        String[] strArr = {D, E};
        this.v = new ArrayList();
        int i2 = 0;
        do {
            String str = strArr[i2];
            LJIIJ(new File(str), i, i, this.v);
            File file = new File(str);
            C1283750jP0 c1283750jP0 = new C1283750jP0(this);
            c1283750jP0.LIZ = str;
            c1283750jP0.LIZIZ = new C1283750jP0(this);
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                c1283750jP0.LIZLLL = fileArrListFiles.length;
                LinkedList linkedList = new LinkedList();
                linkedList.offer(c1283750jP0);
                while (!linkedList.isEmpty()) {
                    int size = linkedList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        C1283750jP0 c1283750jP02 = (C1283750jP0) linkedList.poll();
                        if (c1283750jP02 != null) {
                            String str2 = c1283750jP02.LIZ;
                            File file2 = new File(str2);
                            if (!file2.exists() || ((ArrayList) this.y).contains(str2)) {
                                c1283750jP02.LIZIZ.LIZLLL -= i;
                            } else if (file2.isFile()) {
                                long length = file2.length();
                                if (length > 0) {
                                    if (ApmContext.isDebugMode()) {
                                        String[] strArr2 = new String[i];
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("appendExceptionFileQueue: path: ");
                                        sb.append(str2);
                                        sb.append(", size: ");
                                        sb.append(length);
                                        strArr2[z ? 1 : 0] = StringBuilderCache.release(sb);
                                        Logger.d("MonitorStorage", strArr2);
                                    }
                                    if (length <= 17179869184L) {
                                        if (this.A == null) {
                                            this.A = new TopK<>(this.l);
                                        }
                                        this.A.add(new C1283760jP1(str2, length, i));
                                    }
                                }
                                C1283750jP0 c1283750jP03 = c1283750jP02.LIZIZ;
                                if (c1283750jP03 != null) {
                                    c1283750jP03.LIZ(length);
                                    if (!c1283750jP02.LIZIZ.LJFF) {
                                        long jCurrentTimeMillis = System.currentTimeMillis() - file2.lastModified();
                                        if (jCurrentTimeMillis >= this.f3119m && jCurrentTimeMillis < 62899200000L && jCurrentTimeMillis > 0) {
                                            LJIIIZ(z ? 1 : 0, length, jCurrentTimeMillis, str2);
                                        }
                                    }
                                }
                            } else {
                                File[] fileArrListFiles2 = file2.listFiles();
                                if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                                    c1283750jP02.LIZLLL = fileArrListFiles2.length;
                                    for (File file3 : fileArrListFiles2) {
                                        C1283750jP0 c1283750jP04 = new C1283750jP0(this);
                                        c1283750jP04.LIZIZ = c1283750jP02;
                                        c1283750jP04.LIZ = file3.getAbsolutePath();
                                        if (file3.isDirectory() && !c1283750jP02.LJFF) {
                                            long jCurrentTimeMillis2 = System.currentTimeMillis() - file3.lastModified();
                                            if (jCurrentTimeMillis2 >= this.f3119m && jCurrentTimeMillis2 < 62899200000L && jCurrentTimeMillis2 > 0) {
                                                c1283750jP04.LJFF = true;
                                                c1283750jP04.LJI = jCurrentTimeMillis2;
                                            }
                                        }
                                        linkedList.offer(c1283750jP04);
                                    }
                                } else {
                                    c1283750jP02.LIZIZ.LIZ(0L);
                                }
                            }
                        }
                        i3++;
                        z = false;
                        i = 1;
                    }
                }
            }
            i2++;
        } while (i2 < 2);
        List<String> list2 = this.z;
        if (list2 != null && ((ArrayList) list2).size() > 0) {
            Iterator it = ((ArrayList) this.z).iterator();
            while (it.hasNext()) {
                LJIIJ(new File((String) it.next()), i, z, this.v);
            }
        }
        Iterator it2 = ((ArrayList) this.v).iterator();
        while (it2.hasNext()) {
            C1283740jOz c1283740jOz = (C1283740jOz) it2.next();
            if (LiveAudienceAvatarConfig.DEFAULT.equals(c1283740jOz.LJ) && (list = c1283740jOz.LJFF) != null) {
                ArrayList arrayList = (ArrayList) list;
                if (!arrayList.isEmpty()) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        c1283740jOz.LIZIZ += ((C1283740jOz) it3.next()).LIZIZ;
                    }
                }
            }
        }
    }

    public final boolean LJIILIIL(C1283740jOz c1283740jOz) {
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            if (c1283740jOz.LIZ.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public C1283730jOy(boolean z) {
        this.f3120t = z;
        this.e = "disk";
    }

    public static long LJIIL(File file) {
        File[] fileArrListFiles;
        long length;
        long j = 0;
        try {
            fileArrListFiles = file.listFiles();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.StorageCollector", "gfol2si", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                length = LJIIL(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    @Override // X.AbstractC1283320jOJ
    public final void LIZ(JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject.optBoolean("dump_switch", true);
        this.i = zOptBoolean;
        if (zOptBoolean) {
            long jCurrentTimeMillis = System.currentTimeMillis() - C0HT6.LIZ.LIZ.getLong("check_disk_last_time", 0L);
            if (jCurrentTimeMillis < 86400000 && jCurrentTimeMillis > 0) {
                this.h = true;
            }
            if (jSONObject.optInt("dump_threshold") > 0) {
                this.j = jSONObject.optInt("dump_threshold") * 1024 * 1024;
            }
            if (jSONObject.optInt("abnormal_folder_size") > 0) {
                this.k = jSONObject.optInt("abnormal_folder_size") * 1024 * 1024;
            }
            if (jSONObject.optInt("dump_top_count") > 0) {
                this.l = jSONObject.optInt("dump_top_count");
            }
            if (jSONObject.optInt("outdated_days") > 0) {
                this.f3119m = jSONObject.optInt("outdated_days") * 86400000;
            }
            this.w = ParseUtils.parseMapList(jSONObject, "disk_customed_paths");
            this.x = ParseUtils.parseList(jSONObject, "ignored_relative_paths");
        }
        if (jSONObject.optBoolean("enable_collect_apm6", false)) {
            this.h = true;
        }
        if (this.f3120t && !this.f && !this.h) {
            this.h = true;
        }
    }

    public final void LJIIIZ(final int i, final long j, final long j2, final String str) {
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendutdatedFileQueue: path: ");
            sb.append(str);
            sb.append(", size: ");
            sb.append(j);
            Logger.d("MonitorStorage", StringBuilderCache.release(sb));
        }
        if (j >= 102400 && j <= 17179869184L) {
            if (this.C == null) {
                this.C = new TopK<>(this.l);
            }
            this.C.add(new C1283760jP1(i, j, j2, str) { // from class: X.0jP2
                public final String d;
                public final long e;
                public final int f;
                public final long g;

                @Override // X.C1283760jP1
                public final JSONObject LIZIZ() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        String strReplace = this.d;
                        if (strReplace.contains(C1283730jOy.D)) {
                            strReplace = strReplace.replace(C1283730jOy.D, "internal");
                        } else if (strReplace.contains(C1283730jOy.E)) {
                            strReplace = strReplace.replace(C1283730jOy.E, "external");
                        }
                        jSONObject.put("name", strReplace);
                        jSONObject.put("size", this.e);
                        int i2 = this.f;
                        if (i2 > 0) {
                            jSONObject.put("num", i2);
                        }
                        jSONObject.put("outdate_interval", this.g);
                        return jSONObject;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.per1.StorageCollector$OutdatedNode", "tjson", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }

                @Override // X.C1283760jP1, java.lang.Comparable
                public final int compareTo(Object obj) {
                    long j3 = this.g;
                    long j4 = ((C1283770jP2) obj).g;
                    if (j3 == j4) {
                        return 0;
                    }
                    if (j3 > j4) {
                        return 1;
                    }
                    return -1;
                }

                {
                    this.d = str;
                    this.e = j;
                    this.f = i;
                    this.g = j2;
                }
            });
        }
    }

    public final void LJIIJ(File file, int i, boolean z, List<C1283740jOz> list) {
        if (i <= 2 && file.exists()) {
            if (!((ArrayList) this.y).contains(file.getAbsolutePath())) {
                if (file.isDirectory()) {
                    if (z) {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null && file2.exists()) {
                                    if (!((ArrayList) this.y).contains(file2.getAbsolutePath())) {
                                        C1283740jOz c1283740jOz = new C1283740jOz();
                                        c1283740jOz.LIZLLL = file2.isDirectory();
                                        c1283740jOz.LIZ = file2.getAbsolutePath();
                                        if (file2.isDirectory()) {
                                            ArrayList arrayList = new ArrayList();
                                            c1283740jOz.LJFF = arrayList;
                                            if (i == 2) {
                                                c1283740jOz.LIZIZ = LJIIL(file2);
                                            }
                                            LJIIJ(file2, i + 1, z, arrayList);
                                            list.add(c1283740jOz);
                                        } else {
                                            c1283740jOz.LIZIZ = file2.length();
                                            list.add(c1283740jOz);
                                        }
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    C1283740jOz c1283740jOz2 = new C1283740jOz();
                    c1283740jOz2.LIZLLL = true;
                    c1283740jOz2.LJ = "custom";
                    c1283740jOz2.LIZ = file.getAbsolutePath();
                    c1283740jOz2.LIZIZ = LJIIL(file);
                    list.add(c1283740jOz2);
                    return;
                }
                C1283740jOz c1283740jOz3 = new C1283740jOz();
                c1283740jOz3.LIZLLL = false;
                c1283740jOz3.LIZ = file.getAbsolutePath();
                c1283740jOz3.LIZIZ = file.length();
                if (!z) {
                    c1283740jOz3.LJ = "custom";
                }
                list.add(c1283740jOz3);
            }
        }
    }

    public final void LJIILJJIL(long j, long j2, long j3, long j4) throws JSONException {
        long j5;
        try {
            if (ApmContext.isDebugMode()) {
                String str = DebugLogger.TAG_PERF;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disk: data: ");
                sb.append(j);
                sb.append(" , cache: ");
                sb.append(j2);
                sb.append(" , total: ");
                sb.append(j3);
                sb.append(" , free: ");
                sb.append(j4);
                Logger.i(str, StringBuilderCache.release(sb));
            }
            long j6 = 17179869184L;
            if (j > 17179869184L) {
                j5 = 17179869184L;
            } else {
                j5 = j;
            }
            if (j2 <= 17179869184L) {
                j6 = j2;
            }
            JSONObject jSONObject = new JSONObject();
            if (j > 0) {
                jSONObject.put("data", j5);
            }
            if (j2 > 0) {
                jSONObject.put("cache", j6);
            }
            if (j3 > 0) {
                jSONObject.put("total", j3 / 1073741824);
            }
            if (j4 > 0) {
                jSONObject.put("rom_free", j4 / 1073741824);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (this.i && j5 > this.j) {
                if (this.A != null) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = this.A.sortedList().iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObjectLIZIZ = ((C1283760jP1) it.next()).LIZIZ();
                        if (jSONObjectLIZIZ != null) {
                            jSONArray.put(jSONObjectLIZIZ);
                        }
                    }
                    jSONObject2.put("top_usage", jSONArray);
                }
                if (this.B != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = this.B.sortedList().iterator();
                    while (it2.hasNext()) {
                        JSONObject jSONObjectLIZIZ2 = ((C1283760jP1) it2.next()).LIZIZ();
                        if (jSONObjectLIZIZ2 != null) {
                            jSONArray2.put(jSONObjectLIZIZ2);
                        }
                    }
                    jSONObject2.put("exception_folders", jSONArray2);
                }
                if (this.C != null) {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it3 = this.C.sortedList().iterator();
                    while (it3.hasNext()) {
                        JSONObject jSONObjectLIZIZ3 = ((C1283770jP2) it3.next()).LIZIZ();
                        if (jSONObjectLIZIZ3 != null) {
                            jSONArray3.put(jSONObjectLIZIZ3);
                        }
                    }
                    jSONObject2.put("outdated_files", jSONArray3);
                }
                List<C1283740jOz> list = this.v;
                if (list != null && !((ArrayList) list).isEmpty()) {
                    BigDecimal bigDecimal = new BigDecimal(j5);
                    JSONArray jSONArray4 = new JSONArray();
                    Iterator it4 = ((ArrayList) this.v).iterator();
                    while (it4.hasNext()) {
                        C1283740jOz c1283740jOz = (C1283740jOz) it4.next();
                        if (LJIILIIL(c1283740jOz)) {
                            c1283740jOz.LIZJ = 0.0f;
                        } else {
                            c1283740jOz.LIZJ = (float) new BigDecimal(c1283740jOz.LIZIZ).divide(bigDecimal, 4, 4).doubleValue();
                        }
                        List<C1283740jOz> list2 = c1283740jOz.LJFF;
                        if (list2 != null) {
                            ArrayList arrayList = (ArrayList) list2;
                            if (arrayList.size() > 0) {
                                Iterator it5 = arrayList.iterator();
                                while (it5.hasNext()) {
                                    C1283740jOz c1283740jOz2 = (C1283740jOz) it5.next();
                                    if (LJIILIIL(c1283740jOz2)) {
                                        c1283740jOz2.LIZJ = 0.0f;
                                    } else {
                                        c1283740jOz2.LIZJ = (float) new BigDecimal(c1283740jOz2.LIZIZ).divide(bigDecimal, 4, 4).doubleValue();
                                    }
                                }
                            }
                        }
                        jSONArray4.put(c1283740jOz.LIZ());
                    }
                    jSONObject2.put("disk_info", jSONArray4);
                }
                this.A = null;
                this.B = null;
                this.C = null;
                this.v = null;
            }
            LJI(new PerfData("disk", "storageUsed", jSONObject, null, jSONObject2, 0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.StorageCollector", "send", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
