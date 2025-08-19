package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791750Uuw {
    public final IFeedViewHolder LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGroup LIZJ;
    public final String LIZLLL;
    public final Fragment LJ;
    public final C1025120cfr LJFF;
    public final int LJI;
    public final FeedRootModuleConfig LJII;
    public final VideoItemParams LJIIIIZZ;
    public final BaseFeedPageParams LJIIIZ;
    public final int LJIIJ;
    public final LegacyParams LJIIJJI;
    public QUIManager LJIIL;
    public final C788760Uq7 LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Integer.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ, Integer.valueOf(this.LJIIJ), this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C791750Uuw) {
            return CheckNpe.checkEqual(((C791750Uuw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FluxPageParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C791750Uuw(VideoViewHolder viewHolder, ViewGroup rootView, ViewGroup quickRoot, String eventType, Fragment fragment, C1025120cfr feedItemFragment, int i, FeedRootModuleConfig rootModuleConfig, VideoItemParams videoItemParams, BaseFeedPageParams baseFeedPageParam, int i2, LegacyParams legacyParams) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(rootModuleConfig, "rootModuleConfig");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(baseFeedPageParam, "baseFeedPageParam");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.LIZ = viewHolder;
        this.LIZIZ = rootView;
        this.LIZJ = quickRoot;
        this.LIZLLL = eventType;
        this.LJ = fragment;
        this.LJFF = feedItemFragment;
        this.LJI = i;
        this.LJII = rootModuleConfig;
        this.LJIIIIZZ = videoItemParams;
        this.LJIIIZ = baseFeedPageParam;
        this.LJIIJ = i2;
        this.LJIIJJI = legacyParams;
        Intrinsics.checkNotNullExpressionValue(rootView.getContext(), "getContext(...)");
        this.LJIILIIL = new C788760Uq7(i2, rootModuleConfig, videoItemParams, baseFeedPageParam, rootModuleConfig.LJJJ);
    }
}
