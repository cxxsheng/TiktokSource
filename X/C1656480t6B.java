package X;

import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.slides.experiment.StorySlidesPhotosExperimentManager;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t6B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1656480t6B extends CommonHorizonPresenter {
    public boolean C1;
    public boolean v1;
    public int x1;
    public boolean y1;

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter, X.C818380Vwn
    public final void unBind() {
        super.unBind();
        this.v1 = false;
        this.H = 0;
        this.x1 = -1;
    }

    public boolean B0() {
        if (this.y1 && this.G && !this.P && getQContext().lifecycleOwner().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int y0() {
        /*
            r5 = this;
            X.0t8P r0 = r5.r
            r4 = 0
            if (r0 == 0) goto L3d
            X.0t6d r3 = r0.AW0()
            if (r3 == 0) goto L3e
            java.lang.String r1 = r3.LIZIZ
        Ld:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.getAid()
        L1b:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r2 = -1
            if (r0 == 0) goto L38
            if (r3 == 0) goto L39
            java.lang.String r1 = r3.LIZ
        L26:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.videoItemParams
            if (r0 == 0) goto L2e
            java.lang.String r4 = r0.getEventType()
        L2e:
            boolean r0 = android.text.TextUtils.equals(r1, r4)
            if (r0 == 0) goto L38
            if (r3 == 0) goto L38
            int r2 = r3.LIZJ
        L38:
            return r2
        L39:
            r1 = r4
            goto L26
        L3b:
            r0 = r4
            goto L1b
        L3d:
            r3 = r4
        L3e:
            r1 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1656480t6B.y0():int");
    }

    public void z0() {
        Fragment fragment;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            InterfaceC1657860t8P interfaceC1657860t8P = this.r;
            if (interfaceC1657860t8P != null) {
                interfaceC1657860t8P.fs(fragment, new AObjectS170S0100000_33(this, 393));
            }
            InterfaceC1657860t8P interfaceC1657860t8P2 = this.r;
            if (interfaceC1657860t8P2 != null) {
                interfaceC1657860t8P2.nl0(fragment, new AObjectS170S0100000_33(this, 394));
            }
            InterfaceC1657860t8P interfaceC1657860t8P3 = this.r;
            if (interfaceC1657860t8P3 != null) {
                interfaceC1657860t8P3.E31(fragment, new AObjectS170S0100000_33(this, 395));
            }
        }
    }

    @Override // X.C818380Vwn
    public final void T(VideoItemParams videoItemParams) {
        super.T(videoItemParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1656480t6B(View holderRootView) {
        super(holderRootView);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        this.x1 = -1;
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public void o0(boolean z) {
        if (z) {
            this.x1 = this.H;
        } else {
            this.x1 = -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        z0();
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final void k0(int i) {
        super.k0(i);
        if (C21629519e6.LJJJLIIL(this.j) && i == b0() - 1) {
            f0(0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public void onSlidesPhotoSelectedEvent(C1656760t6d event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onSlidesPhotoSelectedEvent(event);
        String str = event.LIZIZ;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && TextUtils.equals(event.LIZ, this.h)) {
            if (event.LIZLLL && this.C1) {
                IPlayController.DefaultImpls.startLoop$default(a0(), false, 1, null);
            }
            this.C1 = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public CommonHorizonConfig W(VideoItemParams videoItemParams) {
        long jLongValue;
        boolean z;
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.FEED);
        PhotosService photosService = PhotosService.LIZIZ;
        builder.scrollAnimationDuration(photosService.getSlidesPhotoScrollAnimationDuration(this.k, 700L));
        Aweme aweme = this.j;
        if (C21629519e6.LJJJLIIL(aweme)) {
            jLongValue = photosService.LJIIJ(aweme);
        } else {
            Lazy lazy = StorySlidesPhotosExperimentManager.LIZ;
            if (((Number) lazy.getValue()).longValue() > 0) {
                jLongValue = ((Number) lazy.getValue()).longValue();
            } else {
                jLongValue = 2000;
            }
        }
        builder.clipPlayDuration(jLongValue);
        builder.progressInterval(300L);
        builder.showStickerTag(true);
        builder.pinchEnabled(true);
        builder.dragEnabled(true);
        boolean z2 = false;
        if (b0() > 0) {
            z = true;
        } else {
            z = false;
        }
        builder.autoPlay(z);
        InterfaceC1657860t8P interfaceC1657860t8P = this.r;
        if (interfaceC1657860t8P != null && interfaceC1657860t8P.o90(this.k) == 1) {
            z2 = true;
        }
        builder.needOptAnim(z2);
        builder.useMusicBeatsDriver(true);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        d0(commonHorizonConfigBuild);
        return commonHorizonConfigBuild;
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final void n0(int i) {
        String aid;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        if (B0()) {
            this.M = true;
            VideoItemParams videoItemParams = this.d;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.LJJIL(this.j);
            }
        }
        if (C21629519e6.LJJJJI(this.j)) {
            if ((i == 0 && this.x1 == b0() - 1) || (i == b0() - 1 && this.x1 == 0)) {
                f0(0L);
                this.x1 = -1;
            } else if (i == 0 || i == b0() - 1) {
                this.x1 = i;
            }
        }
        InterfaceC1657860t8P interfaceC1657860t8P = this.r;
        if (interfaceC1657860t8P != null) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            interfaceC1657860t8P.yF(i, aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter, X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        String stringExtra;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        String aid;
        Integer numValueOf;
        String previousPage;
        String aid2;
        IPinchViewModel iPinchViewModel;
        FragmentActivity activity;
        Intent intent;
        super.bind(videoItemParams);
        if (videoItemParams == null) {
            return;
        }
        this.v1 = true;
        InterfaceC1657860t8P interfaceC1657860t8P = this.r;
        if (interfaceC1657860t8P != null) {
            interfaceC1657860t8P.Vq(this.k);
        }
        Fragment fragment = videoItemParams.fragment;
        String aid3 = null;
        if (fragment != null && (activity = fragment.getActivity()) != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("id");
        } else {
            stringExtra = null;
        }
        int i = this.H;
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        Context context = this.a;
        if (context != null) {
            fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        } else {
            fragmentActivityTryAsFragmentActivity = null;
        }
        this.u = feedPinchService.getPinchViewModel(fragmentActivityTryAsFragmentActivity, videoItemParams.getEventType());
        if (this.z) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(stringExtra, aid2) && (iPinchViewModel = this.u) != null) {
                iPinchViewModel.ft0();
            }
        }
        this.D.LJIILL = i;
        a0().setConfig(this.D);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiP bind  aid:");
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("  initPosition:");
        sb.append(i);
        sb.append(' ');
        StringBuilderCache.release(sb);
        ICommonHorizonView iCommonHorizonViewA0 = a0();
        CommonHorizonModel commonHorizonModel = new CommonHorizonModel(this.j, null, 6);
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ != null) {
            numValueOf = Integer.valueOf(feedParamLJJ.getPageType());
        } else {
            numValueOf = null;
        }
        commonHorizonModel.LJII = numValueOf;
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 != null) {
            previousPage = feedParamLJJ2.getPreviousPage();
        } else {
            previousPage = null;
        }
        commonHorizonModel.LJIIIIZZ = previousPage;
        V(commonHorizonModel);
        iCommonHorizonViewA0.bind(commonHorizonModel);
        int iY0 = y0();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryStartPlayByGallerySelect  aid:");
        Aweme aweme3 = this.j;
        if (aweme3 != null) {
            aid3 = aweme3.getAid();
        }
        sb2.append(aid3);
        sb2.append("  initPosition:");
        sb2.append(iY0);
        sb2.append(' ');
        StringBuilderCache.release(sb2);
        if (iY0 >= 0) {
            a0().setIsSelected(true);
            a0().setCurrentPosition(iY0, false, 0L, true, false);
        }
        this.C1 = true;
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final void m0(int i, float f, long j, boolean z) {
        QLiveData<C1348690l5k> qLiveData;
        String aid;
        this.y1 = z;
        C1655810t56 c1655810t56 = this.f;
        String aid2 = null;
        if (c1655810t56 != null && (qLiveData = c1655810t56.B) != null) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            qLiveData.setValue(new C1348690l5k(i, j, f, aid));
        }
        InterfaceC1657860t8P interfaceC1657860t8P = this.r;
        if (interfaceC1657860t8P != null) {
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            interfaceC1657860t8P.P21(new C1348690l5k(i, j, f, aid2));
        }
    }
}
