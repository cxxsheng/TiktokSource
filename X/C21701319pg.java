package X;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.bean.PrepareInfo;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.SdkSharedPrefs;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.19pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21701319pg {
    public static volatile boolean LIZLLL;
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public int LIZIZ = 0;
    public PrepareInfo LIZJ;

    public final void LJIIIZ() {
        SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
        sdkSharedPrefs.LIZIZ.edit().putInt("download_ack_failed_count", this.LIZIZ).apply();
    }

    public final boolean LJIIIIZZ() {
        File file = new File(C21702719pu.LJIIL(this.LIZJ.b));
        try {
            if (!file.exists() || file.isDirectory()) {
                return false;
            }
            if (!C21700719pa.LIZLLL(this.LIZJ.c)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryPreparer", "prepareFromDataDir", "java/lang/Exception", ProfileManager.VERSION);
            C21695619ol.LIZ(O.C("prepareFromDataDir", e.toString()));
            return false;
        }
    }

    public final boolean LJII() {
        try {
            boolean zLIZJ = Setting.LIZLLL().LIZJ("sdk_is_builtin", false);
            if (!C21699719pQ.LIZ && (!TTWebContext.LJIIZILJ() || !zLIZJ)) {
                C21704119q8.LIZLLL("prepareFromAssets, LoadPolicy not allowed or builtin info missing");
                return false;
            }
            C21704019q7.LIZLLL("[Download] Prepare from assets. isDebug?" + C21699719pQ.LIZ);
            if (!C21699319pM.LJI(TTWebContext.getInstance().LIZ, "libbytedanceweb.so")) {
                C21704119q8.LIZLLL("prepareFromAssets, builtin core not found in assets");
                return false;
            }
            if (LJFF.getAndSet(true)) {
                C21704119q8.LIZLLL("prepareFromAssets, skip builtin because of loaded ever");
                return false;
            }
            String strLJIIL = C21702719pu.LJIIL(this.LIZJ.b);
            LIZ(strLJIIL);
            C21704019q7.LIZLLL("[Download] prepareFromAssets AssetsFileName:libbytedanceweb.so DownloadFile:" + strLJIIL);
            StringBuffer stringBuffer = C21700119pU.LIZ;
            TTWebContext.LJJII(new RunnableC21696019op());
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.LibraryPreparer", "prepareFromAssets", "java/lang/Throwable", ProfileManager.VERSION);
            C21704019q7.LIZJ("[Download] Prepare from assets ", th);
            C21695619ol.LIZ("prepareFromAssets:" + th.toString());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0114 A[Catch: all -> 0x0190, TryCatch #0 {all -> 0x0190, blocks: (B:19:0x009c, B:21:0x00e4, B:22:0x00e7, B:24:0x00ed, B:25:0x00f0, B:27:0x0103, B:28:0x0106, B:30:0x010e, B:32:0x0114, B:34:0x011a, B:36:0x0139, B:38:0x014c, B:39:0x0167, B:41:0x016f, B:51:0x0188, B:42:0x0173, B:44:0x0179, B:46:0x017f), top: B:56:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0188 A[Catch: all -> 0x0190, PHI: r4
      0x0188: PHI (r4v3 boolean) = (r4v2 boolean), (r4v5 boolean), (r4v6 boolean) binds: [B:50:0x0187, B:33:0x0118, B:31:0x0112] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0190, blocks: (B:19:0x009c, B:21:0x00e4, B:22:0x00e7, B:24:0x00ed, B:25:0x00f0, B:27:0x0103, B:28:0x0106, B:30:0x010e, B:32:0x0114, B:34:0x011a, B:36:0x0139, B:38:0x014c, B:39:0x0167, B:41:0x016f, B:51:0x0188, B:42:0x0173, B:44:0x0179, B:46:0x017f), top: B:56:0x009c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21701319pg.LIZLLL():boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(2:44|3)|6|(1:8)(2:12|(1:14)(4:41|15|(1:17)(1:(2:19|(1:21))(1:29))|(11:23|(1:25)(1:27)|26|11|42|32|35|46|36|39|40)(10:28|10|11|42|32|35|46|36|39|40)))|9|10|11|42|32|35|46|36|39|40) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|44|3|6|(1:8)(2:12|(1:14)(4:41|15|(1:17)(1:(2:19|(1:21))(1:29))|(11:23|(1:25)(1:27)|26|11|42|32|35|46|36|39|40)(10:28|10|11|42|32|35|46|36|39|40)))|9|10|11|42|32|35|46|36|39|40) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x024c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x024d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.ly.we.uti.CoreLifeCycle", "setPhaseEvent", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0262, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0263, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.ly.we.uti.CoreLifeCycle", "gstr", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21701319pg.LIZJ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0333 A[Catch: Exception -> 0x03f1, TryCatch #11 {Exception -> 0x03f1, blocks: (B:97:0x0371, B:98:0x0385, B:101:0x0391, B:100:0x038c, B:90:0x031f, B:92:0x0333, B:94:0x0345, B:96:0x0368, B:73:0x026f, B:75:0x027e, B:76:0x0295, B:78:0x029d, B:80:0x02a3, B:82:0x02c0, B:83:0x02e0, B:85:0x02f4, B:87:0x0317), top: B:132:0x0267, inners: #4, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1121
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21701319pg.LJI():boolean");
    }

    public static void LIZ(String str) throws IOException {
        try {
            InputStream inputStreamOpen = TTWebContext.getInstance().LIZ.getResources().getAssets().open("libbytedanceweb.so");
            File file = new File(str);
            if (file.exists() && file.length() != 0) {
                C21704119q8.LIZLLL("target so exists already, no copy action.");
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.flush();
                    inputStreamOpen.close();
                    fileOutputStream.close();
                    C21704119q8.LIZLLL("copy so finished.");
                    return;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryPreparer", "copyAssetsFile2Phone", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("copyAssetsFile2Phone ");
            sb.append(e.toString());
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.19pL] */
    public final void LJ(PrepareInfo prepareInfo) {
        ?? r1;
        this.LIZJ = prepareInfo;
        if (!C21700319pW.LIZLLL()) {
            TTWebContext.getInstance().getSdkSharedPrefs().LJIILLIIL(EventType.DISABLED_BY_ABI);
            C21704019q7.LIZLLL(O.C("[Download] Download task cancel by abi. ", Build.CPU_ABI));
            TTWebContext.LJIIIZ().LIZLLL(-6);
            C21702119po.LJ(this.LIZJ, EventType.PREPARE_ABI_CHECK_FAILED);
        } else {
            AtomicBoolean atomicBoolean = LJ;
            if (atomicBoolean.compareAndSet(false, true)) {
                C21699219pL c21699219pL = null;
                try {
                    r1 = new Object() { // from class: X.19pL
                        public FileChannel LIZ;
                        public FileLock LIZIZ;
                        public String LIZJ = "prepare.guard";

                        {
                            File file = new File(C21702719pu.LIZ());
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                        }

                        public final void LIZIZ() throws IOException {
                            FileLock fileLock = this.LIZIZ;
                            if (fileLock != null) {
                                try {
                                    fileLock.release();
                                    this.LIZIZ = null;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryPreparer$Guard", "unl1", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            FileChannel fileChannel = this.LIZ;
                            if (fileChannel != null) {
                                try {
                                    fileChannel.close();
                                    this.LIZ = null;
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.LibraryPreparer$Guard", "unl1", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                            }
                        }

                        public final boolean LIZ() {
                            try {
                                if (TextUtils.isEmpty(this.LIZJ)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(String.valueOf(System.currentTimeMillis()));
                                    sb.append(".guard");
                                    this.LIZJ = StringBuilderCache.release(sb);
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(C21702719pu.LIZ());
                                sb2.append(this.LIZJ);
                                FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(StringBuilderCache.release(sb2), true));
                                this.LIZ = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                                this.LIZIZ = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.tryLock();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.LibraryPreparer$Guard", "lock", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Lock file error :");
                                sb3.append(e.toString());
                                C21704119q8.LIZIZ(StringBuilderCache.release(sb3));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            if (this.LIZIZ == null) {
                                return false;
                            }
                            return true;
                        }
                    };
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (r1.LIZ()) {
                        LIZLLL();
                    } else {
                        EventStatistics.LJ(EventType.DISABLED_BY_FILELOCK_FAILED, null);
                        C21704019q7.LIZIZ("[Download] Download task cancel by FileLock.");
                    }
                    r1.LIZIZ();
                    atomicBoolean.set(false);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    c21699219pL = r1;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ly.we.in.LibraryPreparer", "pre2", "java/lang/Throwable", ProfileManager.VERSION);
                        C21704019q7.LIZJ("[Download] doPrepare failed : ", th);
                        StringBuffer stringBuffer = C21700119pU.LIZ;
                        TTWebContext.LJJII(new RunnableC21696019op());
                    } finally {
                        if (c21699219pL != null) {
                            c21699219pL.LIZIZ();
                        }
                        LJ.set(false);
                    }
                }
            }
            C21704019q7.LIZLLL("[Download] Someone doing prepare at same time!");
            C21702119po.LJ(this.LIZJ, EventType.PREPARE_DOWNLOAD_LOCK_FAILED);
        }
        StringBuffer stringBuffer2 = C21700119pU.LIZ;
        TTWebContext.LJJII(new RunnableC21696019op());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c6, code lost:
    
        X.C21704119q8.LIZLLL("LZMA", "decoded, merging...");
        r2 = new java.io.File(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d4, code lost:
    
        r12 = new java.io.FileOutputStream(r2);
        r9 = new byte[8192];
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00de, code lost:
    
        r1 = new java.io.FileInputStream(r6[r4]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00e5, code lost:
    
        r0 = r1.read(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e9, code lost:
    
        if (r0 <= 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00eb, code lost:
    
        r12.write(r9, 0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ef, code lost:
    
        r1.close();
        r4 = r4 + 1;
        r13 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00f5, code lost:
    
        if (r4 < 4) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f7, code lost:
    
        r12.close();
        X.C21704119q8.LIZLLL("LZMA", "merged, unzipping...");
        X.C21699319pM.LJIIIZ(r11, X.C21702719pu.LIZIZ(r14));
        X.C21704119q8.LIZLLL("LZMA", "done...");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0113, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7[r5]);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r6[r5]);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x011f, code lost:
    
        if (r5 < 4) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0121, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0124, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0125, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0126, code lost:
    
        r13 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0128, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0129, code lost:
    
        r13.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x012d, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x012f, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0130, code lost:
    
        r13 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21701319pg.LIZIZ(java.lang.String):boolean");
    }

    public final int LJFF(String str) {
        String str2;
        int i;
        String strLJIIL = C21702719pu.LJIIL(str);
        String strLIZIZ = C21702719pu.LIZIZ(str);
        String str3 = this.LIZJ.d;
        if (str3.equals("64")) {
            str2 = "lib/arm64-v8a/";
        } else {
            str2 = "lib/armeabi-v7a/";
        }
        SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
        int i2 = 1;
        String string = "";
        if (C21699319pM.LJIIIIZZ(strLJIIL, strLIZIZ, str2, "libwebview_util.so", "libttutil.so")) {
            try {
                if (!LIZLLL) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZIZ);
                    sb.append("libttutil.so");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(StringBuilderCache.release(sb));
                    LIZLLL = true;
                }
                if (!C21699319pM.LJIIIIZZ(strLJIIL, strLIZIZ, str2, "libwebview.so", null)) {
                    sdkSharedPrefs.LJIILLIIL(EventType.DECOMPRESS_FAILED_UNZIP_LIBWEBVIEWSO);
                } else if ((!this.LIZJ.LJII()) && !C21699319pM.LJIIIIZZ(strLJIIL, strLIZIZ, str2, "libwebview_res.so", "ttwebview_res.apk")) {
                    sdkSharedPrefs.LJIILLIIL(EventType.DECOMPRESS_FAILED_UNZIP_LIBWEBVIEWSO);
                } else {
                    i = 0;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.LibraryPreparer", "prepareAssetsApks", "java/lang/Throwable", ProfileManager.VERSION);
                string = th.toString();
                C21704019q7.LIZJ("[Decompress] prepareAssetsApks::System.load ", th);
                sdkSharedPrefs.LJIILLIIL(EventType.DECOMPRESS_FAILED_PREPARE_ASSETS_APKS);
            }
            i = -1;
        } else {
            int i3 = 0;
            while (true) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("libwebview.so");
                Object[] objArr = new Object[i2];
                objArr[0] = Integer.valueOf(i3);
                sb2.append(String.format("%02d", objArr));
                if (!C21699319pM.LJIIIIZZ(strLJIIL, strLIZIZ, str2, StringBuilderCache.release(sb2), null)) {
                    sdkSharedPrefs.LJIILLIIL(EventType.DECOMPRESS_FAILED_UNZIP_LIBWEBVIEWSO);
                    break;
                }
                i3++;
                i2 = 1;
                if (i3 >= 4) {
                    break;
                }
            }
            if ((!this.LIZJ.LJII()) && !C21699319pM.LJIIIIZZ(strLJIIL, strLIZIZ, str2, "libwebview_res.so", "ttwebview_res.apk")) {
                sdkSharedPrefs.LJIILLIIL(EventType.DECOMPRESS_FAILED_UNZIP_LIBWEBVIEWSO);
                i = -1;
            } else {
                i = 1;
            }
        }
        if (!string.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("webviewutil_load_md5", str);
                jSONObject.put("webviewutil_load_abi", str3);
                jSONObject.put("webviewutil_load_error", string);
                EventStatistics.LJFF(EventType.DECOMPRESS_FAILED_PREPARE_ASSETS_APKS.getEventCode(), jSONObject);
                return i;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ly.we.in.LibraryPreparer", "prepareAssetsApks", "java/lang/Throwable", ProfileManager.VERSION);
                C21704019q7.LIZJ("[Decompress] prepareAssetsApks failed.", th2);
            }
        }
        return i;
    }
}
