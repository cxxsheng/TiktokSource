package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.preparation.PrepareInfoNG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* renamed from: X.19ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21701419ph {
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public static final int LJFF = Setting.LIZLLL().LJ(3, "sdk_prepare_retry_max_count");
    public final C21702219pp LIZ;
    public final PrepareInfoNG LIZIZ;

    public static boolean LJI() {
        if (!TTWebContext.LJIIZILJ() || !Setting.LIZLLL().LIZJ("sdk_is_builtin", false)) {
            return false;
        }
        return true;
    }

    public final void LJFF() {
        AtomicInteger atomicInteger = LJ;
        int i = atomicInteger.get();
        int i2 = LJFF;
        if (i >= i2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[PrepareNG] Maximum retry count (");
            sb.append(i2);
            sb.append(") reached. Giving up.");
            C21704019q7.LIZIZ(StringBuilderCache.release(sb));
            atomicInteger.set(0);
            return;
        }
        atomicInteger.incrementAndGet();
        PrepareInfoNG prepareInfoNG = this.LIZIZ;
        long j = prepareInfoNG.e;
        boolean z = prepareInfoNG.f;
        PrepareInfoNG.PreparePhase preparePhase = prepareInfoNG.i;
        long j2 = j * atomicInteger.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[PrepareNG] Retry prepare (");
        sb2.append(atomicInteger.get());
        sb2.append("/");
        sb2.append(i2);
        sb2.append(") after ");
        sb2.append(j2);
        sb2.append("ms. WithoutPost: ");
        sb2.append(z);
        sb2.append(", TargetPhase: ");
        sb2.append(preparePhase);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
        new C21701419ph().LJ(j2, z, preparePhase);
    }

    public C21701419ph() {
        String strLJII = Setting.LIZLLL().LJII("sdk_upto_so_versioncode");
        String strLJII2 = Setting.LIZLLL().LJII("sdk_upto_so_md5");
        String strLJII3 = Setting.LIZLLL().LJII("sdk_download_url");
        String strLJII4 = Setting.LIZLLL().LJII("sdk_signdata");
        if (!TTWebContext.LJIILL()) {
            String string = C21705219qJ.LIZ().LIZ.getString("downloaded_so_md5", "");
            if (!string.isEmpty() && new File(C21702719pu.LJIIL(string)).exists()) {
                strLJII = C21705219qJ.LIZ().LIZ.getString("downloaded_so_version", "");
                strLJII2 = C21705219qJ.LIZ().LIZ.getString("downloaded_so_md5", "");
                strLJII4 = C21705219qJ.LIZ().LIZ.getString("downloaded_so_signature", "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[PrepareNG] Use downloaded file. version: ");
                sb.append(strLJII);
                C21704019q7.LIZLLL(StringBuilderCache.release(sb));
                strLJII3 = "downloaded";
            }
        }
        PrepareInfoNG prepareInfoNG = new PrepareInfoNG(strLJII, strLJII2, strLJII3, strLJII4);
        this.LIZIZ = prepareInfoNG;
        this.LIZ = new C21702219pp(prepareInfoNG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.19pR] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r5v6 */
    public final void LIZLLL() throws JSONException, IOException {
        boolean zLIZJ;
        String str = "sdk_enable_prepare_retry";
        String str2 = "acquireFileLock";
        final FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
        try {
            File file = new File(C21702719pu.LIZ());
            if (!file.exists() && !file.mkdirs() && !file.exists()) {
                C21704019q7.LIZIZ("[PrepareNG] Failed to create lock directory");
            } else {
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(new File(C21702719pu.LIZ(), "prepare.guard").getAbsolutePath(), true));
                try {
                    final FileLock fileLockTryLock = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.tryLock();
                    if (fileLockTryLock != null) {
                        ?? r4 = new Object(fileLockTryLock, fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel) { // from class: X.19pR
                            public final FileLock LIZ;
                            public final FileChannel LIZIZ;

                            public final void LIZ() {
                                FileLock fileLock = this.LIZ;
                                if (fileLock != null) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ly.we.preparation.LibraryPreparerNG$FileLockHolder", "rel", "java/io/IOException", ProfileManager.VERSION);
                                        C21704019q7.LIZIZ("[PrepareNG] Error releasing file lock: " + e);
                                    }
                                }
                                FileChannel fileChannel = this.LIZIZ;
                                if (fileChannel != null) {
                                    try {
                                        fileChannel.close();
                                    } catch (IOException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ly.we.preparation.LibraryPreparerNG$FileLockHolder", "rel", "java/io/IOException", ProfileManager.VERSION);
                                        C21704019q7.LIZIZ("[PrepareNG] Error closing file channel: " + e2);
                                    }
                                }
                            }

                            {
                                this.LIZ = fileLockTryLock;
                                this.LIZIZ = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                            }
                        };
                        str2 = LIZJ;
                        try {
                            if (str2.compareAndSet(false, true)) {
                                try {
                                    zLIZJ = LIZJ();
                                    this.LIZ.LIZIZ(zLIZJ);
                                    r4.LIZ();
                                    str2.set(false);
                                    str = str;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ly.we.preparation.LibraryPreparerNG", "executePrepare", "java/lang/Exception", ProfileManager.VERSION);
                                    C21704019q7.LIZIZ("[PrepareNG] Error during preparation: " + e);
                                    TTWebContext.LJIIIZ().LIZLLL(4);
                                    this.LIZIZ.k = "Exception during preparation: " + e;
                                    this.LIZ.LIZIZ(false);
                                    r4.LIZ();
                                    LIZJ.set(false);
                                    str = str;
                                    if (Setting.LIZLLL().LIZJ("sdk_enable_prepare_retry", false)) {
                                    }
                                }
                                if (Setting.LIZLLL().LIZJ("sdk_enable_prepare_retry", false)) {
                                    if (zLIZJ) {
                                        AtomicInteger atomicInteger = LJ;
                                        int i = atomicInteger.get();
                                        str = atomicInteger;
                                        if (i > 0) {
                                            C21704019q7.LIZLLL("[PrepareNG] Preparation succeeded after " + atomicInteger.get() + " retries.");
                                            atomicInteger.set(0);
                                            return;
                                        }
                                    } else {
                                        LJFF();
                                        str = str;
                                    }
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            this.LIZ.LIZIZ(false);
                            r4.LIZ();
                            LIZJ.set(false);
                            if (Setting.LIZLLL().LIZJ(str, false)) {
                                LJFF();
                            }
                            throw th;
                        }
                    } else {
                        try {
                            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ly.we.preparation.LibraryPreparerNG", "acquireFileLock", "java/io/IOException", ProfileManager.VERSION);
                            C21704019q7.LIZIZ("[PrepareNG] Error closing channel after failed lock attempt: " + e2);
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.preparation.LibraryPreparerNG", str2, "java/lang/Exception", ProfileManager.VERSION);
                    C21704019q7.LIZIZ("[PrepareNG] Error acquiring file lock: " + e);
                    if (fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel != null) {
                        try {
                            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                        } catch (IOException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.ly.we.preparation.LibraryPreparerNG", str2, "java/io/IOException", ProfileManager.VERSION);
                            C21704019q7.LIZIZ("[PrepareNG] Error closing channel after exception: " + e4);
                        }
                    }
                    C21704019q7.LIZLLL("[PrepareNG] A doPrepare() process is already running, skipping this request.");
                    C21702119po.LJ(this.LIZIZ, EventType.PREPARE_DOWNLOAD_LOCK_FAILED);
                }
            }
        } catch (Exception e5) {
            e = e5;
        }
        C21704019q7.LIZLLL("[PrepareNG] A doPrepare() process is already running, skipping this request.");
        C21702119po.LJ(this.LIZIZ, EventType.PREPARE_DOWNLOAD_LOCK_FAILED);
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x05db, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("[PrepareNG] Preparation completed successfully. Target phase: ");
        r1.append(r17.LIZIZ.i);
        X.C21704019q7.LIZLLL(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x05f2, code lost:
    
        return true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0467 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05b8 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21701419ph.LIZJ():boolean");
    }

    public static void LIZIZ(String str) {
        File file = new File(str);
        if (!file.exists()) {
            if (!file.mkdirs()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[PrepareNG] Failed to create directory: ");
                sb.append(str);
                C21704019q7.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[PrepareNG] Created directory: ");
            sb2.append(str);
            C21704019q7.LIZ(StringBuilderCache.release(sb2));
        }
    }

    public static boolean LIZ(String str) {
        try {
            InputStream inputStreamOpen = TTWebContext.getInstance().LIZ.getResources().getAssets().open("libbytedanceweb.so");
            try {
                File file = new File(str);
                if (file.exists() && file.length() != 0) {
                    if (inputStreamOpen == null) {
                        return true;
                    }
                } else {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStreamOpen.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        new StringBuilder();
                        C21704019q7.LIZLLL(O.C("[PrepareNG] Copy assets file completed: ", "libbytedanceweb.so"));
                    } finally {
                    }
                }
                inputStreamOpen.close();
                return true;
            } finally {
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.preparation.LibraryPreparerNG", "copyAssetsFile2Phone", "java/lang/Throwable", ProfileManager.VERSION);
            C21704019q7.LIZJ("[PrepareNG] copyAssetsFile2Phone failed. Error: ", th);
            return false;
        }
    }

    public final void LJ(long j, boolean z, PrepareInfoNG.PreparePhase preparePhase) {
        if (this.LIZIZ.LJIIIIZZ() == PrepareInfoNG.PreparePhase.COMPILED) {
            C21704019q7.LIZLLL("[PrepareNG] No need to prepare. Because already completed. ");
            TTWebContext.LJIIIZ().LJ();
            return;
        }
        boolean z2 = !TextUtils.isEmpty(this.LIZIZ.c);
        boolean z3 = !TextUtils.isEmpty(this.LIZIZ.b);
        if ((LJI() || z2) && z3) {
            if (!C21700319pW.LIZLLL()) {
                C21704019q7.LIZLLL("[PrepareNG] Prepare task cancel by abi. ");
                TTWebContext.LJIIIZ().LIZLLL(-6);
                C21702119po.LJ(this.LIZIZ, EventType.PREPARE_ABI_CHECK_FAILED);
                return;
            }
            PrepareInfoNG prepareInfoNG = this.LIZIZ;
            boolean z4 = TTWebContext.LJJ;
            prepareInfoNG.e = j;
            prepareInfoNG.f = z;
            prepareInfoNG.g = z4;
            prepareInfoNG.i = preparePhase;
            prepareInfoNG.j = LJ.get();
            if (j == 0) {
                LIZLLL();
                return;
            }
            if (z) {
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.19qd
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException, IOException {
                        this.a.LIZLLL();
                    }
                }));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[PrepareNG] Post Prepare Task to App. delayMillis: ");
            sb.append(j);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            TTWebContext.LJIJJLI(j, new Runnable() { // from class: X.19qd
                @Override // java.lang.Runnable
                public final void run() throws JSONException, IOException {
                    this.a.LIZLLL();
                }
            });
            return;
        }
        C21704019q7.LIZLLL("[PrepareNG] No need to prepare. Because URL hasn't been updated. ");
        TTWebContext.LJIIIZ().LIZLLL(-4);
        C21702119po.LJ(this.LIZIZ, EventType.PREPARE_SETTING_NO_NEED);
    }
}
