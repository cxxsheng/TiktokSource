package X;

import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0OGE, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0OGE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlaybackPromotionListDataSource.LoadState.values().length];
        try {
            iArr[PlaybackPromotionListDataSource.LoadState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.lis.car.PlaybackPromotionListAdapter$FooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaybackPromotionListDataSource.LoadState.END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.pla14.lis.car.PlaybackPromotionListAdapter$FooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
