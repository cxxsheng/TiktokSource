package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl;

/* renamed from: X.0lWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1365390lWg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameGiftNewServiceImpl.FloatBallShowingState.values().length];
        try {
            iArr[GameGiftNewServiceImpl.FloatBallShowingState.Activity.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameGiftNewServiceImpl.FloatBallShowingState.Coupon.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameGiftNewServiceImpl.FloatBallShowingState.GameGift.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
