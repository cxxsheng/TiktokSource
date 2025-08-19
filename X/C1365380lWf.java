package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl;

/* renamed from: X.0lWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1365380lWf {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[GameGiftNewServiceImpl.FloatBallShowingState.values().length];
        try {
            iArr[GameGiftNewServiceImpl.FloatBallShowingState.Activity.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$showFloatBallView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameGiftNewServiceImpl.FloatBallShowingState.Coupon.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$showFloatBallView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameGiftNewServiceImpl.FloatBallShowingState.GameGift.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$showFloatBallView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[GameGiftNewServiceImpl.FloatBallIconState.values().length];
        try {
            iArr2[GameGiftNewServiceImpl.FloatBallIconState.Icon.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$showFloatBallView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GameGiftNewServiceImpl.FloatBallIconState.IconLittle.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$showFloatBallView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[GameGiftNewServiceImpl.FloatBallIconState.Hide.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.mi.me.m.bu.gam26.GameGiftNewServiceImpl$showFloatBallView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
