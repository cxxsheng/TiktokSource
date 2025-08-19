package X;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682170tlc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(IFeedViewHolder iFeedViewHolder, Aweme aweme, String str) {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams;
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LJJ(aweme) && ILongVideoPlusService.Companion.LIZ().LJ().LIZJ() && Intrinsics.areEqual(str, "homepage_hot")) {
            if (iFeedViewHolder != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
                c1025120cfr = videoItemParams.feedItemFragment;
            } else {
                c1025120cfr = null;
            }
            return ILongVideoPlusService.Companion.LIZ().LJIILLIIL(aweme, c1025120cfr);
        }
        return false;
    }
}
