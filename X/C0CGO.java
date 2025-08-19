package X;

import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CGO, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CGO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DigitAvatarMsgController.AvatarStickerType.values().length];
        try {
            iArr[DigitAvatarMsgController.AvatarStickerType.Recognition.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.dig6.DigitAvatarRecognitionDialog$effectMsgListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DigitAvatarMsgController.AvatarStickerType.DigitAvatar.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.dig6.DigitAvatarRecognitionDialog$effectMsgListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
