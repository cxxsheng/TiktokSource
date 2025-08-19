package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal.DDPFSignalConfig;

@ABKey("ddpf_signal_experiment")
/* renamed from: X.1357, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1357 {

    @Group(isDefault = true, value = "ddpf信号处理")
    public static final DDPFSignalConfig LIZ = new DDPFSignalConfig();
    public static DDPFSignalConfig LIZIZ;
    public static boolean LIZJ;

    public static DDPFSignalConfig LIZ() {
        if (!LIZJ) {
            ABManager aBManager = ABManager.getInstance();
            DDPFSignalConfig dDPFSignalConfig = LIZ;
            DDPFSignalConfig dDPFSignalConfig2 = (DDPFSignalConfig) aBManager.getValueSafely(true, "ddpf_signal_experiment", 31744, DDPFSignalConfig.class, dDPFSignalConfig);
            if (dDPFSignalConfig2 != null) {
                dDPFSignalConfig = dDPFSignalConfig2;
            }
            LIZIZ = dDPFSignalConfig;
            if (dDPFSignalConfig != null) {
                dDPFSignalConfig.buildConfigMap$client_ai_impl_release();
            }
            LIZJ = true;
        }
        return LIZIZ;
    }
}
