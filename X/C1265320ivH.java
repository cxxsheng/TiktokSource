package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.crash.NativeCrashSummary;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.FilenameFilter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265320ivH {
    public static C1265320ivH LJI;
    public static boolean LJII;
    public final ConcurrentHashMap<String, C1265460ivV> LIZ;
    public final File LIZIZ;
    public boolean LIZJ;
    public volatile boolean LIZLLL;
    public final FileObserverC1265890iwC LJ;
    public final File LJFF;

    public static C1265320ivH LJ() {
        synchronized (C1265320ivH.class) {
            if (LJI == null) {
                LJI = new C1265320ivH();
            }
        }
        return LJI;
    }

    public final int LJIIJ() {
        try {
            this.LJFF.createNewFile();
            return NativeBridge.LJIIZILJ(this.LJFF.getAbsolutePath());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "loc2fi", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static void LJIIJJI() {
        if (LIZ("/monitor/collect/c/crash")) {
            C1265070ius.LJIIJ = true;
            C1265220iv7.LJI = true;
            C1264050itE.LIZJ = true;
            C1264170itQ.LIZ = true;
            C1264140itN.LIZ = true;
        } else {
            C1265070ius.LJIIJ = false;
            C1264050itE.LIZJ = false;
            C1264170itQ.LIZ = false;
            C1264140itN.LIZ = false;
            C1265220iv7.LJI = false;
        }
        RunnableC1264070itG.h = LIZ("/monitor/collect/c/exception");
        NativeBridge.LJJJJLI(LIZ("/monitor/collect/c/native_bin_crash") ? 1 : 0);
    }

    public final void LJIILIIL() {
        try {
            synchronized (this) {
                if (this.LIZ.size() > 0) {
                    this.LIZ.clear();
                    LJIIJJI();
                    LJIJ();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "restoreAllNetworkState", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C1265320ivH() {
        File file = new File(C1264990iuk.LJFF(), "network_disaster");
        C1265480ivX.LIZJ(file);
        File file2 = new File(file, "networkStatef");
        this.LIZIZ = file2;
        this.LIZ = new ConcurrentHashMap<>();
        this.LIZJ = false;
        this.LIZLLL = false;
        try {
            this.LJ = new FileObserverC1265890iwC(this, file2.getAbsolutePath());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LJFF = new File(file, "disasterLock");
    }

    public final void LJIJ() {
        synchronized (this.LIZ) {
            JSONArray jSONArray = new JSONArray();
            try {
                for (Map.Entry<String, C1265460ivV> entry : this.LIZ.entrySet()) {
                    if (entry != null) {
                        jSONArray.put(entry.getValue().LIZIZ());
                    }
                }
                if (jSONArray.length() <= 0) {
                    this.LIZ.clear();
                    LJIIJJI();
                    LJIJJLI(null);
                } else {
                    LJIJJLI(jSONArray);
                    jSONArray.toString();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "syncNetworkStateToFile", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZ.clear();
                LJIIJJI();
                LJIJJLI(null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        r3 = com.bytedance.crash.util.FileUtils.LIZIZ(r9.LIZIZ);
        com.bytedance.crash.jni.NativeBridge.LJJLIIIJ(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            r9 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "c.b.cr.up.NetworkDisasterManager"
            java.io.File r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> L79
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L70
            java.io.File r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> L79
            long r3 = r0.length()     // Catch: java.lang.Throwable -> L79
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L70
            java.lang.String r3 = ""
            r8 = 0
            r2 = 0
        L1e:
            int r2 = r2 + 1
            int r1 = r9.LJIIJ()     // Catch: java.lang.Throwable -> L3a
            if (r1 <= 0) goto L30
            java.io.File r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> L3a
            java.lang.String r3 = com.bytedance.crash.util.FileUtils.LIZIZ(r0)     // Catch: java.lang.Throwable -> L3a
            com.bytedance.crash.jni.NativeBridge.LJJLIIIJ(r1)     // Catch: java.lang.Throwable -> L3a
            goto L40
        L30:
            r0 = 50
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Throwable -> L3a
            r0 = 10
            if (r2 < r0) goto L1e
            goto L40
        L3a:
            r1 = move-exception
            java.lang.String r0 = "reaffi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r6, r7)     // Catch: java.lang.Throwable -> L79
        L40:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L79
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L79
            r4.toString()     // Catch: java.lang.Throwable -> L79
        L48:
            int r0 = r4.length()     // Catch: java.lang.Throwable -> L79
            if (r8 >= r0) goto L8b
            org.json.JSONObject r3 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r4, r8)     // Catch: java.lang.Throwable -> L79
            java.util.Iterator r0 = r3.keys()     // Catch: java.lang.Throwable -> L79
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L79
            X.0ivV r1 = new X.0ivV     // Catch: java.lang.Throwable -> L79
            org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r3, r2)     // Catch: java.lang.Throwable -> L79
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L79
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ivV> r0 = r9.LIZ     // Catch: java.lang.Throwable -> L79
            r0.put(r2, r1)     // Catch: java.lang.Throwable -> L79
            LJIIJJI()     // Catch: java.lang.Throwable -> L79
            int r8 = r8 + 1
            goto L48
        L70:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ivV> r0 = r9.LIZ     // Catch: java.lang.Throwable -> L79
            r0.clear()     // Catch: java.lang.Throwable -> L79
            LJIIJJI()     // Catch: java.lang.Throwable -> L79
            return
        L79:
            r1 = move-exception
            java.lang.String r0 = "syncNetworkStateFromFile"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r6, r7)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ivV> r0 = r9.LIZ
            r0.clear()
            LJIIJJI()
            r0 = 0
            r9.LJIJJLI(r0)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265320ivH.LJIIZILJ():void");
    }

    public final int LJI(String str) {
        synchronized (this) {
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            C1265460ivV c1265460ivV = this.LIZ.get(str);
            if (c1265460ivV == null) {
                return 0;
            }
            return c1265460ivV.LJ;
        }
    }

    public static boolean LIZ(String str) {
        C1265320ivH c1265320ivHLJ = LJ();
        if (c1265320ivHLJ != null && c1265320ivHLJ.LIZ.size() > 0 && !LJII) {
            String appId = null;
            try {
                if (TextUtils.isEmpty(null)) {
                    appId = MonitorManager.getAppMonitor().getAppId();
                }
                int iLJI = c1265320ivHLJ.LJI(LJFF(appId, str));
                if (iLJI == 4 || iLJI == 5) {
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "checkDropDataInner", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static List<File> LJIIIZ(final String str) {
        File file;
        File[] fileArrListFiles;
        C1265010ium c1265010ium = C1265010ium.LJ;
        if (c1265010ium == null || (file = c1265010ium.LIZ) == null || (fileArrListFiles = file.listFiles()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.listFiles(new FilenameFilter() { // from class: X.0ixT
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str2) {
                    return str2.endsWith(str);
                }
            }) == null) {
                return null;
            }
            arrayList.add(file2);
        }
        return arrayList;
    }

    public final void LJIILJJIL(String str) {
        synchronized (this) {
            try {
            } finally {
            }
            if (this.LIZ.containsKey(str)) {
                this.LIZ.remove(str);
                LJIIJJI();
                LJIJ();
            }
        }
    }

    public static void LIZJ(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (new URL(NetConfig.getJavaCrashUploadUrl()).getPath().equals(str)) {
                LIZLLL(CrashType.JAVA);
                LIZLLL(CrashType.ANR);
            } else {
                if (new URL(NetConfig.getLaunchCrashUploadUrl()).getPath().equals(str)) {
                    C1266080iwV.LIZ();
                    File file = C1264470itu.LIZLLL.LIZIZ;
                    if (file != null) {
                        FileUtils.deleteFile(file);
                    }
                    LIZLLL(CrashType.LAUNCH);
                    return;
                }
                if (new URL(NetConfig.getNativeCrashUploadUrl()).getPath().equals(str)) {
                    LIZLLL(CrashType.NATIVE);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "deleteCrashLog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String LJII(URL url) {
        String strDecode = "";
        try {
            String query = url.getQuery();
            if (query != null && query.contains("&") && query.contains("=")) {
                for (String str : query.split("&")) {
                    String[] strArrSplit = str.split("=");
                    if (strArrSplit != null && strArrSplit.length >= 2) {
                        try {
                            if (URLDecoder.decode(strArrSplit[0], "UTF-8").equals("aid")) {
                                strDecode = URLDecoder.decode(strArrSplit[1], "UTF-8");
                                return strDecode;
                            }
                            continue;
                        } catch (UnsupportedEncodingException e) {
                            CatcherTrace.reportThrowable(e, "c.b.cr.up.NetworkDisasterManager", "gqp", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "gqp", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return strDecode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r3 == 0) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJIIIIZZ(X.C1265460ivV r10) {
        /*
            r9 = this;
            long r1 = java.lang.System.currentTimeMillis()
            long r5 = r10.LIZLLL
            int r4 = r10.LJ
            r7 = 0
            r0 = 1
            if (r4 != r0) goto L14
            long r3 = r10.LJII
        Lf:
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 != 0) goto L29
        L13:
            return r7
        L14:
            r0 = 3
            r3 = 5
            if (r4 == r0) goto L1d
            r0 = 4
            if (r4 == r0) goto L1d
            if (r4 != r3) goto L13
        L1d:
            r3 = 0
            int r0 = r10.LJI
            if (r0 <= 0) goto L2f
            r3 = r0
            r0 = 6
            if (r3 <= r0) goto L2f
            r3 = 1800000(0x1b7740, double:8.89318E-318)
        L29:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L62
            monitor-enter(r9)
            goto L37
        L2f:
            int r0 = r3 * 5
            int r0 = r0 * 60
            int r0 = r0 * 1000
            long r3 = (long) r0
            goto Lf
        L37:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ivV> r0 = r9.LIZ     // Catch: java.lang.Throwable -> L5b
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L5b
            java.util.Iterator r5 = r0.iterator()     // Catch: java.lang.Throwable -> L5b
        L41:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L59
            java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> L5b
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L41
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L5b
            X.0ivV r0 = (X.C1265460ivV) r0     // Catch: java.lang.Throwable -> L5b
            r0.LIZ(r1)     // Catch: java.lang.Throwable -> L5b
            goto L41
        L59:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L5b
            goto L5e
        L5b:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L5b
            throw r0
        L5e:
            r9.LJIJ()
            r5 = r1
        L62:
            long r1 = r1 - r5
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L69
            long r7 = r3 - r1
        L69:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265320ivH.LJIIIIZZ(X.0ivV):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r1 <= 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        com.bytedance.crash.jni.NativeBridge.LJJLIIIJ(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if (r2 < 50) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        if (r6.LIZLLL == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        java.lang.Thread.sleep(20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        r6.LIZLLL = true;
        com.bytedance.crash.util.FileUtils.LJFF(r6.LIZIZ, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(org.json.JSONArray r7) {
        /*
            r6 = this;
            r3 = 1
            r5 = 0
            r2 = 0
        L3:
            int r2 = r2 + 1
            int r1 = r6.LJIIJ()     // Catch: java.lang.Throwable -> L24
            r0 = -1
            if (r1 != r0) goto L16
            r0 = 50
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Throwable -> L24
            r0 = 20
            if (r2 >= r0) goto L37
            goto L3
        L16:
            r6.LIZLLL = r3     // Catch: java.lang.Throwable -> L24
            java.io.File r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L24
            com.bytedance.crash.util.FileUtils.LJFF(r0, r7)     // Catch: java.lang.Throwable -> L24
            if (r1 <= 0) goto L22
            com.bytedance.crash.jni.NativeBridge.LJJLIIIJ(r1)     // Catch: java.lang.Throwable -> L24
        L22:
            r2 = 0
            goto L3a
        L24:
            r4 = move-exception
            java.lang.String r3 = "c.b.cr.up.NetworkDisasterManager"
            java.lang.String r2 = "wrtfi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L37
        L31:
            int r2 = r2 + 1
            r0 = 50
            if (r2 < r0) goto L3a
        L37:
            r6.LIZLLL = r5
            return
        L3a:
            boolean r0 = r6.LIZLLL     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L37
            r0 = 20
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Throwable -> L24
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265320ivH.LJIJJLI(org.json.JSONArray):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static void LIZLLL(CrashType crashType) {
        ?? arrayList;
        if (crashType == CrashType.JAVA) {
            List<File> listLJIIIZ = LJIIIZ(C1265330ivI.c);
            if (listLJIIIZ != null) {
                arrayList = new ArrayList();
                Iterator it = ((ArrayList) listLJIIIZ).iterator();
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (!new File(file, "launch").exists()) {
                        arrayList.add(file);
                    }
                }
            } else {
                return;
            }
        } else if (crashType == CrashType.LAUNCH) {
            List<File> listLJIIIZ2 = LJIIIZ(C1265330ivI.c);
            if (listLJIIIZ2 != null) {
                arrayList = new ArrayList();
                Iterator it2 = ((ArrayList) listLJIIIZ2).iterator();
                while (it2.hasNext()) {
                    File file2 = (File) it2.next();
                    if (new File(file2, "launch").exists()) {
                        arrayList.add(file2);
                    }
                }
            } else {
                return;
            }
        } else {
            if (crashType == CrashType.NATIVE) {
                arrayList = LJIIIZ(NativeCrashSummary.FILE_NAME);
            } else if (crashType == CrashType.ANR) {
                arrayList = LJIIIZ(C1265240iv9.f);
            } else {
                return;
            }
            if (arrayList == 0) {
                return;
            }
        }
        if (arrayList.size() > 0) {
            for (File file3 : arrayList) {
                if (!file3.isFile()) {
                    FileUtils.deleteFile(file3);
                }
            }
        }
    }

    public static String LJFF(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static void LJIJI(URL url, C0IPV c0ipv) {
        C1265320ivH c1265320ivHLJ = LJ();
        if (c1265320ivHLJ != null && !LJII && url != null) {
            url.toString();
            try {
                String strLJII = LJII(url);
                String path = url.getPath();
                if (TextUtils.isEmpty(strLJII)) {
                    return;
                }
                c1265320ivHLJ.LJIJJ(strLJII, path, c0ipv);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "updateNetworkState", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static long LIZIZ(String str, URL url) {
        C1265320ivH c1265320ivHLJ = LJ();
        long jLJIIIIZZ = 0;
        if (c1265320ivHLJ == null) {
            return 0L;
        }
        if (c1265320ivHLJ.LIZ.size() > 0 && !LJII) {
            Objects.toString(url);
            try {
                if (TextUtils.isEmpty(str)) {
                    str = LJII(url);
                }
                if (TextUtils.isEmpty(str)) {
                    return -1L;
                }
                C1265460ivV c1265460ivV = c1265320ivHLJ.LIZ.get(LJFF(str, url.getPath()));
                if (c1265460ivV != null) {
                    jLJIIIIZZ = c1265320ivHLJ.LJIIIIZZ(c1265460ivV);
                    return jLJIIIIZZ;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "checkPermissionInner", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return jLJIIIIZZ;
    }

    public final void LJIILLIIL(String str, String str2) throws JSONException {
        C0IPV c0ipv;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Disaster:syncNetworkStateByNet path=");
            sb.append(str2);
            StringBuilderCache.release(sb);
            String quotaStateUrl = NetConfig.getQuotaStateUrl();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("aid", Integer.valueOf(str));
                jSONObject.put("os", "Android");
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
                c0ipv = CrashUploader.getQuotaState(quotaStateUrl, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.up.NetworkDisasterManager", "syncNetworkStateByNetInner", "org/json/JSONException", ProfileManager.VERSION);
                c0ipv = new C0IPV(207);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Disaster:syncNetworkStateByNet rsp=");
            sb2.append(c0ipv.toString());
            StringBuilderCache.release(sb2);
            LJIJJ(str, str2, c0ipv);
            if (this.LIZJ || c0ipv.LIZ != 0) {
                this.LIZJ = false;
                LJIILIIL();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129 A[Catch: all -> 0x012d, TryCatch #0 {all -> 0x012d, blocks: (B:6:0x0011, B:8:0x001b, B:10:0x0021, B:13:0x0036, B:16:0x0077, B:18:0x0082, B:20:0x00a2, B:23:0x00a9, B:26:0x00b1, B:28:0x00b9, B:41:0x00e0, B:43:0x00e9, B:54:0x0103, B:56:0x0110, B:59:0x0129, B:31:0x00c1, B:33:0x00c9, B:36:0x00d3), top: B:66:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJJ(java.lang.String r22, java.lang.String r23, X.C0IPV r24) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265320ivH.LJIJJ(java.lang.String, java.lang.String, X.0IPV):int");
    }

    public static void LJIIL(int i, String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !str.equals("2010")) {
                String strLJFF = LJFF(str, str2);
                C1264990iuk.LJ();
                String strLIZ = C442860HIb.LIZ();
                JSONObject jSONObject = new JSONObject();
                C1265410ivQ.LJIIIZ(jSONObject, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLJFF);
                if (!z) {
                    C1265410ivQ.LJIIIZ(jSONObject, "state", "enter");
                } else {
                    C1265410ivQ.LJIIIZ(jSONObject, "state", "exit");
                }
                C1265410ivQ.LJIIIZ(jSONObject, "strategy", String.valueOf(i));
                C1265410ivQ.LJIIIZ(jSONObject, "pname", strLIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "re", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        LIZJ(r13);
        com.bytedance.crash.jni.NativeBridge.LJJLIIIJ(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r8, int r9, long r10, java.lang.String r12, java.lang.String r13) {
        /*
            r7 = this;
            java.lang.String r5 = LJFF(r12, r13)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto Lb
            return
        Lb:
            monitor-enter(r7)
            r1 = 1
            if (r8 != 0) goto L10
            goto L7c
        L10:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ivV> r0 = r7.LIZ     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r4 = r0.get(r5)     // Catch: java.lang.Throwable -> L8d
            X.0ivV r4 = (X.C1265460ivV) r4     // Catch: java.lang.Throwable -> L8d
            r0 = 0
            if (r4 != 0) goto L23
            LJIIL(r8, r12, r13, r0)     // Catch: java.lang.Throwable -> L8d
            X.0ivV r4 = new X.0ivV     // Catch: java.lang.Throwable -> L8d
            r4.<init>(r12, r13)     // Catch: java.lang.Throwable -> L8d
        L23:
            if (r8 == r1) goto L26
            goto L29
        L26:
            r4.LJI = r0     // Catch: java.lang.Throwable -> L8d
            goto L2f
        L29:
            int r0 = r4.LJ     // Catch: java.lang.Throwable -> L8d
            if (r8 == r0) goto L34
            r4.LJI = r1     // Catch: java.lang.Throwable -> L8d
        L2f:
            r4.LJ = r8     // Catch: java.lang.Throwable -> L8d
            r4.LJFF = r9     // Catch: java.lang.Throwable -> L8d
            goto L3b
        L34:
            int r0 = r4.LJI     // Catch: java.lang.Throwable -> L8d
            int r0 = r0 + 1
            r4.LJI = r0     // Catch: java.lang.Throwable -> L8d
            goto L2f
        L3b:
            if (r8 != r1) goto L40
            r4.LJII = r10     // Catch: java.lang.Throwable -> L8d
            goto L69
        L40:
            r0 = 5
            if (r8 != r0) goto L69
            r2 = 0
        L44:
            int r2 = r2 + 1
            int r0 = r7.LJIIJ()     // Catch: java.lang.Throwable -> L5d
            if (r0 <= 0) goto L53
            LIZJ(r13)     // Catch: java.lang.Throwable -> L5d
            com.bytedance.crash.jni.NativeBridge.LJJLIIIJ(r0)     // Catch: java.lang.Throwable -> L5d
            goto L69
        L53:
            r0 = 50
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Throwable -> L5d
            r0 = 10
            if (r2 < r0) goto L44
            goto L69
        L5d:
            r6 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.cr.up.NetworkDisasterManager"
            java.lang.String r0 = "clearCacheLog"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r3, r2)     // Catch: java.lang.Throwable -> L8d
        L69:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L8d
            r4.LIZ(r0)     // Catch: java.lang.Throwable -> L8d
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ivV> r0 = r7.LIZ     // Catch: java.lang.Throwable -> L8d
            r0.put(r5, r4)     // Catch: java.lang.Throwable -> L8d
            LJIIJJI()     // Catch: java.lang.Throwable -> L8d
            r7.LJIJ()     // Catch: java.lang.Throwable -> L8d
            goto L8b
        L7c:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ivV> r0 = r7.LIZ     // Catch: java.lang.Throwable -> L8d
            boolean r0 = r0.containsKey(r5)     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto L8b
            r7.LJIILJJIL(r5)     // Catch: java.lang.Throwable -> L8d
            r0 = -1
            LJIIL(r0, r12, r13, r1)     // Catch: java.lang.Throwable -> L8d
        L8b:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L8d
            return
        L8d:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L8d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265320ivH.LJIILL(int, int, long, java.lang.String, java.lang.String):void");
    }
}
