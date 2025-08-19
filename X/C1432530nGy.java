package X;

import Y.AActionS591S0100000_30;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS117S0100000_30;
import Y.AObserverS260S0100000_30;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432530nGy extends ConstraintLayout {
    public final String a;
    public final LiveEffectScene b;
    public final LiveEffectContextFactoryDelegate$Type c;
    public final WeakReference<LifecycleOwner> d;
    public final C1432210nGS e;
    public final Lazy f;
    public final Lazy g;
    public final CompositeDisposable h;
    public final Lazy i;
    public final Lazy j;

    private final LoadingStatusView getLoadingView() {
        return (LoadingStatusView) this.f.getValue();
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.g.getValue();
    }

    public final C1432540nGz getStickerDataViewModel() {
        return (C1432540nGz) C1431410nFA.LIZIZ(this.b, this.a, C1432540nGz.class);
    }

    public final C1432650nHA getStickerListAdapter() {
        return (C1432650nHA) this.j.getValue();
    }

    public final C1431920nFz getStickerListAdapterListener() {
        return (C1431920nFz) this.i.getValue();
    }

    public final C1431930nG0 getStickerRenderViewModel() {
        return (C1431930nG0) C1431410nFA.LIZIZ(this.b, this.a, C1431930nG0.class);
    }

    public final C1431870nFu getStickerUIViewModel() {
        return (C1431870nFu) C1431410nFA.LIZIZ(this.b, this.a, C1431870nFu.class);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Throwable {
        RecyclerView recyclerView;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A interfaceC1616790s4A2;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Sticker> mutableLiveData2;
        C1432560nH1<String, StickerLoadingStatus> c1432560nH1;
        C1432560nH1<String, List<Sticker>> c1432560nH12;
        Completable completableYk1;
        Disposable disposableSubscribe3;
        super.onAttachedToWindow();
        C1432540nGz stickerDataViewModel = getStickerDataViewModel();
        if (stickerDataViewModel != null && (completableYk1 = stickerDataViewModel.Yk1()) != null && (disposableSubscribe3 = completableYk1.subscribe(new AActionS591S0100000_30(this, 16))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.h);
        }
        LifecycleOwner lifecycleOwner = this.d.get();
        if (lifecycleOwner != null) {
            C1432540nGz stickerDataViewModel2 = getStickerDataViewModel();
            if (stickerDataViewModel2 != null && (c1432560nH12 = stickerDataViewModel2.e) != null) {
                c1432560nH12.LIZIZ(this.a, lifecycleOwner, new AObserverS260S0100000_30(this, 3));
            }
            C1432540nGz stickerDataViewModel3 = getStickerDataViewModel();
            if (stickerDataViewModel3 != null && (c1432560nH1 = stickerDataViewModel3.f) != null) {
                c1432560nH1.LIZIZ(this.a, lifecycleOwner, new AObserverS260S0100000_30(this, 2));
            }
            C1431930nG0 stickerRenderViewModel = getStickerRenderViewModel();
            if (stickerRenderViewModel != null && (mutableLiveData2 = stickerRenderViewModel.f) != null) {
                mutableLiveData2.observe(lifecycleOwner, new C2276408pD(new ALambdaS914S0100000_30(this, 798)));
            }
            C1431870nFu stickerUIViewModel = getStickerUIViewModel();
            if (stickerUIViewModel != null && (mutableLiveData = stickerUIViewModel.g) != null) {
                mutableLiveData.observe(lifecycleOwner, new C2276408pD(new ALambdaS914S0100000_30(this, 799)));
            }
        }
        C1431870nFu stickerUIViewModel2 = getStickerUIViewModel();
        if (stickerUIViewModel2 != null) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(stickerUIViewModel2.c).LIZ().LLLLLILLIL(stickerUIViewModel2.d, stickerUIViewModel2.h);
        }
        C1431870nFu stickerUIViewModel3 = getStickerUIViewModel();
        if (stickerUIViewModel3 != null && (interfaceC1616790s4A2 = (InterfaceC1616790s4A) stickerUIViewModel3.e.LIZ(stickerUIViewModel3, C1431870nFu.i[0])) != null && (publishSubjectOnEvent2 = interfaceC1616790s4A2.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 800), 356))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.h);
        }
        C1431870nFu stickerUIViewModel4 = getStickerUIViewModel();
        if (stickerUIViewModel4 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) stickerUIViewModel4.f.LIZ(stickerUIViewModel4, C1431870nFu.i[1])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 801), 356))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
        LoadingStatusView loadingView = getLoadingView();
        if (loadingView != null) {
            C07IB c07ibLIZ = C07IB.LIZ(getContext());
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = null;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3b3e, null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS42S0100000_4(this, 21));
            c07ibLIZ.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Context context = getContext();
            if (context != null) {
                liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
                int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
            }
            c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView;
            loadingView.setBuilder(c07ibLIZ);
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getStickerListAdapter());
        }
        RecyclerView recyclerView3 = getRecyclerView();
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView.ItemDecoration itemDecoration = this.e.LIZIZ;
        if (itemDecoration != null && (recyclerView = getRecyclerView()) != null) {
            recyclerView.addItemDecoration(itemDecoration);
        }
        C1432540nGz stickerDataViewModel4 = getStickerDataViewModel();
        if (stickerDataViewModel4 != null) {
            stickerDataViewModel4.Zk1(this.a);
        }
    }

    public final void D1(StickerLoadingStatus stickerLoadingStatus) {
        int i = C1431750nFi.LIZ[stickerLoadingStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LoadingStatusView loadingView = getLoadingView();
                    if (loadingView != null) {
                        loadingView.LIZ();
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            LoadingStatusView loadingView2 = getLoadingView();
            if (loadingView2 == null) {
                return;
            }
            loadingView2.LIZJ();
            return;
        }
        LoadingStatusView loadingView3 = getLoadingView();
        if (loadingView3 == null) {
            return;
        }
        loadingView3.LIZLLL();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.com.LiveCommonStickerListView", "com_bytedance_android_live_effect_common_LiveCommonStickerListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.04FH] */
    public C1432530nGy(Context mContext, LiveEffectScene scene, LiveEffectContextFactoryDelegate$Type type, WeakReference lifecycleOwner) throws Throwable {
        C1432210nGS c1432210nGS = new C1432210nGS(new InterfaceC1432220nGT() { // from class: X.04FH
            @Override // X.InterfaceC1432220nGT
            public final View LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new RelativeLayout(context) { // from class: X.04FG
                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.com.LiveCommonStickerItemView", "com_bytedance_android_live_effect_common_LiveCommonStickerItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        View view = new View(context);
                        view.setId(R.id.xn7);
                        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.effect.common.LiveCommonStickerItemView.<init>()");
                        int iLIZ = (int) C1752906my.LIZ(context, 58.0f);
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iLIZ, iLIZ);
                        layoutParams.topMargin = C1621630sBy.LIZJ(5.0f);
                        layoutParams.addRule(10);
                        layoutParams.addRule(14);
                        view.setBackgroundResource(R.drawable.__res_0x7f086741);
                        view.setVisibility(4);
                        addView(view, layoutParams);
                        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
                        simpleDraweeView.setId(R.id.image);
                        SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.live.effect.common.LiveCommonStickerItemView.<init>()");
                        simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                        C1752906my.LIZ(context, 8.0f);
                        int iLIZ2 = (int) C1752906my.LIZ(context, 48.0f);
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iLIZ2, iLIZ2);
                        layoutParams2.addRule(14);
                        layoutParams2.addRule(6);
                        layoutParams2.topMargin = C1621630sBy.LIZJ(10.0f);
                        addView(simpleDraweeView, layoutParams2);
                        View imageView = new ImageView(context);
                        imageView.setId(R.id.e3s);
                        SceneContextHookUtil.setViewInvokePoint(imageView, "com.bytedance.android.live.effect.common.LiveCommonStickerItemView.<init>()");
                        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams3.addRule(8, view.getId());
                        layoutParams3.addRule(7, view.getId());
                        imageView.setBackgroundResource(R.drawable.__res_0x7f08675b);
                        addView(imageView, layoutParams3);
                        View progressBar = new ProgressBar(context);
                        progressBar.setId(R.id.loading);
                        SceneContextHookUtil.setViewInvokePoint(progressBar, "com.bytedance.android.live.effect.common.LiveCommonStickerItemView.<init>()");
                        int iLIZ3 = (int) C1752906my.LIZ(context, 15.0f);
                        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iLIZ3, iLIZ3);
                        layoutParams4.addRule(14);
                        layoutParams4.addRule(6);
                        layoutParams4.topMargin = C1621630sBy.LIZJ(26.5f);
                        progressBar.setVisibility(4);
                        addView(progressBar, layoutParams4);
                        C10859046k c10859046k = new C10859046k(context);
                        c10859046k.setId(R.id.title);
                        SceneContextHookUtil.setViewInvokePoint(c10859046k, "com.bytedance.android.live.effect.common.LiveCommonStickerItemView.<init>()");
                        c10859046k.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06123b));
                        c10859046k.setTextSize(2, 11.0f);
                        c10859046k.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                        c10859046k.setSingleLine();
                        c10859046k.setMaxEms(5);
                        c10859046k.setFocusableInTouchMode(true);
                        c10859046k.setHorizontalFadingEdgeEnabled(true);
                        c10859046k.setImportantForAccessibility(2);
                        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams5.addRule(14);
                        layoutParams5.addRule(3, view.getId());
                        layoutParams5.topMargin = C1621630sBy.LIZJ(2.0f);
                        layoutParams5.bottomMargin = C1621630sBy.LIZJ(3.0f);
                        addView(c10859046k, layoutParams5);
                        View view2 = new View(context);
                        view2.setId(R.id.kzw);
                        SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.android.live.effect.common.LiveCommonStickerItemView.<init>()");
                        int iLIZ4 = (int) C1752906my.LIZ(context, 60.0f);
                        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(iLIZ4, iLIZ4);
                        layoutParams6.topMargin = C1621630sBy.LIZJ(5.0f);
                        layoutParams6.addRule(10);
                        layoutParams6.addRule(14);
                        view2.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061efa));
                        view2.setVisibility(4);
                        addView(view2, layoutParams6);
                    }
                };
            }
        }, 2);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super(mContext);
        this.a = "live_camera_move";
        this.b = scene;
        this.c = type;
        this.d = lifecycleOwner;
        this.e = c1432210nGS;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3b34, this, true);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 506));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 507));
        this.h = new CompositeDisposable();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 509));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 508));
    }
}
