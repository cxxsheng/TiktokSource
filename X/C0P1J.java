package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.core.mixer.AudioSampleRate;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P1J, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P1J {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudioSampleRate.values().length];
        try {
            iArr[AudioSampleRate.SAMPLE_RATE_16K.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.api.co.mix5.MixStreamConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioSampleRate.SAMPLE_RATE_32K.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.api.co.mix5.MixStreamConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioSampleRate.SAMPLE_RATE_48K.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.l.liv92.km.api.co.mix5.MixStreamConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioSampleRate.SAMPLE_RATE_44K.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.l.liv92.km.api.co.mix5.MixStreamConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
