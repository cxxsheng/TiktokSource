package com.bytedance.android.live.effect.sticker.ui.stickerdialogv2;

import X.AbstractC1432810nHQ;
import X.C06W0;
import X.C07IB;
import X.C0X3O;
import X.C1303804wj;
import X.C1360670lP4;
import X.C1361270lQ2;
import X.C1427400n8h;
import X.C1427530n8u;
import X.C1431490nFI;
import X.C1431600nFT;
import X.C1431740nFh;
import X.C1432260nGX;
import X.C1432290nGa;
import X.C1432400nGl;
import X.C1432760nHL;
import X.C1435400nLb;
import X.C1436560nNT;
import X.C1484910odS;
import X.C1621630sBy;
import X.C183P;
import X.C183Q;
import X.C289910BHu;
import X.InterfaceC1424630n4E;
import X.InterfaceC1431810nFo;
import X.InterfaceC1432320nGd;
import X.InterfaceC1436340nN7;
import X.InterfaceC1461790o2A;
import X.InterfaceC701040RVb;
import X.InterfaceC846000X0p;
import Y.ACListenerS17S0200100_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS51S0100000_14;
import Y.ACListenerS66S0100000_29;
import Y.AConsumerS116S0100000_29;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.EffectDataFetchType;
import com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanel;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelStatus;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelStatusBundleKey;
import com.bytedance.android.live.effect.sticker.ui.aigc.HorizontalScrollItemSelector;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerAigcViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerBaseViewModelKt;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerPreviewStatus;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerRenderViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerSearchViewModel;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveStickerDialogV2 extends LiveDialogFragment {
    public static final C1427400n8h Companion = new C1427400n8h();
    public final C1431490nFI dataConfig;
    public final String defaultTabKey;
    public final InterfaceC1431810nFo dynamicProxy;
    public final boolean enableCampaign;
    public final boolean enableFavorite;
    public final boolean enableSearch;
    public final boolean enableSecondaryTab;
    public final LiveEffectScene liveEffectScene;
    public final String panel;
    public final List<LiveStickerDialog.Companion.SpecialTabType> specialTabList;
    public StickerAigcViewModel stickerAigcViewModel;
    public final List<InterfaceC1424630n4E> stickerApplyInterceptorList;
    public StickerDataViewModel stickerDataViewModel;
    public StickerDialogUIViewModel stickerDialogUIViewModel;
    public C1431600nFT stickerPreviewViewModel;
    public StickerRenderViewModel stickerRenderViewModel;
    public StickerSearchViewModel stickerSearchViewModel;
    public final LiveEffectContextFactoryDelegate$Type type;
    public C1432290nGa viewPagerAdapter;
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public final C1432760nHL<C1427530n8u> initialPageStatus = new C1432760nHL<>();
    public final C1432760nHL<InsertStickerInfo> insertStickerInfo = new C1432760nHL<>();
    public final C1432400nGl showTraceInfo = new C1432400nGl();

    public final void hide() {
        dismiss();
    }

    private final View getTopView() {
        View view = getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y3q);
        }
        return null;
    }

    private final void initDialogConfig() {
        setStyle(1, R.style.__res_0x7f120bd0);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0nHa
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.compositeDisposable.clear();
    }

    private final void hideTopView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y3q)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
    }

    private final void initFavoriteView() {
        final StickerFavoriteView stickerFavoriteView;
        View view = getView();
        if (view != null && (stickerFavoriteView = (StickerFavoriteView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ibz)) != null) {
            stickerFavoriteView.setFavoriteStatusListener(new InterfaceC846000X0p() { // from class: X.0nGo
                @Override // X.InterfaceC846000X0p
                public final void LIZ(Sticker sticker, boolean z) {
                    String str;
                    StickerDataViewModel stickerDataViewModel = this.LIZ.stickerDataViewModel;
                    if (stickerDataViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
                        stickerDataViewModel = null;
                    }
                    stickerDataViewModel.jl1(sticker, z);
                    if (z) {
                        str = "收藏成功";
                    } else {
                        str = "已取消收藏";
                    }
                    if (Build.VERSION.SDK_INT >= 30) {
                        stickerFavoriteView.setAccessibilityPaneTitle(str);
                    } else {
                        stickerFavoriteView.announceForAccessibility(str);
                    }
                }
            });
        }
    }

    private final void initPanelView() throws Throwable {
        initCommonView();
        initLoading();
        initViewPager();
        initStickerPreview();
        if (this.enableFavorite) {
            initFavoriteView();
        }
        if (this.enableSearch) {
            initSearchView();
        }
    }

    private final void initSearchView() {
        StickerSearchPageView stickerSearchPageView;
        View view = getView();
        if (view != null && (stickerSearchPageView = (StickerSearchPageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xdj)) != null) {
            StickerSearchPageView.D1(stickerSearchPageView, this.type, this.liveEffectScene, this);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        onCloseDialog();
        View topView = getTopView();
        if (topView != null) {
            TimonTransmit.android_view_View_post(topView, new Runnable() { // from class: X.0nHO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*com.bytedance.android.livesdk.LiveDialogFragment*/.dismiss();
                }
            });
        }
    }

    private final String getCurrentShowingTabName() {
        int currentItem;
        String name;
        ViewPager viewPager;
        View view = getView();
        if (view != null && (viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4z)) != null) {
            currentItem = viewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        StickerDataViewModel stickerDataViewModel = this.stickerDataViewModel;
        if (stickerDataViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
            stickerDataViewModel = null;
        }
        EffectCategoryModel effectCategoryModelHl1 = stickerDataViewModel.hl1(currentItem);
        if (effectCategoryModelHl1 == null || (name = effectCategoryModelHl1.getName()) == null) {
            return "";
        }
        return name;
    }

    private final void initCommonView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cca)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS66S0100000_29(this, 6));
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bws)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS66S0100000_29(this, 7));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.0n8u] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo] */
    private final void onStartShow() {
        this.initialPageStatus.LIZ = this.dynamicProxy.LJJJI();
        this.insertStickerInfo.LIZ = this.dynamicProxy.LIZ();
        C1432400nGl c1432400nGl = this.showTraceInfo;
        c1432400nGl.LIZ = true;
        c1432400nGl.LJII = System.currentTimeMillis();
        c1432400nGl.LJ = true;
        String str = this.panel;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1432400nGl.LIZIZ = str;
        c1432400nGl.LIZLLL = EffectDataFetchType.FetchByCategory;
    }

    private final void registerRxEvent() {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1360670lP4.class).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 27), 2)), this.compositeDisposable);
    }

    private final void initLoading() throws Throwable {
        LoadingStatusView loadingStatusView;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3b3e, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 335));
        }
        Context context = getContext();
        if (context != null) {
            liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
            int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
        }
        View view = getView();
        if (view != null && (loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
            C07IB c07ibLIZ = C07IB.LIZ(loadingStatusView.getContext());
            c07ibLIZ.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView;
            loadingStatusView.setBuilder(c07ibLIZ);
        }
    }

    private final void initStickerPreview() {
        TextView textView;
        SurfaceView surfaceView;
        View view = getView();
        if (view != null && (surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hj8)) != null) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.type).LIZ().LJJLI(surfaceView);
        }
        View view2 = getView();
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hj4)) != null) {
            textView.setText(this.dynamicProxy.LJFF());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 336));
        }
        tryShowEffectPreviewGuide();
    }

    private final void initViewPager() throws Resources.NotFoundException {
        LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip;
        ViewPager viewPager;
        if (getContext() == null) {
            return;
        }
        this.viewPagerAdapter = new C1432290nGa(getContext(), new WeakReference(this), this.type, this.liveEffectScene, this.enableSecondaryTab, false, "");
        View view = getView();
        if (view != null && (liveEffectPagerSlidingTabStrip = (LiveEffectPagerSlidingTabStrip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zvu)) != null) {
            liveEffectPagerSlidingTabStrip.setTextSelectedStyle(1);
            if (this.enableSearch) {
                Integer num = 0;
                liveEffectPagerSlidingTabStrip.f5759J.put(num.intValue(), new C0X3O());
            }
            View view2 = getView();
            if (view2 != null && (viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y4z)) != null) {
                viewPager.setOffscreenPageLimit(this.dataConfig.LIZIZ());
                viewPager.setAdapter(this.viewPagerAdapter);
                liveEffectPagerSlidingTabStrip.f = viewPager;
                viewPager.setOnPageChangeListener(liveEffectPagerSlidingTabStrip.c);
            }
            liveEffectPagerSlidingTabStrip.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0nG2
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x007d A[PHI: r1
                  0x007d: PHI (r1v7 java.lang.String) = (r1v4 java.lang.String), (r1v8 java.lang.String) binds: [B:35:0x007b, B:33:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:38:0x0083 A[PHI: r1
                  0x0083: PHI (r1v6 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:35:0x007b, B:37:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPageSelected(int r8) {
                    /*
                        r7 = this;
                        com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2 r0 = r7.a
                        com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel r5 = r0.stickerDialogUIViewModel
                        r6 = 0
                        if (r5 != 0) goto Ld
                        java.lang.String r0 = "stickerDialogUIViewModel"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        r5 = r6
                    Ld:
                        androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r5.p
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
                        r1.setValue(r0)
                        com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel r0 = r5.bl1()
                        if (r0 == 0) goto L88
                        com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel r4 = r0.hl1(r8)
                    L20:
                        com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel r0 = r5.bl1()
                        r3 = 1
                        java.lang.String r2 = ""
                        if (r0 == 0) goto L4a
                        if (r4 == 0) goto L31
                        java.lang.String r1 = r4.getKey()
                        if (r1 != 0) goto L32
                    L31:
                        r1 = r2
                    L32:
                        X.0nH1<java.lang.String, com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList> r0 = r0.p
                        java.lang.Object r0 = r0.LIZ(r1)
                        com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList r0 = (com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList) r0
                        if (r0 == 0) goto L72
                        java.util.List r0 = r0.getCategoryList()
                        if (r0 == 0) goto L72
                        boolean r0 = r0.isEmpty()
                        r0 = r0 ^ 1
                        if (r0 != r3) goto L72
                    L4a:
                        com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2 r0 = r7.a
                        com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel r0 = r0.stickerDataViewModel
                        if (r0 != 0) goto L70
                        java.lang.String r0 = "stickerDataViewModel"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    L55:
                        com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel r0 = r6.dl1()
                        if (r0 == 0) goto L62
                        java.lang.String r0 = r0.getName()
                        if (r0 == 0) goto L62
                        r2 = r0
                    L62:
                        com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2 r0 = r7.a
                        com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r1 = r0.type
                        com.bytedance.android.live.effect.api.LiveEffectScene r0 = r0.liveEffectScene
                        java.lang.String r0 = r0.getPage()
                        X.C1432260nGX.LJIIJ(r2, r3, r1, r0)
                        return
                    L70:
                        r6 = r0
                        goto L55
                    L72:
                        if (r4 == 0) goto L7a
                        java.lang.String r1 = r4.getKey()
                        if (r1 != 0) goto L7d
                    L7a:
                        r1 = r2
                        if (r4 == 0) goto L83
                    L7d:
                        java.lang.String r0 = r4.getName()
                        if (r0 != 0) goto L84
                    L83:
                        r0 = r2
                    L84:
                        r5.fl1(r1, r0, r2)
                        goto L4a
                    L88:
                        r4 = r6
                        goto L20
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1431950nG2.onPageSelected(int):void");
                }
            });
        }
    }

    private final void updateCurrentSelectSticker() {
        Sticker sticker;
        StickerRenderViewModel stickerRenderViewModel = this.stickerRenderViewModel;
        StickerDialogUIViewModel stickerDialogUIViewModel = null;
        if (stickerRenderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerRenderViewModel");
            stickerRenderViewModel = null;
        }
        Sticker value = stickerRenderViewModel.g.getValue();
        C1431600nFT c1431600nFT = this.stickerPreviewViewModel;
        if (c1431600nFT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerPreviewViewModel");
            c1431600nFT = null;
        }
        C1361270lQ2 value2 = c1431600nFT.g.getValue();
        if (value2 != null) {
            sticker = value2.LIZIZ;
        } else {
            sticker = null;
        }
        if (sticker != null) {
            StickerDialogUIViewModel stickerDialogUIViewModel2 = this.stickerDialogUIViewModel;
            if (stickerDialogUIViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
            } else {
                stickerDialogUIViewModel = stickerDialogUIViewModel2;
            }
            stickerDialogUIViewModel.hl1(sticker);
            return;
        }
        StickerDialogUIViewModel stickerDialogUIViewModel3 = this.stickerDialogUIViewModel;
        if (stickerDialogUIViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
        } else {
            stickerDialogUIViewModel = stickerDialogUIViewModel3;
        }
        stickerDialogUIViewModel.hl1(value);
    }

    public final void loadStickerData() {
        StickerDialogUIViewModel stickerDialogUIViewModel = this.stickerDialogUIViewModel;
        final StickerDataViewModel stickerDataViewModel = null;
        if (stickerDialogUIViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
            stickerDialogUIViewModel = null;
        }
        stickerDialogUIViewModel.h.LJIIIIZZ = System.currentTimeMillis();
        StickerDataViewModel stickerDataViewModel2 = this.stickerDataViewModel;
        if (stickerDataViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
        } else {
            stickerDataViewModel = stickerDataViewModel2;
        }
        String panel = this.panel;
        int iLIZLLL = this.dataConfig.LIZLLL();
        stickerDataViewModel.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        stickerDataViewModel.l.setValue(StickerLoadingStatus.Loading);
        stickerDataViewModel.fl1().LJ(iLIZLLL, 0, new InterfaceC1436340nN7() { // from class: X.0nGY
            @Override // X.InterfaceC1436340nN7
            public final void LIZ() {
                stickerDataViewModel.l.setValue(StickerLoadingStatus.Error);
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0135 A[PHI: r3
              0x0135: PHI (r3v8 java.lang.String) = (r3v5 java.lang.String), (r3v9 java.lang.String) binds: [B:35:0x0133, B:33:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x013b A[PHI: r3
              0x013b: PHI (r3v7 java.lang.String) = (r3v5 java.lang.String), (r3v8 java.lang.String) binds: [B:35:0x0133, B:37:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1436340nN7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel r23, com.bytedance.android.live.effect.base.EffectDataFetchCacheType r24) {
                /*
                    Method dump skipped, instructions count: 355
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1432270nGY.LIZIZ(com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel, com.bytedance.android.live.effect.base.EffectDataFetchCacheType):void");
            }
        }, panel, "", false, false, stickerDataViewModel.h);
    }

    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, X.0n8u] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    private final C1427530n8u getPageStatus() {
        String insertTabKey;
        Sticker sticker;
        String str;
        String insertTabKey2;
        ?? c1427530n8u;
        StickerDataViewModel stickerDataViewModel = this.stickerDataViewModel;
        if (stickerDataViewModel != null && stickerDataViewModel.s.LIZ != null) {
            StickerDataViewModel stickerDataViewModel2 = this.stickerDataViewModel;
            if (stickerDataViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
                stickerDataViewModel2 = null;
            }
            C1432760nHL<C1427530n8u> c1432760nHL = stickerDataViewModel2.s;
            C1427530n8u c1427530n8u2 = c1432760nHL.LIZ;
            c1432760nHL.LIZ = null;
            Intrinsics.checkNotNull(c1427530n8u2);
            c1427530n8u = c1427530n8u2;
        } else {
            InsertStickerInfo insertStickerInfo = this.insertStickerInfo.LIZ;
            boolean z = false;
            if (insertStickerInfo != null && (insertTabKey2 = insertStickerInfo.getInsertTabKey()) != null && insertTabKey2.length() > 0) {
                z = true;
            }
            long id = 0;
            if (z) {
                InsertStickerInfo insertStickerInfo2 = this.insertStickerInfo.LIZ;
                String str2 = "";
                if (insertStickerInfo2 == null || (insertTabKey = insertStickerInfo2.getInsertTabKey()) == null) {
                    insertTabKey = "";
                }
                InsertStickerInfo insertStickerInfo3 = this.insertStickerInfo.LIZ;
                InsertStickerInfo insertStickerInfo4 = insertStickerInfo3;
                if (insertStickerInfo4 != null && (str = insertStickerInfo4.LJII) != null) {
                    str2 = str;
                }
                InsertStickerInfo insertStickerInfo5 = insertStickerInfo3;
                if (insertStickerInfo5 != null && (sticker = insertStickerInfo5.getSticker()) != null) {
                    id = sticker.getId();
                }
                c1427530n8u = new C1427530n8u(insertTabKey, str2, id);
            } else {
                C1432760nHL<C1427530n8u> c1432760nHL2 = this.initialPageStatus;
                C1427530n8u c1427530n8u3 = c1432760nHL2.LIZ;
                if (c1427530n8u3 != null) {
                    c1432760nHL2.LIZ = null;
                    Intrinsics.checkNotNull(c1427530n8u3);
                    c1427530n8u = c1427530n8u3;
                } else {
                    String str3 = this.defaultTabKey;
                    c1427530n8u = new C1427530n8u(str3, str3, 0L);
                }
            }
        }
        this.initialPageStatus.LIZ = c1427530n8u;
        return c1427530n8u;
    }

    private final void onCloseDialog() {
        hideTopView();
        InterfaceC1431810nFo interfaceC1431810nFo = this.dynamicProxy;
        StickerDialogUIViewModel stickerDialogUIViewModel = this.stickerDialogUIViewModel;
        if (stickerDialogUIViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
            stickerDialogUIViewModel = null;
        }
        Sticker value = stickerDialogUIViewModel.n.getValue();
        StickerDialogUIViewModel stickerDialogUIViewModel2 = this.stickerDialogUIViewModel;
        if (stickerDialogUIViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
            stickerDialogUIViewModel2 = null;
        }
        interfaceC1431810nFo.LIZIZ(value, MapsKt__MapsKt.toMap(stickerDialogUIViewModel2.o));
        C1431600nFT c1431600nFT = this.stickerPreviewViewModel;
        if (c1431600nFT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerPreviewViewModel");
            c1431600nFT = null;
        }
        c1431600nFT.getClass();
        c1431600nFT.dl1(StickerPreviewStatus.None, null, MapsKt__MapsKt.emptyMap(), null);
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(c1431600nFT.d).LIZ().LJJLIIIIJ();
        savePageStatus();
        C1432290nGa c1432290nGa = this.viewPagerAdapter;
        if (c1432290nGa != null) {
            WeakReference<View> weakReference = c1432290nGa.k;
            if (weakReference != null) {
                weakReference.clear();
            }
            ((LinkedHashMap) c1432290nGa.l).clear();
            ((LinkedHashMap) c1432290nGa.f3324m).clear();
        }
        this.viewPagerAdapter = null;
        this.compositeDisposable.clear();
        this.insertStickerInfo.LIZ = null;
        this.initialPageStatus.LIZ = null;
        InterfaceC701040RVb interfaceC701040RVbLIZLLL = this.dynamicProxy.LIZLLL();
        if (interfaceC701040RVbLIZLLL != null) {
            interfaceC701040RVbLIZLLL.LIZ(this.panel);
        }
    }

    private final void tryShowEffectPreviewGuide() {
        HSImageView hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LiveEffectScene liveEffectScene = this.liveEffectScene;
        if (liveEffectScene == LiveEffectScene.Preview || liveEffectScene == LiveEffectScene.Live) {
            PluginProperty<Boolean> pluginProperty = InterfaceC1432320nGd.LJJIJIIJI;
            if (!pluginProperty.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                View view = getView();
                if (view != null) {
                    hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hj_);
                } else {
                    hSImageView = null;
                }
                ImageLoader.LJIIJ(hSImageView, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/webcast_native_resource_douyin/effect_preview/image_effect_preview_tips.png");
                View view2 = getView();
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hj7)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                View view3 = getView();
                if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hj7)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS51S0100000_14(this, 3));
                }
                RxUtilKt.LIZIZ(Observable.just("").delay(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS898S0100000_14(this, 45), 2)), this.compositeDisposable);
            }
        }
    }

    private final void initViewModel() {
        C1427530n8u pageStatus = getPageStatus();
        C1432400nGl c1432400nGl = this.showTraceInfo;
        String str = pageStatus.LIZ;
        c1432400nGl.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1432400nGl.LIZJ = str;
        C1432760nHL<InsertStickerInfo> c1432760nHL = this.insertStickerInfo;
        InsertStickerInfo insertStickerInfo = c1432760nHL.LIZ;
        c1432760nHL.LIZ = null;
        AbstractC1432810nHQ abstractC1432810nHQ = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS253S0300000_30(this, pageStatus, insertStickerInfo, 30)).LIZ(StickerDataViewModel.class);
        LiveEffectScene liveEffectScene = this.liveEffectScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(liveEffectScene.name());
        sb.append(StickerDataViewModel.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb), abstractC1432810nHQ);
        this.stickerDataViewModel = (StickerDataViewModel) abstractC1432810nHQ;
        AbstractC1432810nHQ abstractC1432810nHQ2 = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS914S0100000_30(this, 812)).LIZ(StickerSearchViewModel.class);
        LiveEffectScene liveEffectScene2 = this.liveEffectScene;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(liveEffectScene2.name());
        sb2.append(StickerSearchViewModel.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb2), abstractC1432810nHQ2);
        this.stickerSearchViewModel = (StickerSearchViewModel) abstractC1432810nHQ2;
        AbstractC1432810nHQ abstractC1432810nHQ3 = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS914S0100000_30(this, 813)).LIZ(StickerDialogUIViewModel.class);
        LiveEffectScene liveEffectScene3 = this.liveEffectScene;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(liveEffectScene3.name());
        sb3.append(StickerDialogUIViewModel.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb3), abstractC1432810nHQ3);
        this.stickerDialogUIViewModel = (StickerDialogUIViewModel) abstractC1432810nHQ3;
        AbstractC1432810nHQ abstractC1432810nHQ4 = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS914S0100000_30(this, 814)).LIZ(C1431600nFT.class);
        LiveEffectScene liveEffectScene4 = this.liveEffectScene;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(liveEffectScene4.name());
        sb4.append(C1431600nFT.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb4), abstractC1432810nHQ4);
        this.stickerPreviewViewModel = (C1431600nFT) abstractC1432810nHQ4;
        AbstractC1432810nHQ abstractC1432810nHQ5 = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS914S0100000_30(this, 815)).LIZ(StickerRenderViewModel.class);
        LiveEffectScene liveEffectScene5 = this.liveEffectScene;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(liveEffectScene5.name());
        sb5.append(StickerRenderViewModel.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb5), abstractC1432810nHQ5);
        this.stickerRenderViewModel = (StickerRenderViewModel) abstractC1432810nHQ5;
        AbstractC1432810nHQ abstractC1432810nHQ6 = (AbstractC1432810nHQ) C183P.LIZIZ(this, new ALambdaS914S0100000_30(this, 816)).LIZ(StickerAigcViewModel.class);
        LiveEffectScene liveEffectScene6 = this.liveEffectScene;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(liveEffectScene6.name());
        sb6.append(StickerAigcViewModel.class.getName());
        C183Q.LIZ(StringBuilderCache.release(sb6), abstractC1432810nHQ6);
        this.stickerAigcViewModel = (StickerAigcViewModel) abstractC1432810nHQ6;
    }

    private final void registerLiveData() {
        StickerDataViewModel stickerDataViewModel = this.stickerDataViewModel;
        StickerDialogUIViewModel stickerDialogUIViewModel = null;
        if (stickerDataViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
            stickerDataViewModel = null;
        }
        stickerDataViewModel.l.observe(this, new C1303804wj(new ALambdaS914S0100000_30(this, 819)));
        StickerDataViewModel stickerDataViewModel2 = this.stickerDataViewModel;
        if (stickerDataViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
            stickerDataViewModel2 = null;
        }
        stickerDataViewModel2.k.observe(this, new C1303804wj(new ALambdaS913S0100000_29(this, 25)));
        StickerDataViewModel stickerDataViewModel3 = this.stickerDataViewModel;
        if (stickerDataViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
            stickerDataViewModel3 = null;
        }
        stickerDataViewModel3.o.observe(this, new C1303804wj(new ALambdaS914S0100000_30(this, 820)));
        StickerDialogUIViewModel stickerDialogUIViewModel2 = this.stickerDialogUIViewModel;
        if (stickerDialogUIViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
            stickerDialogUIViewModel2 = null;
        }
        RxUtilKt.LIZIZ(StickerBaseViewModelKt.LIZ(stickerDialogUIViewModel2.al1(), new ALambdaS914S0100000_30(this, 821)), this.compositeDisposable);
        StickerRenderViewModel stickerRenderViewModel = this.stickerRenderViewModel;
        if (stickerRenderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerRenderViewModel");
            stickerRenderViewModel = null;
        }
        stickerRenderViewModel.g.observe(this, new C1303804wj(new ALambdaS914S0100000_30(this, 822)));
        C1431600nFT c1431600nFT = this.stickerPreviewViewModel;
        if (c1431600nFT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerPreviewViewModel");
            c1431600nFT = null;
        }
        c1431600nFT.g.observe(this, new C1303804wj(new ALambdaS914S0100000_30(this, 823)));
        StickerDialogUIViewModel stickerDialogUIViewModel3 = this.stickerDialogUIViewModel;
        if (stickerDialogUIViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
            stickerDialogUIViewModel3 = null;
        }
        stickerDialogUIViewModel3.n.observe(this, new C1303804wj(new ALambdaS914S0100000_30(this, 824)));
        StickerAigcViewModel stickerAigcViewModel = this.stickerAigcViewModel;
        if (stickerAigcViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAigcViewModel");
            stickerAigcViewModel = null;
        }
        stickerAigcViewModel.g.observe(this, new C1303804wj(new ALambdaS913S0100000_29(this, 26)));
        StickerAigcViewModel stickerAigcViewModel2 = this.stickerAigcViewModel;
        if (stickerAigcViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAigcViewModel");
            stickerAigcViewModel2 = null;
        }
        stickerAigcViewModel2.h.observe(this, new C1303804wj(new ALambdaS914S0100000_30(this, 825)));
        StickerAigcViewModel stickerAigcViewModel3 = this.stickerAigcViewModel;
        if (stickerAigcViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAigcViewModel");
            stickerAigcViewModel3 = null;
        }
        stickerAigcViewModel3.i.observe(this, new C1303804wj(new ALambdaS913S0100000_29(this, 24)));
        StickerAigcViewModel stickerAigcViewModel4 = this.stickerAigcViewModel;
        if (stickerAigcViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAigcViewModel");
            stickerAigcViewModel4 = null;
        }
        stickerAigcViewModel4.j.observe(this, new C1303804wj(new ALambdaS914S0100000_30(this, 817)));
        StickerDialogUIViewModel stickerDialogUIViewModel4 = this.stickerDialogUIViewModel;
        if (stickerDialogUIViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
        } else {
            stickerDialogUIViewModel = stickerDialogUIViewModel4;
        }
        RxUtilKt.LIZIZ(stickerDialogUIViewModel.Zk1().onEvent().subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS914S0100000_30(this, 818), 2)), this.compositeDisposable);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void savePageStatus() {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2.savePageStatus():void");
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, X.0n8u] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, X.0n8u] */
    public final void onCampaignCategoryInfoUpdate() {
        boolean z;
        String key;
        List<EffectCategoryModel> arrayList;
        List<EffectCategoryModel> arrayList2;
        String key2;
        StickerDataViewModel stickerDataViewModel = this.stickerDataViewModel;
        if (stickerDataViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
            stickerDataViewModel = null;
        }
        stickerDataViewModel.getClass();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1195d0);
        List<Sticker> value = stickerDataViewModel.o.getValue();
        if (value == null) {
            value = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((!value.isEmpty()) && stickerDataViewModel.g.contains(LiveStickerDialog.Companion.SpecialTabType.CAMPAIGN)) {
            z = true;
        } else {
            z = false;
        }
        List<EffectCategoryModel> value2 = stickerDataViewModel.k.getValue();
        if (value2 == null) {
            value2 = CollectionsKt__CollectionsKt.emptyList();
        }
        LiveStickerDialog.Companion.SpecialTabType specialTabType = LiveStickerDialog.Companion.SpecialTabType.CAMPAIGN;
        int iIl1 = StickerDataViewModel.il1(specialTabType.getTabKey(), value2, false);
        if (z) {
            if (iIl1 < 0) {
                List<EffectCategoryModel> value3 = stickerDataViewModel.k.getValue();
                if (value3 == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) value3)) == null) {
                    arrayList2 = new ArrayList<>();
                }
                Intrinsics.checkNotNull(strLJJIII);
                int iIl12 = StickerDataViewModel.il1(strLJJIII, arrayList2, true) + 1;
                if (iIl12 >= 0 && iIl12 < arrayList2.size()) {
                    EffectCategoryModel effectCategoryModel = new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
                    effectCategoryModel.setName(specialTabType.getTabName());
                    effectCategoryModel.setKey(specialTabType.getTabKey());
                    arrayList2.add(iIl12, effectCategoryModel);
                }
                C1432760nHL<C1427530n8u> c1432760nHL = stickerDataViewModel.s;
                EffectCategoryModel effectCategoryModelDl1 = stickerDataViewModel.dl1();
                if (effectCategoryModelDl1 != null && (key2 = effectCategoryModelDl1.getKey()) != null) {
                    strLJJIII = key2;
                }
                c1432760nHL.LIZ = new C1427530n8u(strLJJIII, 6);
                stickerDataViewModel.k.setValue(arrayList2);
                return;
            }
            return;
        }
        if (iIl1 < 0) {
            return;
        }
        EffectCategoryModel effectCategoryModelDl12 = stickerDataViewModel.dl1();
        if (effectCategoryModelDl12 == null || (key = effectCategoryModelDl12.getKey()) == null) {
            key = strLJJIII;
        }
        if (!Intrinsics.areEqual(key, specialTabType.getTabKey())) {
            strLJJIII = key;
        }
        List<EffectCategoryModel> value4 = stickerDataViewModel.k.getValue();
        if (value4 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value4)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.remove(iIl1);
        C1432760nHL<C1427530n8u> c1432760nHL2 = stickerDataViewModel.s;
        Intrinsics.checkNotNull(strLJJIII);
        c1432760nHL2.LIZ = new C1427530n8u(strLJJIII, 6);
        stickerDataViewModel.k.setValue(arrayList);
    }

    public final void onRenderStickerChange(Sticker sticker) {
        updateCurrentSelectSticker();
        updateAigcPanelStatus(sticker);
    }

    public final void onSelectStickerChange(Sticker sticker) {
        updateFavoriteView(sticker);
        updateHintView(sticker);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initDialogConfig();
        initViewModel();
    }

    public final void onAigcTaskPanelListenerChange(C06W0 c06w0) {
        View view;
        AigcTaskPanel aigcTaskPanel;
        if (c06w0 != null && (view = getView()) != null && (aigcTaskPanel = (AigcTaskPanel) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.adu)) != null) {
            aigcTaskPanel.setListener(c06w0);
        }
    }

    public final void onAigcTaskPanelVisibleChange(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.adu)) != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    private final void updateFavoriteView(Sticker sticker) {
        StickerFavoriteView stickerFavoriteView;
        View view = getView();
        if (view != null && (stickerFavoriteView = (StickerFavoriteView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ibz)) != null) {
            StickerDataViewModel stickerDataViewModel = this.stickerDataViewModel;
            if (stickerDataViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
                stickerDataViewModel = null;
            }
            stickerFavoriteView.LIZ(sticker, stickerDataViewModel.gl1().K4(sticker, stickerDataViewModel.e));
        }
    }

    private final void tryShowAigcInstruction(Sticker sticker) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveEffectScene liveEffectScene = this.liveEffectScene;
        if (liveEffectScene == LiveEffectScene.Preview) {
            Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
            C1436560nNT<Boolean> LIVE_AIGC_STICKER_INSTRUCTION_HAS_SHOW = InterfaceC1432320nGd.LJJJJLI;
            Intrinsics.checkNotNullExpressionValue(LIVE_AIGC_STICKER_INSTRUCTION_HAS_SHOW, "LIVE_AIGC_STICKER_INSTRUCTION_HAS_SHOW");
            if (!LIVE_AIGC_STICKER_INSTRUCTION_HAS_SHOW.LIZ(this.type).booleanValue()) {
                Intrinsics.checkNotNullParameter(this.liveEffectScene, "liveEffectScene");
                LIVE_AIGC_STICKER_INSTRUCTION_HAS_SHOW.LIZJ(this.type, Boolean.TRUE);
                long jCurrentTimeMillis = System.currentTimeMillis();
                View view = getView();
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.adh)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/live_aigc_teachingvideo.webp");
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.wz6);
                    if (draweeView != null) {
                        draweeView.setController(abstractDraweeControllerBuild);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.coo);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS17S0200100_2(jCurrentTimeMillis, this, sticker, 2));
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View bottomSheetView;
        LiveBottomSheetDialog liveBottomSheetDialog;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        ViewGroup.LayoutParams layoutParams = null;
        if ((dialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog) != null) {
            bottomSheetView = liveBottomSheetDialog.getBottomSheetView();
            if (bottomSheetView != null) {
                layoutParams = bottomSheetView.getLayoutParams();
            }
        } else {
            bottomSheetView = null;
        }
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        if (bottomSheetView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheetView, layoutParams);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            Window window = dialog2.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL();
                window.setAttributes(attributes);
                window.setGravity(80);
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4);
                if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setVisibility(8);
                }
            }
            dialog2.setCanceledOnTouchOutside(true);
        }
    }

    public final void onPanelLoadingStatusUpdate(StickerLoadingStatus stickerLoadingStatus) {
        LoadingStatusView loadingStatusView;
        LoadingStatusView loadingStatusView2;
        LoadingStatusView loadingStatusView3;
        int i = C1431740nFh.LIZ[stickerLoadingStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View view = getView();
                    if (view != null && (loadingStatusView3 = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
                        loadingStatusView3.LIZJ();
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            View view2 = getView();
            if (view2 == null || (loadingStatusView2 = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uje)) == null) {
                return;
            }
            loadingStatusView2.LIZLLL();
            return;
        }
        View view3 = getView();
        if (view3 == null || (loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.uje)) == null) {
            return;
        }
        loadingStatusView.LIZ();
    }

    private final void updateAigcPanelStatus(Sticker sticker) {
        String second;
        boolean z;
        AigcTaskPanel aigcTaskPanel;
        AigcTaskPanel aigcTaskPanel2;
        StickerAigcViewModel stickerAigcViewModel = this.stickerAigcViewModel;
        StickerAigcViewModel stickerAigcViewModel2 = null;
        if (stickerAigcViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAigcViewModel");
            stickerAigcViewModel = null;
        }
        MutableLiveData<Pair<Boolean, String>> mutableLiveData = stickerAigcViewModel.i;
        Boolean bool = Boolean.FALSE;
        Pair<Boolean, String> value = mutableLiveData.getValue();
        if (value == null || (second = value.getSecond()) == null) {
            second = "";
        }
        mutableLiveData.setValue(new Pair<>(bool, second));
        StickerAigcViewModel stickerAigcViewModel3 = this.stickerAigcViewModel;
        if (stickerAigcViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAigcViewModel");
            stickerAigcViewModel3 = null;
        }
        stickerAigcViewModel3.getClass();
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"", "", "", ""}).iterator();
        int i = 0;
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            i++;
            String str = (String) it.next();
            ILiveEffectComposerManager iLiveEffectComposerManager = (ILiveEffectComposerManager) stickerAigcViewModel3.f.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("amgOnly_live_bg_");
            sb.append(i);
            iLiveEffectComposerManager.LLLLZLLIL(StringBuilderCache.release(sb), str);
        }
        if (sticker == null || !sticker.isAigcSticker()) {
            z = false;
        }
        if (z) {
            View view = getView();
            if (view != null && (aigcTaskPanel2 = (AigcTaskPanel) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.adu)) != null) {
                aigcTaskPanel2.r = AigcTaskPanelStatus.Default;
                ((ArrayList) aigcTaskPanel2.s).clear();
                aigcTaskPanel2.v = 0L;
                HorizontalScrollItemSelector keywordSelectorContentView = aigcTaskPanel2.getKeywordSelectorContentView();
                if (keywordSelectorContentView != null) {
                    ((ArrayList) keywordSelectorContentView.c).clear();
                    keywordSelectorContentView.d = -1;
                    keywordSelectorContentView.scrollTo(0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(keywordSelectorContentView.getContainerLinearLayout());
                }
                aigcTaskPanel2.setCurrentEffectID(sticker.getId());
                aigcTaskPanel2.setKeywordList(CollectionsKt___CollectionsKt.toList(sticker.getAigcEffectInfo().getKeywordInfoMap().keySet()));
            }
            StickerAigcViewModel stickerAigcViewModel4 = this.stickerAigcViewModel;
            if (stickerAigcViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerAigcViewModel");
            } else {
                stickerAigcViewModel2 = stickerAigcViewModel4;
            }
            stickerAigcViewModel2.cl1(sticker);
            tryShowAigcInstruction(sticker);
            return;
        }
        View view2 = getView();
        if (view2 != null && (aigcTaskPanel = (AigcTaskPanel) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.adu)) != null) {
            aigcTaskPanel.setCurrentEffectID(0L);
            aigcTaskPanel.f5783t = null;
        }
        StickerAigcViewModel stickerAigcViewModel5 = this.stickerAigcViewModel;
        if (stickerAigcViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAigcViewModel");
        } else {
            stickerAigcViewModel2 = stickerAigcViewModel5;
        }
        stickerAigcViewModel2.cl1(sticker);
    }

    public final void onCategoryInfoListUpdate(List<? extends EffectCategoryModel> tabList) {
        ViewPager viewPager;
        LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip;
        StickerDialogUIViewModel stickerDialogUIViewModel = this.stickerDialogUIViewModel;
        StickerDataViewModel stickerDataViewModel = null;
        if (stickerDialogUIViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
            stickerDialogUIViewModel = null;
        }
        stickerDialogUIViewModel.h.LJIIIZ = System.currentTimeMillis();
        if (this.viewPagerAdapter == null) {
            initViewPager();
        }
        C1432290nGa c1432290nGa = this.viewPagerAdapter;
        if (c1432290nGa != null) {
            Intrinsics.checkNotNullParameter(tabList, "tabList");
            ((ArrayList) c1432290nGa.j).clear();
            ((ArrayList) c1432290nGa.j).addAll(tabList);
            c1432290nGa.notifyDataSetChanged();
        }
        View view = getView();
        if (view != null && (liveEffectPagerSlidingTabStrip = (LiveEffectPagerSlidingTabStrip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zvu)) != null) {
            liveEffectPagerSlidingTabStrip.LIZIZ();
        }
        View view2 = getView();
        if (view2 != null && (viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y4z)) != null) {
            StickerDataViewModel stickerDataViewModel2 = this.stickerDataViewModel;
            if (stickerDataViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerDataViewModel");
            } else {
                stickerDataViewModel = stickerDataViewModel2;
            }
            String tabKey = getPageStatus().LIZ;
            stickerDataViewModel.getClass();
            Intrinsics.checkNotNullParameter(tabKey, "tabKey");
            List<EffectCategoryModel> value = stickerDataViewModel.k.getValue();
            if (value == null) {
                value = CollectionsKt__CollectionsKt.emptyList();
            }
            viewPager.setCurrentItem(StickerDataViewModel.il1(tabKey, value, true));
        }
    }

    public final void onSearchPageStatusChange(boolean z) {
        StickerSearchPageView stickerSearchPageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        StickerSearchPageView stickerSearchPageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        StickerDialogUIViewModel stickerDialogUIViewModel = null;
        if (z) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hj5)) != null) {
                LayoutParamExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, C1621630sBy.LIZJ(522.0f));
            }
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xdj)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
            }
            View view3 = getView();
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.r___res_0x7f0a78f9)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
            }
            View view4 = getView();
            if (view4 != null && (stickerSearchPageView2 = (StickerSearchPageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.xdj)) != null) {
                stickerSearchPageView2.E1();
            }
            StickerDialogUIViewModel stickerDialogUIViewModel2 = this.stickerDialogUIViewModel;
            if (stickerDialogUIViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
            } else {
                stickerDialogUIViewModel = stickerDialogUIViewModel2;
            }
            KProperty<Object>[] kPropertyArr = StickerDialogUIViewModel.u;
            stickerDialogUIViewModel.fl1("search_0", "SEARCH", "");
            return;
        }
        View view5 = getView();
        if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.hj5)) != null) {
            LayoutParamExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, C1621630sBy.LIZJ(321.0f));
        }
        View view6 = getView();
        if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.xdj)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
        }
        View view7 = getView();
        if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.r___res_0x7f0a78f9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View view8 = getView();
        if (view8 != null && (stickerSearchPageView = (StickerSearchPageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.xdj)) != null) {
            stickerSearchPageView.hideKeyboard();
        }
        StickerDialogUIViewModel stickerDialogUIViewModel3 = this.stickerDialogUIViewModel;
        if (stickerDialogUIViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerDialogUIViewModel");
        } else {
            stickerDialogUIViewModel = stickerDialogUIViewModel3;
        }
        String tabKey = LiveStickerDialog.Companion.SpecialTabType.SEARCH.getTabKey();
        KProperty<Object>[] kPropertyArr2 = StickerDialogUIViewModel.u;
        stickerDialogUIViewModel.fl1(tabKey, "SEARCH", "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0159  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.android.livesdkapi.depend.model.Sticker$EffectTipsInfo] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.bytedance.android.livesdkapi.depend.model.Sticker$EffectTipsInfo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateHintView(com.bytedance.android.livesdkapi.depend.model.Sticker r14) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2.updateHintView(com.bytedance.android.livesdkapi.depend.model.Sticker):void");
    }

    public final void onPreviewStatusChange(C1361270lQ2 c1361270lQ2) {
        ImageView imageView;
        SurfaceView surfaceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView2;
        SurfaceView surfaceView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView3;
        C1484910odS icon;
        ImageView imageView4;
        SurfaceView surfaceView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        int i = C1431740nFh.LIZIZ[c1361270lQ2.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View view = getView();
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hj5)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                    }
                    View view2 = getView();
                    if (view2 != null && (surfaceView3 = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hj8)) != null) {
                        surfaceView3.setVisibility(8);
                    }
                    View view3 = getView();
                    if (view3 != null && (imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hj6)) != null) {
                        imageView4.setVisibility(0);
                    }
                    View view4 = getView();
                    IImageModel iImageModelLJ = null;
                    if (view4 != null) {
                        imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.hj6);
                    } else {
                        imageView3 = null;
                    }
                    Sticker sticker = c1361270lQ2.LIZIZ;
                    if (sticker != null && (icon = sticker.getIcon()) != null) {
                        iImageModelLJ = icon.LJ();
                    }
                    ImageUtil.LJ(imageView3, iImageModelLJ, 0);
                    Sticker sticker2 = c1361270lQ2.LIZIZ;
                    if (sticker2 != null) {
                        C1432260nGX.LIZIZ(false, sticker2, getCurrentShowingTabName(), this.type, this.liveEffectScene.getPage());
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                View view5 = getView();
                if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.hj5)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                View view6 = getView();
                if (view6 != null && (surfaceView2 = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.hj8)) != null) {
                    surfaceView2.setVisibility(0);
                }
                View view7 = getView();
                if (view7 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.hj6)) != null) {
                    imageView2.setVisibility(8);
                }
                Sticker sticker3 = c1361270lQ2.LIZIZ;
                if (sticker3 != null) {
                    C1432260nGX.LIZIZ(true, sticker3, getCurrentShowingTabName(), this.type, this.liveEffectScene.getPage());
                }
            }
        } else {
            View view8 = getView();
            if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.hj5)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View view9 = getView();
            if (view9 != null && (surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.hj8)) != null) {
                surfaceView.setVisibility(8);
            }
            View view10 = getView();
            if (view10 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.hj6)) != null) {
                imageView.setVisibility(8);
            }
        }
        updateCurrentSelectSticker();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        onStartShow();
        super.show(manager, str);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        onStartShow();
        super.showNow(manager, str);
    }

    public final void onAigcHintStatusChange(boolean z, String str) {
        TextView textView;
        int i;
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.adg)) != null) {
            textView.setText(str);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String str) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        onStartShow();
        return super.show(transaction, str);
    }

    public final void hideAigcInstruction(Sticker sticker, long j) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.adh)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
        C1432260nGX.LIZLLL(sticker, System.currentTimeMillis() - j, this.liveEffectScene.getPage());
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        registerLiveData();
        registerRxEvent();
        initPanelView();
        loadStickerData();
        InterfaceC701040RVb interfaceC701040RVbLIZLLL = this.dynamicProxy.LIZLLL();
        if (interfaceC701040RVbLIZLLL != null) {
            interfaceC701040RVbLIZLLL.LIZJ(this.panel);
        }
    }

    public final void onAigcTaskPanelStatusChange(AigcTaskPanelStatus aigcTaskPanelStatus, Bundle bundle) {
        AigcTaskPanel aigcTaskPanel;
        View view = getView();
        if (view != null && (aigcTaskPanel = (AigcTaskPanel) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.adu)) != null) {
            int i = C1431740nFh.LIZJ[aigcTaskPanelStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        String string = bundle.getString(AigcTaskPanelStatusBundleKey.Keyword.getKeyName(), "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        aigcTaskPanel.H1(string, bundle.getBoolean(AigcTaskPanelStatusBundleKey.ShowAnimation.getKeyName(), false));
                        return;
                    }
                    return;
                }
                aigcTaskPanel.E1(bundle.getBoolean(AigcTaskPanelStatusBundleKey.CanApplyBackgroundImage.getKeyName(), false));
                return;
            }
            String string2 = bundle.getString(AigcTaskPanelStatusBundleKey.Keyword.getKeyName(), "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            aigcTaskPanel.D1(string2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b09, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveStickerDialogV2(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type, LiveEffectScene liveEffectScene, InterfaceC1431810nFo interfaceC1431810nFo, List<? extends InterfaceC1424630n4E> list, String str, C1431490nFI c1431490nFI, List<? extends LiveStickerDialog.Companion.SpecialTabType> list2, String str2, boolean z) {
        this.type = liveEffectContextFactoryDelegate$Type;
        this.liveEffectScene = liveEffectScene;
        this.dynamicProxy = interfaceC1431810nFo;
        this.stickerApplyInterceptorList = list;
        this.panel = str;
        this.dataConfig = c1431490nFI;
        this.specialTabList = list2;
        this.defaultTabKey = str2;
        this.enableSecondaryTab = z;
        this.enableFavorite = list2.contains(LiveStickerDialog.Companion.SpecialTabType.FAVORITE);
        this.enableSearch = list2.contains(LiveStickerDialog.Companion.SpecialTabType.SEARCH);
        this.enableCampaign = list2.contains(LiveStickerDialog.Companion.SpecialTabType.CAMPAIGN);
    }
}
