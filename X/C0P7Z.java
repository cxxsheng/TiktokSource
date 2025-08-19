package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisLevelEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P7Z, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P7Z {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAudioDiagnosisLevelEnumParam.values().length];
        try {
            iArr[IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelNormal.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisLevel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelLow.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisLevel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelHigh.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisLevel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
