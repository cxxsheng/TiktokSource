package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponCodeStatus;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponPayType;

/* renamed from: X.160O, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C160O {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[CouponPayType.values().length];
        LIZIZ = iArr;
        try {
            iArr[CouponPayType.FREE_COUPON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.CouponUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[CouponPayType.PAY_COUPON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.cou.CouponUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[CouponCodeStatus.values().length];
        LIZ = iArr2;
        try {
            iArr2[CouponCodeStatus.StatusUnReceived.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.cou.CouponUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CouponCodeStatus.StatusValid.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com1.cou.CouponUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CouponCodeStatus.StatusRedeemed.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com1.cou.CouponUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CouponCodeStatus.StatusExpired.ordinal()] = 4;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com1.cou.CouponUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CouponCodeStatus.StatusRefunded.ordinal()] = 5;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.com1.cou.CouponUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CouponCodeStatus.StatusInvalid.ordinal()] = 6;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.com1.cou.CouponUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
