package X;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1771306pw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MessageType.values().length];
        LIZ = iArr;
        try {
            iArr[MessageType.GAME_GUESS_PREDICTOR_START_MESSAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gam38.w.GameGuessPredictorWidget$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.PREDICTOR_ANCHOR_STATUS_MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.gam38.w.GameGuessPredictorWidget$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MessageType.PREDICTOR_AUDIENCE_STATUS_MESSAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.gam38.w.GameGuessPredictorWidget$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
