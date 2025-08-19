package X;

import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.AuctionV2CardAtmosphereHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0OU0, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0OU0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AuctionV2CardAtmosphereHelper.CountState.values().length];
        try {
            iArr[AuctionV2CardAtmosphereHelper.CountState.NOT_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.AuctionV2CardAtmosphereHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuctionV2CardAtmosphereHelper.CountState.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.r.wid.pro30.re.AuctionV2CardAtmosphereHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuctionV2CardAtmosphereHelper.CountState.IN_PROGRESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.r.wid.pro30.re.AuctionV2CardAtmosphereHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
