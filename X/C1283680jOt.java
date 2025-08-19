package X;

import android.app.Application;
import android.app.usage.StorageStatsManager;
import android.os.Build;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.TopK;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283680jOt {
    public static final C1283680jOt LJIILJJIL = new C1283680jOt();
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public volatile boolean LJ;
    public List<String> LJFF;
    public List<String> LJI;
    public List<String> LJII;
    public boolean LJIIIIZZ;
    public C1283610jOm LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;

    public final long LJFF() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Application application = C1284350jPy.LIZIZ;
                String packageName = application.getPackageName();
                return ((StorageStatsManager) application.getSystemService("storagestats")).queryStatsForUid(((StorageManager) application.getSystemService("storage")).getUuidForPath(new File(application.getDataDir().getParent(), packageName)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(application.getPackageManager(), packageName, 128).uid).getAppBytes();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.dis4.DiskStatistics", "getAppUsage", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            long jLJII = LJII(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(C1284350jPy.LIZIZ.getPackageManager(), C1284350jPy.LIZIZ.getPackageName(), 0).sourceDir).getParentFile());
            long jLJII2 = 0;
            for (File file : C1284350jPy.LIZIZ.getApplicationContext().getExternalMediaDirs()) {
                jLJII2 += LJII(file);
            }
            return jLJII + jLJII2 + this.LJIIJ + this.LJIIJJI;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.dis4.DiskStatistics", "getAppUsage", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1283680jOt.LJIIIIZZ():android.util.Pair");
    }

    public final boolean LJIIIZ(File file) {
        if (!ListUtils.LIZIZ(this.LJFF)) {
            return this.LJFF.contains(file.getAbsolutePath());
        }
        return false;
    }

    public final boolean LJIIJ(C1283690jOu c1283690jOu) {
        Iterator<String> it = this.LJFF.iterator();
        while (it.hasNext()) {
            if (c1283690jOu.LIZ.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static JSONArray LJ(TopK topK) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = topK.sortedList().iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectLIZJ = ((C1283700jOv) it.next()).LIZJ();
            if (jSONObjectLIZJ != null) {
                jSONArray.put(jSONObjectLIZJ);
            }
        }
        return jSONArray;
    }

    public static long LJII(File file) {
        File[] fileArrListFiles;
        long length;
        long j = 0;
        try {
            fileArrListFiles = file.listFiles();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.dis4.DiskStatistics", "gfol2si", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                length = LJII(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    public final void LIZJ(List<C1283720jOx> list) {
        if (ListUtils.LIZIZ(list)) {
            return;
        }
        for (C1283720jOx c1283720jOx : list) {
            if (TextUtils.equals(c1283720jOx.LIZ, this.LIZ)) {
                this.LJIIJ = c1283720jOx.LIZJ;
            } else if (TextUtils.equals(c1283720jOx.LIZ, this.LIZJ)) {
                this.LJIIJJI = c1283720jOx.LIZJ;
            } else if (TextUtils.equals(c1283720jOx.LIZ, this.LIZIZ)) {
                this.LJIIL = c1283720jOx.LIZJ;
            } else if (TextUtils.equals(c1283720jOx.LIZ, this.LIZLLL)) {
                this.LJIILIIL = c1283720jOx.LIZJ;
            }
        }
    }

    public final String LJI(String str) {
        if (!ListUtils.LIZIZ(this.LJII) && str != null) {
            Iterator<String> it = this.LJII.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (str.startsWith(next)) {
                    if (next != null && str != null) {
                        String strReplaceAll = str.substring(next.length()).replaceAll("[^/]", "*");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(next);
                        sb.append(strReplaceAll);
                        return StringBuilderCache.release(sb);
                    }
                }
            }
        }
        return null;
    }

    public final List<String> LJIIL(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (ListUtils.LIZIZ(list)) {
            return arrayList;
        }
        for (String str : list) {
            if (str.contains("internal")) {
                arrayList.add(str.replace("internal", this.LIZ));
            } else if (str.contains("external")) {
                arrayList.add(str.replace("external", this.LIZJ));
            }
        }
        return arrayList;
    }

    public final long LIZ(File file, List<C1283690jOu> list) {
        long jLIZ = 0;
        if (file != null && file.exists() && !LJIIIZ(file)) {
            if (file.isFile()) {
                long length = file.length();
                if (length < this.LJIIIZ.LIZLLL) {
                    return length;
                }
                C1283690jOu c1283690jOu = new C1283690jOu(this);
                c1283690jOu.LIZLLL = false;
                c1283690jOu.LIZ = file.getAbsolutePath();
                c1283690jOu.LIZIZ = length;
                ((ArrayList) list).add(c1283690jOu);
                return length;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                C1283690jOu c1283690jOu2 = new C1283690jOu(this);
                c1283690jOu2.LIZLLL = file.isDirectory();
                c1283690jOu2.LIZ = file.getAbsolutePath();
                ArrayList arrayList = new ArrayList();
                c1283690jOu2.LJFF = arrayList;
                ((ArrayList) list).add(c1283690jOu2);
                for (File file2 : fileArrListFiles) {
                    if (file2 != null && file2.exists() && !LJIIIZ(file2)) {
                        jLIZ += LIZ(file2, arrayList);
                    }
                }
                c1283690jOu2.LIZIZ = jLIZ;
            }
        }
        return jLIZ;
    }

    public final JSONArray LIZLLL(long j, List list) {
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty()) {
            BigDecimal bigDecimal = new BigDecimal(j);
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1283690jOu c1283690jOu = (C1283690jOu) it.next();
                if (LJIIJ(c1283690jOu)) {
                    c1283690jOu.LIZJ = 0.0f;
                } else {
                    c1283690jOu.LIZJ = (float) new BigDecimal(c1283690jOu.LIZIZ).divide(bigDecimal, 4, 4).doubleValue();
                }
                List<C1283690jOu> list2 = c1283690jOu.LJFF;
                if (list2 != null) {
                    ArrayList arrayList2 = (ArrayList) list2;
                    if (arrayList2.size() > 0) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            C1283690jOu c1283690jOu2 = (C1283690jOu) it2.next();
                            if (LJIIJ(c1283690jOu2)) {
                                c1283690jOu2.LIZJ = 0.0f;
                            } else {
                                c1283690jOu2.LIZJ = (float) new BigDecimal(c1283690jOu2.LIZIZ).divide(bigDecimal, 4, 4).doubleValue();
                            }
                        }
                    }
                }
                jSONArray.put(c1283690jOu.LIZIZ());
            }
            return jSONArray;
        }
        return null;
    }

    public static Method LJIIJJI(Class cls, String str, Class<?>... clsArr) throws SecurityException {
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), cls, new Object[]{str, clsArr});
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.dis4.DiskStatistics", "reflectHideMethod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final List<C1283720jOx> LIZIZ(String str, TopK<C1283700jOv> topK, TopK<C1283700jOv> topK2, TopK<C1283700jOv> topK3, List<String> list) {
        long j;
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        C1283720jOx c1283720jOx = new C1283720jOx(this);
        c1283720jOx.LIZ = str;
        c1283720jOx.LIZIZ = new C1283720jOx(this);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            ArrayList arrayList2 = (ArrayList) list;
            if (arrayList2.contains(file.getAbsolutePath())) {
                arrayList.add(c1283720jOx);
                arrayList2.remove(file.getAbsolutePath());
            }
            c1283720jOx.LIZLLL = fileArrListFiles.length;
            LinkedList linkedList = new LinkedList();
            linkedList.offer(c1283720jOx);
            while (!linkedList.isEmpty()) {
                int size = linkedList.size();
                for (int i = 0; i < size; i++) {
                    C1283720jOx c1283720jOx2 = (C1283720jOx) linkedList.poll();
                    if (c1283720jOx2 != null) {
                        String str2 = c1283720jOx2.LIZ;
                        File file2 = new File(str2);
                        if (!file2.exists() || LJIIIZ(file2)) {
                            c1283720jOx2.LIZIZ.LIZLLL--;
                        } else if (file2.isFile()) {
                            long length = file2.length();
                            if (length >= 0 && length <= 17179869184L) {
                                j = 0;
                                topK.add(new C1283700jOv(this, str2, length, 1));
                            } else {
                                j = 0;
                            }
                            C1283720jOx c1283720jOx3 = c1283720jOx2.LIZIZ;
                            if (c1283720jOx3 != null) {
                                c1283720jOx3.LIZ(length, topK3, topK2);
                                if (!c1283720jOx2.LIZIZ.LJFF) {
                                    long jCurrentTimeMillis = System.currentTimeMillis() - file2.lastModified();
                                    if (jCurrentTimeMillis >= this.LJIIIZ.LJIIIIZZ && jCurrentTimeMillis < 62899200000L && jCurrentTimeMillis > j && length >= 104857600 && length <= 17179869184L) {
                                        topK3.add(new C1283710jOw(this, str2, size, 0, jCurrentTimeMillis));
                                    }
                                }
                            }
                        } else {
                            if (arrayList2.contains(file2.getAbsolutePath())) {
                                arrayList.add(c1283720jOx2);
                                arrayList2.remove(file2.getAbsolutePath());
                            }
                            File[] fileArrListFiles2 = file2.listFiles();
                            if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                                c1283720jOx2.LIZLLL = fileArrListFiles2.length;
                                for (File file3 : fileArrListFiles2) {
                                    C1283720jOx c1283720jOx4 = new C1283720jOx(this);
                                    c1283720jOx4.LIZIZ = c1283720jOx2;
                                    c1283720jOx4.LIZ = file3.getAbsolutePath();
                                    if (file3.isDirectory() && !c1283720jOx2.LJFF) {
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() - file3.lastModified();
                                        if (jCurrentTimeMillis2 >= this.LJIIIZ.LJIIIIZZ && jCurrentTimeMillis2 < 62899200000L && jCurrentTimeMillis2 > 0) {
                                            c1283720jOx4.LJFF = true;
                                        }
                                    }
                                    linkedList.offer(c1283720jOx4);
                                }
                            } else {
                                c1283720jOx2.LIZIZ.LIZ(0L, topK3, topK2);
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }
}
