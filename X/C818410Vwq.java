package X;

import Y.AObjectS157S0100000_19;
import Y.AObjectS162S0100000_24;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* renamed from: X.0Vwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818410Vwq extends C818380Vwn implements CoroutineScope {

    /* renamed from: m, reason: collision with root package name */
    public final MainCoroutineDispatcher f2359m = Dispatchers.getMain();
    public boolean n = true;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f2359m;
    }

    public final void V() {
        if (C21629519e6.LJJJJJ(this.j) && !C896403Vn.LIZ(this.j)) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            Aweme aweme = this.j;
            String eventType = this.videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            iCommerceServiceLIZIZ.logEcomProductTuwenFrameShowEvent(aweme, eventType, "other");
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        boolean z;
        if (videoItemParams == null) {
            return;
        }
        if (videoItemParams.slidesLynxFontColor == null) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM;
        C1657820t8L c1657820t8LBh0;
        QLiveData<Integer> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.b) != null) {
            qLiveData2.observe(fragment, new AObjectS157S0100000_19(this, 41));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.z) != null) {
            qLiveData.observe(fragment, new AObjectS157S0100000_19(this, 42));
        }
        if (C1027220cjF.LIZIZ().needProductPhotoFetchColor() && (iFeedSlidesPhotosVM = this.g) != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null) {
            C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            c1657820t8LBh0.LIZ(feedItemFragment, new AObjectS162S0100000_24(this, 55), true, AFLambdaS377S0000000_19.get$arr$(33));
        }
    }
}
