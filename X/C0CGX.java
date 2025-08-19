package X;

import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CGX, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CGX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DigitAvatarRecognitionDialog.RecognitionType.values().length];
        try {
            iArr[DigitAvatarRecognitionDialog.RecognitionType.CAMERA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.dig6.DigitAvatarRecognitionDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DigitAvatarRecognitionDialog.RecognitionType.PHOTO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.dig6.DigitAvatarRecognitionDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DigitAvatarRecognitionDialog.RecognitionType.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.dig6.DigitAvatarRecognitionDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DigitAvatarRecognitionDialog.RecognitionType.RESULT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.dig6.DigitAvatarRecognitionDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
