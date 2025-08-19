package X;

import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.component.KMPAuctionHeaderV2ViewManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0OTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C624320OTz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KMPAuctionHeaderV2ViewManager.AtmosphereHelper.CountState.values().length];
        try {
            iArr[KMPAuctionHeaderV2ViewManager.AtmosphereHelper.CountState.NOT_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.bottom_right_kmp.sl.com3.KMPAuctionHeaderV2ViewManager$AtmosphereHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KMPAuctionHeaderV2ViewManager.AtmosphereHelper.CountState.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.r.wid.bottom_right_kmp.sl.com3.KMPAuctionHeaderV2ViewManager$AtmosphereHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KMPAuctionHeaderV2ViewManager.AtmosphereHelper.CountState.IN_PROGRESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.r.wid.bottom_right_kmp.sl.com3.KMPAuctionHeaderV2ViewManager$AtmosphereHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
