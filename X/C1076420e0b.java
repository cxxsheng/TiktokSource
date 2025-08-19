package X;

import Y.AObjectS162S0100000_24;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Action;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Params;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076420e0b extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS162S0100000_24 f2917m = new AObjectS162S0100000_24(this, 1);
    public final AObjectS162S0100000_24 n = new AObjectS162S0100000_24(this, 0);
    public boolean o;

    @Override // X.C818380Vwn
    public final void unBind() {
        W();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W() {
        Boolean boolValueOf;
        FragmentActivity activity;
        String eventType;
        String aid;
        Integer num;
        Boolean boolValueOf2;
        C1657820t8L c1657820t8LWC;
        FragmentActivity activity2;
        if (!this.o) {
            return;
        }
        this.o = false;
        Fragment fragment = this.c;
        Boolean boolValueOf3 = null;
        if (fragment != null && (activity2 = fragment.getActivity()) != null) {
            boolValueOf = Boolean.valueOf(activity2.isFinishing());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return;
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Fragment fragment2 = this.c;
        if (fragment2 != null) {
            activity = fragment2.getActivity();
        } else {
            activity = null;
        }
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Pair<Integer, Integer> pairLLL = commentServiceLLLL.LLL(activity, eventType, aid);
        Aweme aweme2 = this.j;
        String str = this.h;
        int iLJI = C0G0D.LJI(SlidesUtils.LIZLLL(aweme2, str));
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LWC = iFeedSlidesPhotosVM.wC()) != null) {
            num = (Integer) c1657820t8LWC.getValue();
        } else {
            num = null;
        }
        int iLJI2 = C0G0D.LJI(num) + 1;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.g;
        if (iFeedSlidesPhotosVM2 != null) {
            boolValueOf2 = Boolean.valueOf(iFeedSlidesPhotosVM2.gb1());
        } else {
            boolValueOf2 = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf2);
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM3 = this.g;
        if (iFeedSlidesPhotosVM3 != null) {
            boolValueOf3 = Boolean.valueOf(iFeedSlidesPhotosVM3.X71());
        }
        PhotosStatistics.LIZ(new EndMultiPhotoConsumeEvent$Params(aweme2, str, iLJI, iLJI2, zLIZLLL, C0G0D.LIZLLL(boolValueOf3), null, pairLLL.getFirst().intValue() + pairLLL.getSecond().intValue(), 192));
    }

    public final void V(boolean z) {
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null) {
            iFeedSlidesPhotosVM.Eo0(z);
        }
        if (z && Intrinsics.areEqual(this.h, "general_search")) {
            EventBusWrapper.post(new EndMultiPhotoConsumeEvent$Action(this.h, this.j));
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, this.f2917m);
        }
    }
}
