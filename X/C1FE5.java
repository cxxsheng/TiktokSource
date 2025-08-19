package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.effecteditor.abtest.swig.EEABTestGetter;
import com.bytedance.ies.effecteditor.abtest.swig.EEABTestManagerCore;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1FE5, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FE5 {
    public static volatile boolean LIZ;
    public static volatile C1FE6 LIZIZ;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FE6] */
    public static boolean LIZ() {
        if (LIZ) {
            return true;
        }
        synchronized (C1FE5.class) {
            if (LIZ) {
                return true;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("EffectEditorABTestJni");
                LIZ = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ab.EffectEditorABTestSDK", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                System.err.println("Native code library failed to load.\n" + th);
                LIZ = false;
            }
            if (LIZ) {
                LIZIZ = new EEABTestGetter() { // from class: X.1FE6
                    @Override // com.bytedance.ies.effecteditor.abtest.swig.EEABTestGetter
                    public final boolean enableExportStickerUseEffectForMET() {
                        return C00FH.LIZ;
                    }
                };
                EEABTestManagerCore.registerABTestGetterPtr(LIZIZ);
            }
            return LIZ;
        }
    }
}
