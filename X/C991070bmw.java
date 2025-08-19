package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.IGuessLikePlayStateListener;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0bmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C991070bmw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IGuessLikePlayStateListener.FailedReason.values().length];
        try {
            iArr[IGuessLikePlayStateListener.FailedReason.UNINITIALIZED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.con12.pla10.GuessLikeFeedPlayStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
