package X;

import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0adK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946670adK {
    public static final void LIZIZ(C1025120cfr c1025120cfr, String str) {
        FeedItemFragmentVM feedItemFragmentVM;
        C795510V2k tag = new AbstractC795450V2e() { // from class: X.0V2k
        };
        Intrinsics.checkNotNullParameter(tag, "tag");
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
        if (viewModelProviderLIZ != null && (feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class)) != null) {
            feedItemFragmentVM.B6.setValue(new C946660adJ(str, new C953440aoF("dan_mu_vertical", null, null)));
        }
    }

    public static final void LIZ(VideoItemParams videoItemParams, String str, AbstractC795450V2e tag) {
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
        if (viewModelProviderLIZ != null && (feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class)) != null) {
            feedItemFragmentVM.B6.setValue(new C946660adJ(str, new C953440aoF(tag.LIZ, null, null)));
        }
    }
}
