package X;

import com.bytedance.android.livesdk.revenue.experience.RevExpBizScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1611280rvH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RevExpBizScene.values().length];
        try {
            iArr[RevExpBizScene.DEGRADE_BUSINESS_REVENUE_RANK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.exp2.RevExpService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_TRAY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.exp2.RevExpService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_TRAY_ANIMATION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.exp2.RevExpService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_VIDEO.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.rev1.exp2.RevExpService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
