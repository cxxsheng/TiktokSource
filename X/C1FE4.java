package X;

import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.effecteditor.swig.EEEffectHandle;
import com.bytedance.ies.effecteditor.swig.EffectHandleGetter;
import com.bytedance.ies.effecteditor.swig.EffectMessageCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Objects;

/* renamed from: X.1FE4, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FE4 {
    public static volatile boolean LIZ;
    public static volatile C2307531FDw LIZIZ;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FDw] */
    public static boolean LIZ() {
        if (LIZ) {
            return true;
        }
        synchronized (C1FE4.class) {
            if (LIZ) {
                return true;
            }
            if (!C1FE5.LIZ()) {
                return false;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("EffectEditorJni");
                LIZ = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.EffectEditorSDK", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                System.err.println("Native code library failed to load.\n" + th);
                LIZ = false;
            }
            if (LIZ) {
                LIZIZ = new EffectHandleGetter() { // from class: X.1FDw
                    @Override // com.bytedance.ies.effecteditor.swig.EffectHandleGetter
                    public final long getEffectHandle() {
                        if (C1FDM.LIZ != null) {
                            C1FE0 c1fe0 = C1FDM.LIZ;
                            Objects.requireNonNull(c1fe0);
                            return c1fe0.LIZ();
                        }
                        return 0L;
                    }
                };
                EEEffectHandle eEEffectHandleInstance = EEEffectHandle.Instance();
                Objects.requireNonNull(eEEffectHandleInstance);
                eEEffectHandleInstance.setMETEffectHandleGetterPtr(LIZIZ);
                MessageCenter.addListener(new MessageCenter.Listener() { // from class: X.1FE3
                    @Override // com.bef.effectsdk.message.MessageCenter.Listener
                    public final void onMessageReceived(int i, int i2, int i3, String str) {
                        long j = i;
                        if (str == null) {
                            str = "";
                        }
                        EffectMessageCenter.dispatchEffectMessage(j, i2, i3, str);
                    }
                });
            }
            return LIZ;
        }
    }
}
