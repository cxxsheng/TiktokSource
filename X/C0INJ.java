package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.ttvideodecode.Native;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0INJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0INJ {
    public static volatile boolean LIZ = false;
    public static volatile String LIZIZ = "";

    static {
        if (EngineGlobalConfig.getInstance().LJIIJ == 1) {
            TTVideoEngineLog.d("JniUtils", "JniUtils.loadLibrary in static block");
            LIZJ();
        }
    }

    public static int LIZ() {
        String string = "exception is null";
        if (!LIZ) {
            if (LIZIZ != null) {
                string = LIZIZ;
            }
            throw new Exception(O.C("library not load suc exception:", string));
        }
        try {
            return Native.LIZJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.jn", "gdecmet", "java/lang/Throwable", ProfileManager.VERSION);
            if (th.toString() != null) {
                string = th.toString();
            }
            throw new Exception(O.C("getDecodedStr exception:", string));
        }
    }

    public static synchronized void LIZJ() {
        try {
            if (!LIZ) {
                TTVideoEngineLog.d("JniUtils", "JniUtils.loadLibrary");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("videodec");
                LIZ = true;
            }
        } finally {
        }
    }

    public static String LIZIZ(byte[] bArr, byte[] bArr2) throws Exception {
        String string = "exception is null";
        if (!LIZ) {
            if (LIZIZ != null) {
                string = LIZIZ;
            }
            throw new Exception(O.C("library not load suc exception:", string));
        }
        try {
            return Native.LIZIZ(bArr, bArr2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.jn", "gdec5str2wk", "java/lang/Throwable", ProfileManager.VERSION);
            if (th.toString() != null) {
                string = th.toString();
            }
            throw new Exception(O.C("getDecodedStr exception:", string));
        }
    }
}
