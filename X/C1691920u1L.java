package X;

import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.IaaAutoUnlockNextBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesVipWithIaaBottomActionDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1691920u1L {
    public static final /* synthetic */ int LIZIZ = 0;
    public final VideoItemParams LIZ;

    public IaaAutoUnlockNextBottomActionDelegate LIZ(IFeedBottomBtnAbility feedBottomBtnAbility) {
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        return null;
    }

    public C1691920u1L(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ = videoItemParams;
    }

    public SeriesIaaBottomActionDelegate LIZIZ(IFeedBottomBtnAbility feedBottomBtnAbility) {
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        return new SeriesIaaBottomActionDelegate(feedBottomBtnAbility);
    }

    public SeriesVipWithIaaBottomActionDelegate LIZJ(IFeedBottomBtnAbility feedBottomBtnAbility) {
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        return new SeriesVipWithIaaBottomActionDelegate(feedBottomBtnAbility);
    }
}
