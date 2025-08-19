package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractC1443570nYm;
import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.AbstractSurfaceHolderCallbackC657340Pjd;
import X.C0PSP;
import X.C0PSQ;
import X.C0PV5;
import X.C0PV8;
import X.C0PVZ;
import X.C0PX9;
import X.C0PXB;
import X.C0PXM;
import X.C0PXS;
import X.C1621630sBy;
import X.C183P;
import X.C183Q;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C307640Bux;
import X.C309360Bxj;
import X.C649660PTl;
import X.C650040PUx;
import X.C650050PUy;
import X.C650160PVj;
import X.C653970PeC;
import X.C656340Pi1;
import X.C661970Pr6;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC281100AtF;
import X.InterfaceC649360PSh;
import X.InterfaceC649980PUr;
import X.InterfaceC650010PUu;
import X.InterfaceC654430Pew;
import X.InterfaceC661600PqV;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.widget.MvLyricWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMidiSurfaceView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.stage.KtvMidiStageViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvOpusMidiWidget extends MiddlewareRoomWidget implements ViewModelStoreOwner, InterfaceC649980PUr {
    public final KtvContext a;
    public final KtvRoomViewModel b;
    public final C0PXM c;
    public final View d;
    public final CompositeDisposable e;
    public KtvMidiStageViewModel f;
    public C0PXB g;
    public InterfaceC281100AtF h;
    public final ViewModelStore i;
    public final CompositeDisposable j;
    public boolean k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6766m;
    public boolean n;
    public final C0PXS o;

    @Override // X.InterfaceC649980PUr
    public final void O10() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() {
    }

    public final ViewModelStore Kg() {
        return this.i;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return Kg();
    }

    public final void Ig() {
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        View viewAsView;
        C0PXB c0pxb = this.g;
        if (c0pxb != null && (viewAsView = c0pxb.asView()) != null) {
            viewAsView.setVisibility(0);
        }
        Object obj = this.g;
        if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
            abstractSurfaceHolderCallbackC657340Pjd.setBusinessVisible(0);
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd2;
        Object obj = this.g;
        if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd2 = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
            abstractSurfaceHolderCallbackC657340Pjd2.a = false;
        }
        if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
            abstractSurfaceHolderCallbackC657340Pjd.detachFromWindow("onBizHide");
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd2;
        Object obj = this.g;
        if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd2 = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
            abstractSurfaceHolderCallbackC657340Pjd2.a = true;
        }
        if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
            abstractSurfaceHolderCallbackC657340Pjd.attachFromWindow("onBizShow");
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (Build.VERSION.SDK_INT >= 26 && KtvSettingHelper.LJIJJLI() && ((Boolean) KtvSettingHelper.LJLJLLL.getValue()).booleanValue()) {
            return R.layout.__res_0x7f0d3daa;
        }
        return R.layout.__res_0x7f0d3da9;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        super.onResume();
        Object obj = this.g;
        if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null && abstractSurfaceHolderCallbackC657340Pjd.a) {
            if (!((Boolean) KtvSettingHelper.LJLIIL.getValue()).booleanValue() || !abstractSurfaceHolderCallbackC657340Pjd.b) {
                abstractSurfaceHolderCallbackC657340Pjd.attachFromWindow("widget resume");
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        ViewGroup viewGroup;
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        View viewAsView;
        this.e.clear();
        C0PXB c0pxb = this.g;
        if (c0pxb != null && (viewAsView = c0pxb.asView()) != null) {
            viewAsView.setVisibility(8);
        }
        Object obj = this.g;
        if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
            abstractSurfaceHolderCallbackC657340Pjd.setBusinessVisible(8);
        }
        View view = this.d;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        C0PXM c0pxm = this.c;
        if (c0pxm != null) {
            c0pxm.LIZ(null);
        }
        C0PXB c0pxb2 = this.g;
        if (c0pxb2 != null) {
            c0pxb2.onDetach();
        }
        this.i.clear();
        if (!this.j.isDisposed()) {
            this.j.dispose();
        }
        super.onDestroy();
    }

    public final void Jg() {
        C0PVZ c0pvz;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        View viewAsView;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData;
        C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> value2;
        KtvMidiStageViewModel ktvMidiStageViewModel = this.f;
        View view = null;
        if (ktvMidiStageViewModel != null && (nextLiveData = ktvMidiStageViewModel.e) != null && (value2 = nextLiveData.getValue()) != null) {
            c0pvz = value2.LIZJ;
        } else {
            c0pvz = null;
        }
        if (!(c0pvz instanceof C650160PVj)) {
            C0PXB c0pxb = this.g;
            if (c0pxb != null && (viewAsView = c0pxb.asView()) != null) {
                viewAsView.setVisibility(0);
            }
            Object obj = this.g;
            if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
                abstractSurfaceHolderCallbackC657340Pjd.setBusinessVisible(0);
            }
        }
        ALogger.i("midi-check", "onSongFeedbackHide");
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (interfaceC1162204ZtAl1 = value.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Boolean.FALSE);
        }
        Object obj2 = this.h;
        if (obj2 instanceof View) {
            view = (View) obj2;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setBackgroundColor(0);
        }
        View view3 = this.d;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        Function0<Unit> function0 = this.l;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        InterfaceC650010PUu roomEntity;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new KtvOpusMidiWidget$onBizEnterRoom$1(this), 282));
        }
        C0PSP.e.getClass();
        C0PSP c0pspLIZIZ = C0PSQ.LIZIZ();
        Map<String, String> anchorAbMap = null;
        if (c0pspLIZIZ != null) {
            C0PV5 value2 = this.a.fl1().getValue();
            if (value2 != null && (roomEntity = value2.getRoomEntity()) != null) {
                anchorAbMap = roomEntity.getAnchorAbMap();
            }
            c0pspLIZIZ.b = anchorAbMap;
        }
        Object obj = this.g;
        boolean z = obj instanceof KtvMidiSurfaceView;
        if (z) {
            AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd2 = (AbstractSurfaceHolderCallbackC657340Pjd) obj;
            if (abstractSurfaceHolderCallbackC657340Pjd2 != null) {
                abstractSurfaceHolderCallbackC657340Pjd2.a = true;
            }
            if (z) {
                AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd3 = (AbstractSurfaceHolderCallbackC657340Pjd) obj;
                if (abstractSurfaceHolderCallbackC657340Pjd3 != null) {
                    abstractSurfaceHolderCallbackC657340Pjd3.b = false;
                }
                if (z && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
                    abstractSurfaceHolderCallbackC657340Pjd.attachFromWindow("onBizEnterKtvRoom");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        KeyEvent.Callback callbackInflate;
        InterfaceC281100AtF interfaceC281100AtF;
        Map<String, String> anchorAbMap;
        C0PV8 value;
        KtvMidiStageViewModel ktvMidiStageViewModel;
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd2;
        View viewAsView;
        Observable<AbstractC1443570nYm<MidiSkinDressInfo>> observableOnValueChanged;
        Disposable disposableSubscribe;
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd3;
        View viewAsView2;
        InterfaceC649360PSh value2;
        C0PVZ curState;
        MutableLiveData<C0PX9> mutableLiveData;
        NextLiveData<Long> nextLiveData;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData2;
        C0PXB c0pxb;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData3;
        MutableLiveData<MidiConfig> mutableLiveData4;
        MutableLiveData<List<C653970PeC>> mutableLiveData5;
        InterfaceC650010PUu roomEntity;
        View view;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewStub viewStub;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewAsView3;
        C0PXB c0pxb2;
        super.onCreate();
        final C0PXB c0pxb3 = (C0PXB) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.n1d);
        this.g = c0pxb3;
        MusicPanel musicPanelLIZIZ = null;
        if ((c0pxb3 instanceof InterfaceC654430Pew) && c0pxb3 != null) {
            this.a.i.LIZIZ(c0pxb3);
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 != null) {
                TimonTransmit.android_view_View_postDelayed(viewGroup3, new Runnable() { // from class: X.0PXI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function2<Boolean, Long, Unit> oneDrawCallback = c0pxb3.getOneDrawCallback();
                        if (oneDrawCallback != null) {
                            oneDrawCallback.invoke(Boolean.TRUE, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }, C668970Q5s.LJJIFFI());
            }
        }
        ReadOnlyProperty readOnlyProperty = C668970Q5s.f1996t;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[252])).booleanValue() && (c0pxb2 = this.g) != null) {
            c0pxb2.setPerformStrategy(new C661970Pr6() { // from class: X.0PXR
                @Override // X.C661970Pr6, X.InterfaceC661320Pq3
                public final boolean LJZI() {
                    return true;
                }

                @Override // X.C661970Pr6, X.InterfaceC661320Pq3
                public final boolean LLF() {
                    return true;
                }

                @Override // X.C661970Pr6, X.InterfaceC661320Pq3
                public final int LJLLJ() {
                    return C668970Q5s.LJIL();
                }
            });
        }
        C0PXB c0pxb4 = this.g;
        if (c0pxb4 instanceof KtvMidiSurfaceView) {
            abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) c0pxb4;
        } else {
            abstractSurfaceHolderCallbackC657340Pjd = null;
        }
        if (abstractSurfaceHolderCallbackC657340Pjd != null) {
            if (this.n) {
                abstractSurfaceHolderCallbackC657340Pjd.a = true;
            } else {
                abstractSurfaceHolderCallbackC657340Pjd.a = false;
            }
        }
        if (c0pxb4 != 0) {
            c0pxb4.ra(this.o);
        }
        if (this.k) {
            C0PXB c0pxb5 = this.g;
            if (c0pxb5 != null && (viewAsView3 = c0pxb5.asView()) != null) {
                layoutParams = viewAsView3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = 0;
            }
        }
        View view2 = this.contentView;
        if (view2 != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n3m)) != null) {
            callbackInflate = viewStub.inflate();
        } else {
            callbackInflate = null;
        }
        if (callbackInflate instanceof InterfaceC281100AtF) {
            interfaceC281100AtF = (InterfaceC281100AtF) callbackInflate;
        } else {
            interfaceC281100AtF = null;
        }
        this.h = interfaceC281100AtF;
        if (interfaceC281100AtF != null) {
            interfaceC281100AtF.setKtvRoomViewModel(this.b);
        }
        if (((Boolean) C668970Q5s.s.getValue(null, kPropertyArr[251])).booleanValue()) {
            Object obj = this.h;
            if ((obj instanceof ViewGroup) && (view = (View) obj) != null) {
                View view3 = this.d;
                if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                        viewGroup.addView(view, layoutParams2);
                    }
                }
            }
        }
        this.contentView.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f06203d));
        Pair pairLIZ = C183P.LIZ(KtvOpusMidiWidget$initStageViewModel$pair$1.INSTANCE);
        C0PSP c0psp = (C0PSP) pairLIZ.getFirst();
        this.j.add((Disposable) pairLIZ.getSecond());
        C183Q.LIZ(C0PSP.class, c0psp);
        C0PV5 value3 = this.a.fl1().getValue();
        if (value3 != null && (roomEntity = value3.getRoomEntity()) != null) {
            anchorAbMap = roomEntity.getAnchorAbMap();
        } else {
            anchorAbMap = null;
        }
        c0psp.b = anchorAbMap;
        KtvMidiStageViewModel ktvMidiStageViewModel2 = (KtvMidiStageViewModel) new ViewModelProvider(this, new C649660PTl(this.a, this.b)).get(KtvMidiStageViewModel.class);
        this.f = ktvMidiStageViewModel2;
        if (ktvMidiStageViewModel2 != null) {
            ktvMidiStageViewModel2.onCreate(this);
        }
        KtvMidiStageViewModel ktvMidiStageViewModel3 = this.f;
        if (ktvMidiStageViewModel3 != null && (mutableLiveData5 = ktvMidiStageViewModel3.y) != null) {
            mutableLiveData5.observe(this, new AObjectS153S0100000_15(this, 185));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel4 = this.f;
        if (ktvMidiStageViewModel4 != null && (mutableLiveData4 = ktvMidiStageViewModel4.D) != null) {
            mutableLiveData4.observe(this, new AObjectS153S0100000_15(this, 186));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel5 = this.f;
        if (ktvMidiStageViewModel5 != null && (mutableLiveData3 = ktvMidiStageViewModel5.F) != null) {
            mutableLiveData3.observe(this, new AObjectS153S0100000_15(this, 187));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel6 = this.f;
        if (ktvMidiStageViewModel6 != null && (mutableLiveData2 = ktvMidiStageViewModel6.G) != null) {
            mutableLiveData2.observe(this, new AObjectS153S0100000_15(this, 188));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel7 = this.f;
        if (ktvMidiStageViewModel7 != null && (c0pxb = this.g) != null) {
            c0pxb.eb(ktvMidiStageViewModel7, null);
        }
        KtvMidiStageViewModel ktvMidiStageViewModel8 = this.f;
        if (ktvMidiStageViewModel8 != null && (nextLiveData2 = ktvMidiStageViewModel8.e) != null) {
            nextLiveData2.observe(this, new AObjectS153S0100000_15(this, BuildConfig.VERSION_CODE));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel9 = this.f;
        if (ktvMidiStageViewModel9 != null && (nextLiveData = ktvMidiStageViewModel9.c) != null) {
            nextLiveData.observe(this, new AObjectS153S0100000_15(this, 192));
        }
        RxUtilKt.LIZIZ(this.a.Jl1(new AConsumerS102S0100000_15(this, 290)), this.e);
        KtvRoomViewModel ktvRoomViewModel = this.b;
        if (ktvRoomViewModel != null && (mutableLiveData = ktvRoomViewModel.C) != null) {
            C307640Bux.LIZ(mutableLiveData, this, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvOpusMidiWidget$initStageViewModel$9
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((C0PX9) obj2).LJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj2, Object obj3) {
                    ((C0PX9) obj2).LJ = (Boolean) obj3;
                }
            }, new AObjectS153S0100000_15(this, 183));
        }
        this.b.l.observe(this, new AObjectS153S0100000_15(this, 184));
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1 = this.a.ol1();
        if (interfaceC1162704ZyOl1 != null && (value2 = interfaceC1162704ZyOl1.getValue()) != null && (curState = value2.getCurState()) != null) {
            musicPanelLIZIZ = curState.LIZIZ();
        }
        NextLiveData<C0PV8> nextLiveData3 = this.b.o;
        if (musicPanelLIZIZ == null && nextLiveData3.getValue() == null) {
            C0PXB c0pxb6 = this.g;
            if (c0pxb6 != null && (viewAsView2 = c0pxb6.asView()) != null) {
                viewAsView2.setVisibility(8);
            }
            Object obj2 = this.g;
            if ((obj2 instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd3 = (AbstractSurfaceHolderCallbackC657340Pjd) obj2) != null) {
                abstractSurfaceHolderCallbackC657340Pjd3.setBusinessVisible(8);
            }
        } else {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleEnterStage in singing");
            sb.append(", invoke class :");
            sb.append(KtvOpusMidiWidget.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            C0PXB c0pxb7 = this.g;
            if (c0pxb7 != null && (viewAsView = c0pxb7.asView()) != null) {
                viewAsView.setVisibility(0);
            }
            Object obj3 = this.g;
            if ((obj3 instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd2 = (AbstractSurfaceHolderCallbackC657340Pjd) obj3) != null) {
                abstractSurfaceHolderCallbackC657340Pjd2.setBusinessVisible(0);
            }
            Ig();
            if (nextLiveData3.getValue() != null && (value = nextLiveData3.getValue()) != null && (ktvMidiStageViewModel = this.f) != null) {
                ktvMidiStageViewModel.el1(value);
            }
        }
        C0PXM c0pxm = this.c;
        if (c0pxm != null) {
            c0pxm.LIZ(new AnonymousClass1(this));
        }
        InterfaceC1162704Zy<MidiSkinDressInfo> interfaceC1162704ZyXl1 = this.a.xl1();
        if (interfaceC1162704ZyXl1 != null && (observableOnValueChanged = interfaceC1162704ZyXl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 632), 282))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.j);
        }
        Function0<Unit> function0 = this.l;
        if (function0 != null) {
            function0.invoke();
        }
        C650050PUy c650050PUy = this.a.h;
        if (c650050PUy != null) {
            c650050PUy.LIZ(this);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvOpusMidiWidget$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, KtvOpusMidiWidget.class, "onListenerLyricPlayTimeCallback", "onListenerLyricPlayTimeCallback(Ljava/lang/Long;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke2(l);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Long l) {
            MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData;
            Pair<Long, C656340Pi1> value;
            C656340Pi1 second;
            C0PXB c0pxb;
            C0PVZ curState;
            KtvOpusMidiWidget ktvOpusMidiWidget = (KtvOpusMidiWidget) this.receiver;
            ktvOpusMidiWidget.getClass();
            if (l != null) {
                long jLongValue = l.longValue();
                KtvRoomViewModel ktvRoomViewModel = ktvOpusMidiWidget.b;
                if (ktvRoomViewModel != null && (curState = ktvRoomViewModel.getCurState()) != null) {
                    curState.LIZIZ();
                }
                KtvMidiStageViewModel ktvMidiStageViewModel = ktvOpusMidiWidget.f;
                if ((ktvMidiStageViewModel instanceof KtvMidiStageViewModel) && ktvMidiStageViewModel != null && (mutableLiveData = ktvMidiStageViewModel.F) != null && (value = mutableLiveData.getValue()) != null && (second = value.getSecond()) != null && (c0pxb = ktvOpusMidiWidget.g) != null) {
                    c0pxb.p1(second, l, false);
                }
                C0PXB c0pxb2 = ktvOpusMidiWidget.g;
                if (c0pxb2 != null) {
                    c0pxb2.V2(jLongValue);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0PXS] */
    public KtvOpusMidiWidget(KtvContext ktvContext, KtvRoomInteractViewModel mRoomViewModel, MvLyricWidget mvLyricWidget, View view) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(mRoomViewModel, "mRoomViewModel");
        this.a = ktvContext;
        this.b = mRoomViewModel;
        this.c = mvLyricWidget;
        this.d = view;
        this.e = new CompositeDisposable();
        this.i = new ViewModelStore();
        this.j = new CompositeDisposable();
        this.f6766m = Intrinsics.areEqual(C309360Bxj.LJIIJJI(this).isAnchor(), Boolean.TRUE);
        this.o = new InterfaceC661600PqV() { // from class: X.0PXS
            @Override // X.InterfaceC661600PqV
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZLLL() {
                return true;
            }
        };
    }
}
