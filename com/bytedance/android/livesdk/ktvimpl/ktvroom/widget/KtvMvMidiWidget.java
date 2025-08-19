package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractC1443570nYm;
import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0PSP;
import X.C0PSQ;
import X.C0PV5;
import X.C0PV8;
import X.C0PVZ;
import X.C0PX2;
import X.C0PX9;
import X.C0PXM;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C307640Bux;
import X.C649660PTl;
import X.C650040PUx;
import X.C650160PVj;
import X.C653970PeC;
import X.C656340Pi1;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC281100AtF;
import X.InterfaceC649360PSh;
import X.InterfaceC649980PUr;
import X.InterfaceC650010PUu;
import X.InterfaceC654430Pew;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.widget.MvLyricWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.stage.KtvMidiStageViewModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvMvMidiWidget extends MiddlewareRoomWidget implements ViewModelStoreOwner, InterfaceC649980PUr {
    public final KtvContext a;
    public final KtvRoomViewModel b;
    public final C0PXM c;
    public final View d;
    public final CompositeDisposable e;
    public KtvMidiStageViewModel f;
    public C0PX2 g;
    public InterfaceC281100AtF h;
    public final ViewModelStore i;
    public final CompositeDisposable j;

    @Override // X.InterfaceC649980PUr
    public final void O10() {
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3da2;
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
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
        C0PX2 c0px2 = this.g;
        if (c0px2 != null) {
            c0px2.setVisibility(0);
        }
        C0PX2 c0px22 = this.g;
        if (c0px22 != null) {
            c0px22.D1();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        C0PX2 c0px2 = this.g;
        if (c0px2 != null) {
            c0px2.onResume();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        this.e.clear();
        C0PX2 c0px2 = this.g;
        if (c0px2 != null) {
            c0px2.setVisibility(8);
        }
        C0PX2 c0px22 = this.g;
        if (c0px22 != null) {
            c0px22.onDetach();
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
        C0PX2 c0px2;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData;
        C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> value2;
        KtvMidiStageViewModel ktvMidiStageViewModel = this.f;
        View view = null;
        if (ktvMidiStageViewModel != null && (nextLiveData = ktvMidiStageViewModel.e) != null && (value2 = nextLiveData.getValue()) != null) {
            c0pvz = value2.LIZJ;
        } else {
            c0pvz = null;
        }
        if (!(c0pvz instanceof C650160PVj) && (c0px2 = this.g) != null) {
            c0px2.setVisibility(0);
        }
        ALogger.i("midi-check", "onSongFeedbackHide");
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (interfaceC1162204ZtAl1 = value.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Boolean.FALSE);
        }
        Object obj = this.h;
        if (obj instanceof View) {
            view = (View) obj;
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
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
        C0PX2 c0px2;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new KtvMvMidiWidget$onBizEnterRoom$1(this), 281));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel = this.f;
        if (ktvMidiStageViewModel != null && (c0px2 = this.g) != null) {
            c0px2.H1(ktvMidiStageViewModel);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Map<String, String> anchorAbMap;
        final C0PX2 c0px2;
        KeyEvent.Callback callbackInflate;
        InterfaceC281100AtF interfaceC281100AtF;
        C0PV8 value;
        KtvMidiStageViewModel ktvMidiStageViewModel;
        Observable<AbstractC1443570nYm<MidiSkinDressInfo>> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC649360PSh value2;
        C0PVZ curState;
        MutableLiveData<C0PX9> mutableLiveData;
        NextLiveData<Long> nextLiveData;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData2;
        C0PX2 c0px22;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData3;
        MutableLiveData<MidiConfig> mutableLiveData4;
        MutableLiveData<List<C653970PeC>> mutableLiveData5;
        ViewStub viewStub;
        InterfaceC650010PUu roomEntity;
        super.onCreate();
        C0PSQ c0psq = C0PSP.e;
        C0PV5 value3 = this.a.fl1().getValue();
        MusicPanel musicPanelLIZIZ = null;
        if (value3 != null && (roomEntity = value3.getRoomEntity()) != null) {
            anchorAbMap = roomEntity.getAnchorAbMap();
        } else {
            anchorAbMap = null;
        }
        c0psq.getClass();
        if (C0PSQ.LJFF(anchorAbMap)) {
            c0px2 = (C0PX2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.n1e);
        } else {
            c0px2 = (C0PX2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.n1d);
        }
        this.g = c0px2;
        if ((c0px2 instanceof InterfaceC654430Pew) && c0px2 != null) {
            this.a.i.LIZIZ(c0px2);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0PTu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function2<Boolean, Long, Unit> oneDrawCallback = c0px2.getOneDrawCallback();
                        if (oneDrawCallback != null) {
                            oneDrawCallback.invoke(Boolean.TRUE, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }, C668970Q5s.LJJIFFI());
            }
        }
        View view = this.contentView;
        if (view != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3m)) != null) {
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
        Pair pairLIZ = C183P.LIZ(KtvMvMidiWidget$initStageViewModel$pair$1.INSTANCE);
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        this.j.add((Disposable) pairLIZ.getSecond());
        C183Q.LIZ(C0PSP.class, c1627510sLS);
        KtvMidiStageViewModel ktvMidiStageViewModel2 = (KtvMidiStageViewModel) new ViewModelProvider(this, new C649660PTl(this.a, this.b)).get(KtvMidiStageViewModel.class);
        this.f = ktvMidiStageViewModel2;
        if (ktvMidiStageViewModel2 != null) {
            ktvMidiStageViewModel2.onCreate(this);
        }
        KtvMidiStageViewModel ktvMidiStageViewModel3 = this.f;
        if (ktvMidiStageViewModel3 != null && (mutableLiveData5 = ktvMidiStageViewModel3.y) != null) {
            mutableLiveData5.observe(this, new AObjectS153S0100000_15(this, 176));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel4 = this.f;
        if (ktvMidiStageViewModel4 != null && (mutableLiveData4 = ktvMidiStageViewModel4.D) != null) {
            mutableLiveData4.observe(this, new AObjectS153S0100000_15(this, 178));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel5 = this.f;
        if (ktvMidiStageViewModel5 != null && (mutableLiveData3 = ktvMidiStageViewModel5.F) != null) {
            mutableLiveData3.observe(this, new AObjectS153S0100000_15(this, 179));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel6 = this.f;
        if (ktvMidiStageViewModel6 != null && (mutableLiveData2 = ktvMidiStageViewModel6.G) != null) {
            mutableLiveData2.observe(this, new AObjectS153S0100000_15(this, 180));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel7 = this.f;
        if (ktvMidiStageViewModel7 != null && (c0px22 = this.g) != null) {
            c0px22.H1(ktvMidiStageViewModel7);
        }
        KtvMidiStageViewModel ktvMidiStageViewModel8 = this.f;
        if (ktvMidiStageViewModel8 != null && (nextLiveData2 = ktvMidiStageViewModel8.e) != null) {
            nextLiveData2.observe(this, new AObjectS153S0100000_15(this, 181));
        }
        KtvMidiStageViewModel ktvMidiStageViewModel9 = this.f;
        if (ktvMidiStageViewModel9 != null && (nextLiveData = ktvMidiStageViewModel9.c) != null) {
            nextLiveData.observe(this, new AObjectS153S0100000_15(this, 182));
        }
        RxUtilKt.LIZIZ(this.a.Jl1(new AConsumerS102S0100000_15(this, 288)), this.e);
        KtvRoomViewModel ktvRoomViewModel = this.b;
        if (ktvRoomViewModel != null && (mutableLiveData = ktvRoomViewModel.C) != null) {
            C307640Bux.LIZ(mutableLiveData, this, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvMvMidiWidget$initStageViewModel$9
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0PX9) obj).LJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0PX9) obj).LJ = (Boolean) obj2;
                }
            }, new AObjectS153S0100000_15(this, 198));
        }
        this.b.l.observe(this, new AObjectS153S0100000_15(this, 199));
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1 = this.a.ol1();
        if (interfaceC1162704ZyOl1 != null && (value2 = interfaceC1162704ZyOl1.getValue()) != null && (curState = value2.getCurState()) != null) {
            musicPanelLIZIZ = curState.LIZIZ();
        }
        NextLiveData<C0PV8> nextLiveData3 = this.b.o;
        if (musicPanelLIZIZ == null && nextLiveData3.getValue() == null) {
            C0PX2 c0px23 = this.g;
            if (c0px23 != null) {
                c0px23.setVisibility(8);
            }
        } else {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleEnterStage in singing");
            sb.append(", invoke class :");
            sb.append(KtvMvMidiWidget.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            C0PX2 c0px24 = this.g;
            if (c0px24 != null) {
                c0px24.setVisibility(0);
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
        if (interfaceC1162704ZyXl1 != null && (observableOnValueChanged = interfaceC1162704ZyXl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 631), 281))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.j);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvMvMidiWidget$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, KtvMvMidiWidget.class, "onListenerLyricPlayTimeCallback", "onListenerLyricPlayTimeCallback(Ljava/lang/Long;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke2(l);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Long l) {
            KtvMusic music;
            C0PX2 c0px2;
            MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData;
            Pair<Long, C656340Pi1> value;
            C656340Pi1 second;
            C0PX2 c0px22;
            C0PVZ curState;
            KtvMvMidiWidget ktvMvMidiWidget = (KtvMvMidiWidget) this.receiver;
            ktvMvMidiWidget.getClass();
            if (l != null) {
                long jLongValue = l.longValue();
                KtvRoomViewModel ktvRoomViewModel = ktvMvMidiWidget.b;
                MusicPanel musicPanelLIZIZ = null;
                if (ktvRoomViewModel != null && (curState = ktvRoomViewModel.getCurState()) != null) {
                    musicPanelLIZIZ = curState.LIZIZ();
                }
                KtvMidiStageViewModel ktvMidiStageViewModel = ktvMvMidiWidget.f;
                if ((ktvMidiStageViewModel instanceof KtvMidiStageViewModel) && ktvMidiStageViewModel != null && (mutableLiveData = ktvMidiStageViewModel.F) != null && (value = mutableLiveData.getValue()) != null && (second = value.getSecond()) != null && (c0px22 = ktvMvMidiWidget.g) != null) {
                    c0px22.E1(second, l);
                }
                C0PX2 c0px23 = ktvMvMidiWidget.g;
                if (c0px23 != null) {
                    c0px23.V2(jLongValue);
                }
                if (musicPanelLIZIZ != null && (music = musicPanelLIZIZ.getMusic()) != null) {
                    KtvMusic.Companion companion = KtvMusic.I;
                    long currentMusicDuration = companion.getCurrentMusicDuration(music);
                    if (currentMusicDuration > 0 && (c0px2 = ktvMvMidiWidget.g) != null) {
                        c0px2.I1(currentMusicDuration * 1000, companion.getRealProgress(music, jLongValue));
                    }
                }
            }
        }
    }

    public KtvMvMidiWidget(KtvContext ktvContext, KtvRoomViewModel mRoomViewModel, MvLyricWidget mvLyricWidget, View view) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(mRoomViewModel, "mRoomViewModel");
        this.a = ktvContext;
        this.b = mRoomViewModel;
        this.c = mvLyricWidget;
        this.d = view;
        this.e = new CompositeDisposable();
        this.i = new ViewModelStore();
        this.j = new CompositeDisposable();
    }
}
