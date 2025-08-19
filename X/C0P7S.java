package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisTypeEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P7S, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P7S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAudioDiagnosisTypeEnumParam.values().length];
        try {
            iArr[IAudioDiagnosisTypeEnumParam.AudioDiagnosisTypeLoop.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisTypeEnumParam.AudioDiagnosisTypeOneShot.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
