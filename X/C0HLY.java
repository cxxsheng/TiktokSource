package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HLY, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HLY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C443630HLa a;

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        RandomAccessFile randomAccessFile;
        File file;
        this.a.LJII.set(false);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        try {
            if (this.a.LJI != null) {
                C443630HLa c443630HLa = this.a;
                Map<String, String> map = c443630HLa.LJI;
                c443630HLa.getClass();
                if (map != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper$WriteThread", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        C443630HLa c443630HLa2 = this.a;
        if ("mounted".equals(c443630HLa2.LIZIZ)) {
            FileLock fileLockLock = null;
            try {
                file = new File(c443630HLa2.LJFF);
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
            }
            if (!file.exists() && !file.mkdirs()) {
                return;
            }
            randomAccessFile = new RandomAccessFile(new File(c443630HLa2.LJI()), "rwd");
            try {
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                    byte[] bArrLJFF = c443630HLa2.LJFF(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    randomAccessFile.setLength(0L);
                    randomAccessFile.write(bArrLJFF);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper", "wr", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                        if (!(th instanceof IOException)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        if (fileLockLock != null) {
                            try {
                                fileLockLock.release();
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper", "wr", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.close();
                    } catch (Throwable th4) {
                        if (fileLockLock != null) {
                            try {
                                fileLockLock.release();
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper", "wr", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                                throw th4;
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper", "wr", "java/lang/Exception", ProfileManager.VERSION);
                                throw th4;
                            }
                        }
                        throw th4;
                    }
                }
                randomAccessFile.close();
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper", "wr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C0HLY(C443630HLa c443630HLa) {
        this.a = c443630HLa;
    }
}
