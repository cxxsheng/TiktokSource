package X;

import Y.AUListenerS208S0200000_1;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomFollowAdSuccessModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tZV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674660tZV extends FeedBottomBasePresenter {
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f3626t;
    public boolean u;
    public VideoItemParams v;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        LJJLIIIJLJLI();
    }

    public final void LJJLIIIJLJLI() {
        if (this.f3626t == null) {
            return;
        }
        this.u = false;
        getQContext().getUiManager().setVisibility(FeedBottomFollowAdSuccessModule.class, 8);
        VideoItemParams videoItemParams = this.v;
        VideoItemParams videoItemParams2 = null;
        if (videoItemParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoItemParams = null;
        }
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        VideoItemParams videoItemParams3 = this.v;
        if (videoItemParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoItemParams2 = videoItemParams3;
        }
        ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, videoItemParams2.feedItemFragment.getFactory()).get(FeedItemFragmentVM.class)).I5.postValue(Boolean.FALSE);
    }

    public final void LJJLIIIJLLLLLLLZ() {
        if (this.f3626t == null) {
            return;
        }
        getQContext().getUiManager().setVisibility(FeedBottomFollowAdSuccessModule.class, 0);
        this.u = true;
        RelativeLayout relativeLayout = (RelativeLayout) getQuery().LJIIJ(R.id.container).LJJIJIL();
        float fDip2Px = UIUtils.dip2Px(getQContext().context(), 40.0f);
        getQuery().LJIIJ(R.id.kj8).LJIILIIL(R.drawable.__res_0x7f08140a);
        getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f08140b);
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
        String str = this.f3626t;
        VideoItemParams videoItemParams = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFollowNotice");
            str = null;
        }
        asyncQueryLJIIJ.LJJIII(str);
        relativeLayout.getLayoutParams().height = 0;
        relativeLayout.requestLayout();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, fDip2Px);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1((Object) relativeLayout, (Object) valueAnimatorOfFloat, 26));
        valueAnimatorOfFloat.start();
        VideoItemParams videoItemParams2 = this.v;
        if (videoItemParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoItemParams2 = null;
        }
        C1025120cfr c1025120cfr = videoItemParams2.feedItemFragment;
        VideoItemParams videoItemParams3 = this.v;
        if (videoItemParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoItemParams = videoItemParams3;
        }
        ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, videoItemParams.feedItemFragment.getFactory()).get(FeedItemFragmentVM.class)).I5.postValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        super.LJJJJJL(qModel);
        if (this.f3626t == null) {
            LJJLIIIJLJLI();
        } else {
            LJJLIIIJLLLLLLLZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void onClick(View view) {
        super.onClick(view);
        VideoItemParams videoItemParams = this.v;
        VideoItemParams videoItemParams2 = null;
        if (videoItemParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoItemParams = null;
        }
        InterfaceC1564960qiZ interfaceC1564960qiZLIZJ = videoItemParams.LIZJ();
        VideoItemParams videoItemParams3 = this.v;
        if (videoItemParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoItemParams2 = videoItemParams3;
        }
        AdOpenUtilsService.LIZ().LIZLLL(getQContext().context(), LJJIJLIJ(), videoItemParams2.LJ(), 65, interfaceC1564960qiZLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, final QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        C1025120cfr c1025120cfr = LJJIZ().feedItemFragment;
        if (c1025120cfr != null && c1025120cfr.isAdded()) {
            Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            this.v = videoItemParams;
            if (!this.s) {
                this.s = true;
                C1025120cfr c1025120cfr2 = videoItemParams.feedItemFragment;
                QLiveData<FollowStatus> qLiveData = ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr2, c1025120cfr2.getFactory()).get(FeedItemFragmentVM.class)).f10067t;
                C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                qLiveData.observe(feedItemFragment, new AbstractC1321470kNq<FollowStatus>() { // from class: X.0tZW
                    @Override // X.AbstractC1321470kNq
                    public final void LIZ(FollowStatus followStatus) {
                        Integer numValueOf;
                        List<AdLynxContainerModel> adLynxContainerModel;
                        FollowStatus data = followStatus;
                        Intrinsics.checkNotNullParameter(data, "data");
                        Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                        String followNotice = null;
                        if (awemeLJJIJLIJ != null) {
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ);
                            if (awemeRawAdLIZIZ != null) {
                                numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getFollowLibraId());
                            } else {
                                numValueOf = null;
                                if (awemeLJJIJLIJ == null) {
                                    return;
                                }
                            }
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ);
                            if (awemeRawAdLIZIZ2 != null) {
                                followNotice = awemeRawAdLIZIZ2.getFollowNotice();
                            }
                            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ);
                            if (awemeRawAdLIZIZ3 != null && (adLynxContainerModel = awemeRawAdLIZIZ3.getAdLynxContainerModel()) != null) {
                                Iterator<T> it = adLynxContainerModel.iterator();
                                while (it.hasNext()) {
                                    if (((AdLynxContainerModel) it.next()).getLynxType() == 13) {
                                        return;
                                    }
                                }
                            }
                            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ);
                            if (awemeRawAdLIZIZ4 == null || !awemeRawAdLIZIZ4.isHardAd() || !TextUtils.equals(data.getUserId(), awemeLJJIJLIJ.getAuthorUid()) || numValueOf == null || numValueOf.intValue() != 1 || TextUtils.isEmpty(followNotice)) {
                                return;
                            }
                            if (data.isFollowSuccess() && (data.getFollowStatus() == 1 || data.getFollowStatus() == 2)) {
                                C1674660tZV c1674660tZV = this.a;
                                if (followNotice == null) {
                                    followNotice = "关注成功，点击了解更多";
                                }
                                c1674660tZV.f3626t = followNotice;
                                if (!c1674660tZV.f10037m) {
                                    QUIManager qUIManager2 = qUIManager;
                                    if (qUIManager2 == null) {
                                        return;
                                    }
                                    qUIManager2.setVisibility(FeedBottomFollowAdSuccessModule.class, 0);
                                    return;
                                }
                                c1674660tZV.getQuery().LJJ(new ALambdaS864S0100000_33(this.a, 392));
                                return;
                            }
                            if (data.getFollowStatus() != 0) {
                                return;
                            }
                            C1674660tZV c1674660tZV2 = this.a;
                            if (!c1674660tZV2.u) {
                                return;
                            }
                            c1674660tZV2.LJJLIIIJLJLI();
                        }
                    }
                });
            }
        }
    }
}
