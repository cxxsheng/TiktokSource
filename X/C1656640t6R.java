package X;

import Y.AObjectS170S0100000_33;
import android.R;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPinchPlayState;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.atlas.PhotoSaveBottomPanel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0t6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656640t6R extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1658360t9D f3562m;
    public IPinchViewModel n;
    public InterfaceC1657860t8P o;
    public ViewGroup p;
    public final RunnableC1656630t6Q q = new Runnable() { // from class: X.0t6Q
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            FragmentActivity activity;
            InterfaceC1656550t6I interfaceC1656550t6ILJIILJJIL = PhotosScaleService.INSTANCE.LJIILJJIL();
            Fragment fragment = this.a.c;
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            if (interfaceC1656550t6ILJIILJJIL.LIZLLL(activity)) {
                interfaceC1656550t6ILJIILJJIL.LJII(this.a.W()).LJIIIZ();
            }
        }
    };
    public final C1656660t6T r = new ByteXGenericLifecycleObserver() { // from class: X.0t6T
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_STOP) {
                onAppBackgrounded();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public final void onAppBackgrounded() {
            this.a.X();
        }
    };
    public final C1656650t6S s = new ByteXGenericLifecycleObserver() { // from class: X.0t6S
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_PAUSE) {
                onActivityPause();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onActivityPause() {
            this.a.X();
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final C1656710t6Y f3563t = new ViewPager.OnPageChangeListener() { // from class: X.0t6Y
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            boolean z;
            PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            photosScaleService.LJII(z);
            if (i != 0) {
                if (i != 1) {
                    IPinchViewModel iPinchViewModel = this.a.n;
                    if (iPinchViewModel != null) {
                        iPinchViewModel.Tx(true);
                        return;
                    }
                    return;
                }
                IPinchViewModel iPinchViewModel2 = this.a.n;
                if (iPinchViewModel2 == null) {
                    return;
                }
                iPinchViewModel2.Tx(true);
                return;
            }
            IPinchViewModel iPinchViewModel3 = this.a.n;
            if (iPinchViewModel3 == null) {
                return;
            }
            iPinchViewModel3.Tx(false);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPageSelected(int r4) {
            /*
                r3 = this;
                X.0t6R r0 = r3.a
                com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView r0 = r0.V()
                if (r0 == 0) goto L64
                com.bytedance.android.horizon.adapter.HorizonPagerAdapter$Holder r0 = r0.getLastSelectedViewHolder()
                if (r0 == 0) goto L64
                androidx.lifecycle.ViewModelProvider r1 = new androidx.lifecycle.ViewModelProvider
                com.bytedance.android.horizon.vm.HorizonVHOwner r0 = r0.getInnerOwner()
                r1.<init>(r0)
                java.lang.Class<com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM> r0 = com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM.class
                androidx.lifecycle.ViewModel r1 = r1.get(r0)
                java.lang.String r0 = "ViewModelProvider(innerOwner).get(VM::class.java)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM r1 = (com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM) r1
                if (r1 == 0) goto L64
                android.view.View r2 = r1.Yk1()
            L2a:
                boolean r0 = r2 instanceof com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView
                if (r0 == 0) goto L5a
                r1 = r2
                com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView r1 = (com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView) r1
                boolean r0 = r1.LJIILIIL()
                if (r0 == 0) goto L5a
                X.0t6R r0 = r3.a
                com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r0.n
                if (r0 == 0) goto L40
                r0.tS(r2)
            L40:
                X.0t6R r0 = r3.a
                com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r2 = r0.n
                if (r2 == 0) goto L5a
                int r0 = r1.hashCode()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                r0 = 6
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                r2.tF0(r0)
            L5a:
                X.0t6R r0 = r3.a
                X.0t9D r0 = r0.f3562m
                if (r0 == 0) goto L63
                r0.D91(r4)
            L63:
                return
            L64:
                r2 = 0
                goto L2a
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1656710t6Y.onPageSelected(int):void");
        }
    };
    public final C818390Vwo u = new InterfaceC1072160dtj() { // from class: X.0Vwo
        @Override // X.InterfaceC1072160dtj
        public final int LIZJ() {
            return this.LIZ.videoItemParams.LJI();
        }

        @Override // X.InterfaceC1072160dtj
        public final boolean LIZLLL() {
            return this.LIZ.videoItemParams.LJJJLIIL();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC1072160dtj
        public final void LIZ() {
            Integer num;
            FragmentActivity activity;
            C1657820t8L c1657820t8LWC;
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.LIZ.g;
            if (iFeedSlidesPhotosVM != null && (c1657820t8LWC = iFeedSlidesPhotosVM.wC()) != null) {
                num = (Integer) c1657820t8LWC.getValue();
            } else {
                num = null;
            }
            int iLJI = C0G0D.LJI(num);
            Fragment fragment = this.LIZ.c;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                C1656640t6R c1656640t6R = this.LIZ;
                PhotoSaveBottomPanel photoSaveBottomPanel = new PhotoSaveBottomPanel(activity, 0, c1656640t6R.j, iLJI, "pinch_view");
                photoSaveBottomPanel.setEnterFrom(c1656640t6R.h);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(photoSaveBottomPanel);
            }
        }

        @Override // X.InterfaceC1072160dtj
        public final void LIZIZ(boolean z) {
            FeedPinchPlayState.Type type;
            C1657820t8L c1657820t8LT41;
            InterfaceC818400Vwp interfaceC818400Vwp;
            if (z) {
                type = FeedPinchPlayState.Type.Pause;
            } else {
                type = FeedPinchPlayState.Type.Play;
            }
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.LIZ.g;
            if (iFeedSlidesPhotosVM != null && (c1657820t8LT41 = iFeedSlidesPhotosVM.t41()) != null && (interfaceC818400Vwp = (InterfaceC818400Vwp) c1657820t8LT41.getValue()) != null) {
                interfaceC818400Vwp.LIZ(new FeedPinchPlayState(type));
            }
        }
    };

    public final ICommonHorizonView V() {
        C1657820t8L c1657820t8LBh0;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null) {
            return (ICommonHorizonView) c1657820t8LBh0.getValue();
        }
        return null;
    }

    public final ViewGroup W() {
        ViewGroup viewGroup;
        FragmentActivity activity;
        ViewGroup viewGroup2 = this.p;
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        Fragment fragment = this.c;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        } else {
            viewGroup = null;
        }
        this.p = viewGroup;
        return viewGroup;
    }

    public final void X() {
        ViewGroup viewGroupW = W();
        if (viewGroupW != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewGroupW, this.q);
        }
        PhotosScaleService.INSTANCE.LJIILJJIL().LJ();
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        LifecycleOwner viewLifecycleOwner;
        Lifecycle lifecycle;
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this.r);
        Fragment fragment = this.c;
        if (fragment != null && fragment.isAdded() && fragment.getView() != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (lifecycle = viewLifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.s);
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        LifecycleOwner viewLifecycleOwner;
        Lifecycle lifecycle;
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this.r);
        Fragment fragment = this.c;
        if (fragment != null && fragment.isAdded() && fragment.getView() != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (lifecycle = viewLifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this.s);
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        C1025120cfr c1025120cfr;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        Fragment fragment2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        VideoItemParams videoItemParams = this.videoItemParams;
        Integer numValueOf = null;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        this.f3562m = feedPinchService.getPinchItemViewModel(c1025120cfr);
        this.g = C1303190juM.LIZ(fragment);
        InterfaceC1658360t9D interfaceC1658360t9D = this.f3562m;
        if (interfaceC1658360t9D != null) {
            ICommonHorizonView iCommonHorizonViewV = V();
            if (iCommonHorizonViewV != null) {
                numValueOf = Integer.valueOf(iCommonHorizonViewV.getCurrentPosition());
            }
            interfaceC1658360t9D.D91(C0G0D.LJI(numValueOf));
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (fragment2 = videoItemParams2.fragment) != null) {
            this.o = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment2, fragment2, this.h);
        }
        Context context = this.a;
        if (context != null && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) != null) {
            this.n = feedPinchService.getPinchViewModel(fragmentActivityTryAsFragmentActivity, this.h);
        }
        IPinchViewModel iPinchViewModel = this.n;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(fragment, new AObjectS170S0100000_33(this, 13));
        }
        ICommonHorizonView iCommonHorizonViewV2 = V();
        if (iCommonHorizonViewV2 != null) {
            iCommonHorizonViewV2.addOnPageChangeListener(this.f3563t);
        }
        ICommonHorizonView iCommonHorizonViewV3 = V();
        if (iCommonHorizonViewV3 != null) {
            iCommonHorizonViewV3.setPinchCallback(this.u);
        }
    }
}
