package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Y5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Y5 {
    public final AwemeSplashMask LIZ;
    public final Aweme LIZIZ;
    public final IFeedViewHolder LIZJ;
    public final ViewGroup LIZLLL;
    public final Fragment LJ;
    public C21338318Vu LJFF;
    public final InterfaceC21338418Vv LJI;

    public C18Y5(AwemeSplashMask maskView, Aweme aweme, IFeedViewHolder viewHolder, ViewGroup viewHolderView, Fragment feedItemFragment, C21338318Vu styleTracePoint, C18Y6 dependProvider) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(viewHolderView, "viewHolderView");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(styleTracePoint, "styleTracePoint");
        Intrinsics.checkNotNullParameter(dependProvider, "dependProvider");
        this.LIZ = maskView;
        this.LIZIZ = aweme;
        this.LIZJ = viewHolder;
        this.LIZLLL = viewHolderView;
        this.LJ = feedItemFragment;
        this.LJFF = styleTracePoint;
        this.LJI = dependProvider;
    }
}
