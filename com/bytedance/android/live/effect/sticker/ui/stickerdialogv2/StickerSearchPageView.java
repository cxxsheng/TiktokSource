package com.bytedance.android.live.effect.sticker.ui.stickerdialogv2;

import X.AbstractC1432720nHH;
import X.C07IB;
import X.C0XNL;
import X.C1303204wd;
import X.C1304004wl;
import X.C1431410nFA;
import X.C1431860nFt;
import X.C1432580nH3;
import X.C1432840nHT;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import Y.AActionS591S0100000_30;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.ATListenerS452S0200000_30;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogListAdapter;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerSearchPageView;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerBaseViewModelKt;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerSearchViewModel;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2;
import defpackage.v2;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StickerSearchPageView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public LiveEffectContextFactoryDelegate$Type j;
    public LiveEffectScene k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public StickerDataViewModel f5785m;
    public StickerSearchViewModel n;
    public StickerDialogUIViewModel o;
    public LiveStickerDialogListAdapter p;
    public boolean q;
    public int r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<LifecycleOwner> f5786t;

    private final View getCancelButton() {
        return (View) this.d.getValue();
    }

    private final EditText getEditText() {
        return (EditText) this.i.getValue();
    }

    private final View getSearchBeyondView() {
        return (View) this.a.getValue();
    }

    public final LoadingStatusView getLoading() {
        return (LoadingStatusView) this.e.getValue();
    }

    public final FlowLayout getRecommendKeywordContainer() {
        return (FlowLayout) this.h.getValue();
    }

    public final StickerSearchBox getSearchBox() {
        return (StickerSearchBox) this.c.getValue();
    }

    public final TextView getSearchEmptyTextView() {
        return (TextView) this.f.getValue();
    }

    public final TextView getSearchRecommendTextView() {
        return (TextView) this.g.getValue();
    }

    public final RecyclerView getStickerRecyclerView() {
        return (RecyclerView) this.b.getValue();
    }

    public final void E1() {
        EditText editText = getEditText();
        if (editText != null) {
            editText.requestFocus();
        }
        C1303204wd.LIZIZ(getContext(), getEditText());
        StickerSearchBox searchBox = getSearchBox();
        if (searchBox != null) {
            searchBox.E1(true);
        }
    }

    public final void hideKeyboard() {
        EditText editText = getEditText();
        if (editText != null) {
            editText.clearFocus();
        }
        C1303204wd.LIZ(getContext(), getEditText());
        StickerSearchBox searchBox = getSearchBox();
        if (searchBox != null) {
            searchBox.E1(false);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.StickerSearchPageView", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_StickerSearchPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerSearchPageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSearchPageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 545));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 549));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 546));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 541));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 543));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 547));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 548));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 544));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 542));
        this.j = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        this.k = LiveEffectScene.Live;
        this.l = C1431860nFt.LIZJ;
        this.s = new CompositeDisposable();
        this.f5786t = new WeakReference<>(null);
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3b3a, this);
    }

    public static void D1(final StickerSearchPageView stickerSearchPageView, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, LifecycleOwner lifecycleOwner) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A interfaceC1616790s4A2;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        InterfaceC1616790s4A interfaceC1616790s4A3;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe3;
        InterfaceC1616790s4A interfaceC1616790s4A4;
        PublishSubject publishSubjectOnEvent4;
        Disposable disposableSubscribe4;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Disposable disposableLIZ;
        MutableLiveData<AbstractC1432720nHH<SearchEffectModel, C1432580nH3>> mutableLiveData;
        MutableLiveData<Sticker> mutableLiveData2;
        InterfaceC1616790s4A<Sticker> interfaceC1616790s4ADl1;
        PublishSubject publishSubjectOnEvent5;
        Disposable disposableSubscribe5;
        InterfaceC1616790s4A<Sticker> interfaceC1616790s4ACl1;
        PublishSubject publishSubjectOnEvent6;
        Disposable disposableSubscribe6;
        Completable completableYk1;
        Disposable disposableSubscribe7;
        String panel = C1431860nFt.LIZJ;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        stickerSearchPageView.j = type;
        stickerSearchPageView.k = scene;
        stickerSearchPageView.l = panel;
        stickerSearchPageView.f5786t.clear();
        stickerSearchPageView.f5786t = new WeakReference<>(lifecycleOwner);
        stickerSearchPageView.f5785m = (StickerDataViewModel) C1431410nFA.LIZ(stickerSearchPageView.k, StickerDataViewModel.class);
        stickerSearchPageView.n = (StickerSearchViewModel) C1431410nFA.LIZ(stickerSearchPageView.k, StickerSearchViewModel.class);
        stickerSearchPageView.o = (StickerDialogUIViewModel) C1431410nFA.LIZ(stickerSearchPageView.k, StickerDialogUIViewModel.class);
        StickerDataViewModel stickerDataViewModel = stickerSearchPageView.f5785m;
        if (stickerDataViewModel != null && (completableYk1 = stickerDataViewModel.Yk1()) != null && (disposableSubscribe7 = completableYk1.subscribe(new AActionS591S0100000_30(stickerSearchPageView, 18))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe7, stickerSearchPageView.s);
        }
        StickerDialogUIViewModel stickerDialogUIViewModel = stickerSearchPageView.o;
        if (stickerDialogUIViewModel != null && (interfaceC1616790s4ACl1 = stickerDialogUIViewModel.cl1()) != null && (publishSubjectOnEvent6 = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe6 = publishSubjectOnEvent6.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(stickerSearchPageView, 831), 366))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe6, stickerSearchPageView.s);
        }
        StickerDialogUIViewModel stickerDialogUIViewModel2 = stickerSearchPageView.o;
        if (stickerDialogUIViewModel2 != null && (interfaceC1616790s4ADl1 = stickerDialogUIViewModel2.dl1()) != null && (publishSubjectOnEvent5 = interfaceC1616790s4ADl1.onEvent()) != null && (disposableSubscribe5 = publishSubjectOnEvent5.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(stickerSearchPageView, 832), 366))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe5, stickerSearchPageView.s);
        }
        LifecycleOwner lifecycleOwner2 = stickerSearchPageView.f5786t.get();
        if (lifecycleOwner2 != null) {
            StickerDialogUIViewModel stickerDialogUIViewModel3 = stickerSearchPageView.o;
            if (stickerDialogUIViewModel3 != null && (mutableLiveData2 = stickerDialogUIViewModel3.n) != null) {
                mutableLiveData2.observe(lifecycleOwner2, new C1304004wl(new ALambdaS914S0100000_30(stickerSearchPageView, 833)));
            }
            StickerSearchViewModel stickerSearchViewModel = stickerSearchPageView.n;
            if (stickerSearchViewModel != null && (mutableLiveData = stickerSearchViewModel.f) != null) {
                mutableLiveData.observe(lifecycleOwner2, new C1304004wl(new ALambdaS914S0100000_30(stickerSearchPageView, 834)));
            }
        }
        StickerDataViewModel stickerDataViewModel2 = stickerSearchPageView.f5785m;
        if (stickerDataViewModel2 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) stickerDataViewModel2.f5787m.LIZ(stickerDataViewModel2, StickerDataViewModel.v[0])) != null && (disposableLIZ = StickerBaseViewModelKt.LIZ(interfaceC1162204Zt, new ALambdaS914S0100000_30(stickerSearchPageView, 835))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, stickerSearchPageView.s);
        }
        StickerSearchViewModel stickerSearchViewModel2 = stickerSearchPageView.n;
        if (stickerSearchViewModel2 != null && (interfaceC1616790s4A4 = (InterfaceC1616790s4A) stickerSearchViewModel2.i.LIZ(stickerSearchViewModel2, StickerSearchViewModel.f5791m[0])) != null && (publishSubjectOnEvent4 = interfaceC1616790s4A4.onEvent()) != null && (disposableSubscribe4 = publishSubjectOnEvent4.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS886S0100000_2(stickerSearchPageView, 38), 366))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, stickerSearchPageView.s);
        }
        StickerSearchViewModel stickerSearchViewModel3 = stickerSearchPageView.n;
        if (stickerSearchViewModel3 != null && (interfaceC1616790s4A3 = (InterfaceC1616790s4A) stickerSearchViewModel3.j.LIZ(stickerSearchViewModel3, StickerSearchViewModel.f5791m[1])) != null && (publishSubjectOnEvent3 = interfaceC1616790s4A3.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent3.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS886S0100000_2(stickerSearchPageView, 39), 366))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, stickerSearchPageView.s);
        }
        StickerSearchViewModel stickerSearchViewModel4 = stickerSearchPageView.n;
        if (stickerSearchViewModel4 != null && (interfaceC1616790s4A2 = (InterfaceC1616790s4A) stickerSearchViewModel4.k.LIZ(stickerSearchViewModel4, StickerSearchViewModel.f5791m[2])) != null && (publishSubjectOnEvent2 = interfaceC1616790s4A2.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(stickerSearchPageView, 836), 366))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, stickerSearchPageView.s);
        }
        StickerSearchViewModel stickerSearchViewModel5 = stickerSearchPageView.n;
        if (stickerSearchViewModel5 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) stickerSearchViewModel5.l.LIZ(stickerSearchViewModel5, StickerSearchViewModel.f5791m[3])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(stickerSearchPageView, 837), 366))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, stickerSearchPageView.s);
        }
        stickerSearchPageView.p = new LiveStickerDialogListAdapter(stickerSearchPageView.j, stickerSearchPageView.k, "search_0", "", new WeakReference(stickerSearchPageView.getStickerRecyclerView()));
        View searchBeyondView = stickerSearchPageView.getSearchBeyondView();
        if (searchBeyondView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchBeyondView, new ACListenerS40S0100000_2(stickerSearchPageView, 340));
        }
        RecyclerView stickerRecyclerView = stickerSearchPageView.getStickerRecyclerView();
        if (stickerRecyclerView != null) {
            stickerRecyclerView.setAdapter(stickerSearchPageView.p);
            stickerRecyclerView.setLayoutManager(new SSGridLayoutManager(stickerRecyclerView.getContext(), 5, 1));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(stickerRecyclerView, new ATListenerS452S0200000_30(stickerSearchPageView, stickerRecyclerView, 1));
        }
        View cancelButton = stickerSearchPageView.getCancelButton();
        if (cancelButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelButton, new ACListenerS40S0100000_2(stickerSearchPageView, 341));
        }
        LoadingStatusView loading = stickerSearchPageView.getLoading();
        if (loading != null) {
            C07IB c07ibLIZ = C07IB.LIZ(stickerSearchPageView.getContext());
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = null;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(stickerSearchPageView.getContext()), R.layout.__res_0x7f0d3b3e, null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(stickerSearchPageView, 342));
            c07ibLIZ.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Context context = stickerSearchPageView.getContext();
            if (context != null) {
                liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
                int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
            }
            c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView;
            loading.setBuilder(c07ibLIZ);
        }
        FlowLayout recommendKeywordContainer = stickerSearchPageView.getRecommendKeywordContainer();
        if (recommendKeywordContainer != null) {
            recommendKeywordContainer.setItemSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
            recommendKeywordContainer.setLineSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
        }
        StickerSearchBox searchBox = stickerSearchPageView.getSearchBox();
        if (searchBox != null) {
            searchBox.setEditTextOnKeyListener(new View.OnKeyListener() { // from class: X.0nH6
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    String content;
                    if (i != 66) {
                        return false;
                    }
                    StickerSearchBox searchBox2 = this.a.getSearchBox();
                    if (searchBox2 != null) {
                        content = searchBox2.getContent();
                    } else {
                        content = null;
                    }
                    if (content != null && content.length() != 0) {
                        StickerSearchPageView stickerSearchPageView2 = this.a;
                        stickerSearchPageView2.q = true;
                        LoadingStatusView loading2 = stickerSearchPageView2.getLoading();
                        if (loading2 != null) {
                            loading2.LIZLLL();
                        }
                        StickerSearchBox searchBox3 = stickerSearchPageView2.getSearchBox();
                        if (searchBox3 != null) {
                            searchBox3.I1();
                        }
                        this.a.hideKeyboard();
                    }
                    return true;
                }
            });
        }
        StickerSearchBox searchBox2 = stickerSearchPageView.getSearchBox();
        if (searchBox2 != null) {
            searchBox2.setOnChangeListener(new C1432840nHT() { // from class: X.0nGx
                @Override // X.InterfaceC1280804t1
                public final void LIZJ(String str, boolean z, boolean z2) {
                    String newContent = str;
                    Intrinsics.checkNotNullParameter(newContent, "newContent");
                    if (z) {
                        LoadingStatusView loading2 = this.LIZ.getLoading();
                        if (loading2 != null) {
                            loading2.LIZ();
                        }
                        TextView searchEmptyTextView = this.LIZ.getSearchEmptyTextView();
                        if (searchEmptyTextView != null) {
                            searchEmptyTextView.setVisibility(8);
                        }
                        RecyclerView stickerRecyclerView2 = this.LIZ.getStickerRecyclerView();
                        if (stickerRecyclerView2 != null) {
                            stickerRecyclerView2.setVisibility(4);
                        }
                        LiveStickerDialogListAdapter liveStickerDialogListAdapter = this.LIZ.p;
                        if (liveStickerDialogListAdapter != null) {
                            liveStickerDialogListAdapter.LLLLIL(CollectionsKt__CollectionsKt.emptyList());
                        }
                        StickerSearchViewModel stickerSearchViewModel6 = this.LIZ.n;
                        if (stickerSearchViewModel6 != null) {
                            stickerSearchViewModel6.h.setValue(StickerSearchViewModel.SearchStatus.None);
                        }
                        TextView searchRecommendTextView = this.LIZ.getSearchRecommendTextView();
                        if (searchRecommendTextView != null) {
                            searchRecommendTextView.setVisibility(0);
                        }
                        FlowLayout recommendKeywordContainer2 = this.LIZ.getRecommendKeywordContainer();
                        if (recommendKeywordContainer2 != null) {
                            recommendKeywordContainer2.setVisibility(0);
                        }
                    } else {
                        StickerSearchPageView stickerSearchPageView2 = this.LIZ;
                        boolean z3 = stickerSearchPageView2.q;
                        if (z3) {
                            stickerSearchPageView2.q = false;
                        }
                        int i = stickerSearchPageView2.r + 1;
                        stickerSearchPageView2.r = i;
                        TextView searchEmptyTextView2 = stickerSearchPageView2.getSearchEmptyTextView();
                        if (searchEmptyTextView2 != null) {
                            searchEmptyTextView2.setVisibility(8);
                        }
                        RecyclerView stickerRecyclerView3 = this.LIZ.getStickerRecyclerView();
                        if (stickerRecyclerView3 != null) {
                            stickerRecyclerView3.setVisibility(4);
                        }
                        LoadingStatusView loading3 = this.LIZ.getLoading();
                        if (loading3 != null) {
                            loading3.LIZLLL();
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (z2) {
                            this.LIZ.hideKeyboard();
                            StickerSearchBox searchBox3 = this.LIZ.getSearchBox();
                            if (searchBox3 != null) {
                                searchBox3.E1(false);
                            }
                        } else {
                            StickerSearchBox searchBox4 = this.LIZ.getSearchBox();
                            if (searchBox4 != null) {
                                searchBox4.E1(true);
                            }
                        }
                        final StickerSearchViewModel stickerSearchViewModel7 = this.LIZ.n;
                        if (stickerSearchViewModel7 != null) {
                            newContent = newContent;
                            final C1432580nH3 c1432580nH3 = new C1432580nH3(jCurrentTimeMillis, newContent, z3, z2, i);
                            stickerSearchViewModel7.h.setValue(StickerSearchViewModel.SearchStatus.Searching);
                            List<String> list = LiveEffectContext.LJII;
                            C1435400nLb.LIZ(stickerSearchViewModel7.c).LIZLLL().searchEffects("0", newContent, 60, 0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", stickerSearchViewModel7.e)), new ISearchEffectListenerV2() { // from class: X.0nGw
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2
                                public final void onFail(ExceptionResult e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    stickerSearchViewModel7.f.setValue(new C1432590nH4(c1432580nH3, e.getException()));
                                    stickerSearchViewModel7.h.setValue(StickerSearchViewModel.SearchStatus.SearchFinish);
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(SearchEffectResponseV2 searchEffectResponseV2) {
                                    SearchEffectResponseV2 response = searchEffectResponseV2;
                                    Intrinsics.checkNotNullParameter(response, "response");
                                    SearchEffectModel data = response.getData();
                                    if (data == null) {
                                        stickerSearchViewModel7.f.setValue(new C1432590nH4(c1432580nH3, new Exception("effect model is null")));
                                    } else {
                                        String search_id = data.getSearch_id();
                                        if (search_id == null) {
                                            search_id = "";
                                        }
                                        C1432580nH3 c1432580nH32 = c1432580nH3;
                                        String str2 = c1432580nH32.LIZ;
                                        C1432260nGX.LJIIIIZZ(System.currentTimeMillis() - c1432580nH3.LJ, search_id, c1432580nH32.LIZLLL, str2, stickerSearchViewModel7.d.getPage(), Intrinsics.areEqual(data.getUse_hot(), Boolean.TRUE));
                                        stickerSearchViewModel7.f.setValue(new C1432570nH2(data, c1432580nH3));
                                    }
                                    stickerSearchViewModel7.h.setValue(StickerSearchViewModel.SearchStatus.SearchFinish);
                                }
                            });
                        }
                        TextView searchRecommendTextView2 = this.LIZ.getSearchRecommendTextView();
                        if (searchRecommendTextView2 != null) {
                            searchRecommendTextView2.setVisibility(4);
                        }
                        FlowLayout recommendKeywordContainer3 = this.LIZ.getRecommendKeywordContainer();
                        if (recommendKeywordContainer3 != null) {
                            recommendKeywordContainer3.setVisibility(4);
                        }
                    }
                    StickerSearchViewModel stickerSearchViewModel8 = this.LIZ.n;
                    if (stickerSearchViewModel8 != null) {
                        stickerSearchViewModel8.g.setValue(newContent);
                    }
                }
            });
        }
    }
}
