package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.ab.FeedFragmentLeakAb;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0857, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0857 {
    public static final /* synthetic */ int LIZ = 0;

    public static LifecycleOwner LIZIZ(LifecycleOwner lifecycleOwner, VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        if (ViewLeakFixV3.LIZ() && videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return c1025120cfr;
        }
        return lifecycleOwner;
    }

    public static LifecycleOwner LIZ(FragmentActivity originOwner, Fragment fragment) {
        Intrinsics.checkNotNullParameter(originOwner, "originOwner");
        if (((Boolean) FeedFragmentLeakAb.LIZ.getValue()).booleanValue() && fragment != null) {
            return fragment;
        }
        return originOwner;
    }
}
