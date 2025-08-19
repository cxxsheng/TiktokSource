package com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0PT6;
import X.C0PTG;
import X.C0PV5;
import X.C0PVZ;
import X.C0PWP;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C269880Ab9;
import X.C648980PQv;
import X.C653970PeC;
import X.C656340Pi1;
import X.C661960Pr5;
import X.C668970Q5s;
import X.C909610ZfY;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC648870PQk;
import X.InterfaceC649020PQz;
import X.InterfaceC649360PSh;
import X.InterfaceC650010PUu;
import X.InterfaceC654430Pew;
import X.InterfaceC661600PqV;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.GetMidiConfigResponse;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.MediaEngineFactory;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class RealTimeChorusMidiWidget extends MiddlewareRoomWidget implements ViewModelStoreOwner {
    public final KtvContext a;
    public final InterfaceC649020PQz b;
    public final InterfaceC648870PQk c;
    public final CompositeDisposable d;
    public RealTimeChorusMidiViewModel e;
    public KtvComponentMidiView f;
    public final ViewModelStore g;
    public final CompositeDisposable h;
    public Function0<Unit> i;
    public float j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final C648980PQv f6804m;
    public final C0PT6 n;
    public final C0PTG o;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38df;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ViewModelStore Kg() {
        return this.g;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return Kg();
    }

    public final double Ig() {
        MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData;
        Pair<Long, C656340Pi1> value;
        C656340Pi1 second;
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel = this.e;
        if (realTimeChorusMidiViewModel != null && (mutableLiveData = realTimeChorusMidiViewModel.o) != null && (value = mutableLiveData.getValue()) != null && (second = value.getSecond()) != null) {
            return second.LIZLLL;
        }
        return 0.0d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        this.d.clear();
        KtvComponentMidiView ktvComponentMidiView = this.f;
        if (ktvComponentMidiView != null) {
            ktvComponentMidiView.onDetach();
        }
        this.g.clear();
        if (!this.h.isDisposed()) {
            this.h.dispose();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        KtvContext ktvContextLJI;
        long roomId;
        InterfaceC650010PUu roomEntity;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        NextLiveData<Long> nextLiveData;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData2;
        KtvComponentMidiView ktvComponentMidiView;
        MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData;
        MutableLiveData<MidiConfig> mutableLiveData2;
        MutableLiveData<List<C653970PeC>> mutableLiveData3;
        super.onCreate();
        KtvComponentMidiView ktvComponentMidiView2 = (KtvComponentMidiView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dky);
        this.f = ktvComponentMidiView2;
        if (ktvComponentMidiView2 != null) {
            ktvComponentMidiView2.setPerformStrategy(this.o);
        }
        KtvComponentMidiView ktvComponentMidiView3 = this.f;
        if (ktvComponentMidiView3 != null) {
            ktvComponentMidiView3.ra(this.n);
        }
        final KtvComponentMidiView ktvComponentMidiView4 = this.f;
        InterfaceC649360PSh value = null;
        if ((ktvComponentMidiView4 instanceof InterfaceC654430Pew) && ktvComponentMidiView4 != null) {
            this.a.i.LIZIZ(ktvComponentMidiView4);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0PT4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function2<Boolean, Long, Unit> oneDrawCallback = ktvComponentMidiView4.getOneDrawCallback();
                        if (oneDrawCallback != null) {
                            oneDrawCallback.invoke(Boolean.TRUE, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }, C668970Q5s.LJJIFFI());
            }
        }
        final KtvContext ktvContext = this.a;
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel = (RealTimeChorusMidiViewModel) new ViewModelProvider(this, new ViewModelProvider.Factory(ktvContext) { // from class: X.0PTL
            public final KtvContext a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
                this.a = ktvContext;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(RealTimeChorusMidiViewModel.class)) {
                    return new RealTimeChorusMidiViewModel(this.a);
                }
                return new RealTimeChorusMidiViewModel(this.a);
            }
        }).get(RealTimeChorusMidiViewModel.class);
        this.e = realTimeChorusMidiViewModel;
        if (realTimeChorusMidiViewModel != null) {
            try {
                MediaEngineFactory.loadLibrary();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ktv.rea5.mid1.rea29", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.i(C269880Ab9.LIZIZ(), "MediaEngineFactory.loadLibrary fail, invoke class :".concat(RealTimeChorusMidiViewModel.class.getSimpleName()));
            }
            if (KtvSettingHelper.LJIJ()) {
                ktvContextLJI = realTimeChorusMidiViewModel.a;
            } else {
                KtvContext.L1.getClass();
                ktvContextLJI = C0PWP.LJI();
            }
            if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null) {
                value = interfaceC1162704ZyOl1.getValue();
            }
            realTimeChorusMidiViewModel.v = (BaseCoreViewModel) value;
            ((InterfaceC918970Zue) ktvContextLJI.ol1().onValueChanged().as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(realTimeChorusMidiViewModel, 710), 306));
            realTimeChorusMidiViewModel.Zk1();
            C0PV5 c0pv5 = realTimeChorusMidiViewModel.b;
            if (c0pv5 != null && (roomEntity = c0pv5.getRoomEntity()) != null) {
                roomId = roomEntity.getRoomId();
            } else {
                roomId = 0;
            }
            Observable<C941030aUE<GetMidiConfigResponse>> midiConfig = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getMidiConfig(roomId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = midiConfig.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(realTimeChorusMidiViewModel, 707), 306), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(realTimeChorusMidiViewModel, 708), 306));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, realTimeChorusMidiViewModel.d);
            }
        }
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel2 = this.e;
        if (realTimeChorusMidiViewModel2 != null && (mutableLiveData3 = realTimeChorusMidiViewModel2.l) != null) {
            mutableLiveData3.observe(this, new AObjectS153S0100000_15(this, 206));
        }
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel3 = this.e;
        if (realTimeChorusMidiViewModel3 != null && (mutableLiveData2 = realTimeChorusMidiViewModel3.f6802m) != null) {
            mutableLiveData2.observe(this, new AObjectS153S0100000_15(this, 207));
        }
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel4 = this.e;
        if (realTimeChorusMidiViewModel4 != null && (mutableLiveData = realTimeChorusMidiViewModel4.o) != null) {
            mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 208));
        }
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel5 = this.e;
        if (realTimeChorusMidiViewModel5 != null && (ktvComponentMidiView = this.f) != null) {
            ktvComponentMidiView.eb(realTimeChorusMidiViewModel5, this.o);
        }
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel6 = this.e;
        if (realTimeChorusMidiViewModel6 != null && (nextLiveData2 = realTimeChorusMidiViewModel6.u) != null) {
            nextLiveData2.observe(this, new AObjectS153S0100000_15(this, 209));
        }
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel7 = this.e;
        if (realTimeChorusMidiViewModel7 != null && (nextLiveData = realTimeChorusMidiViewModel7.f6803t) != null) {
            nextLiveData.observe(this, new AObjectS153S0100000_15(this, 210));
        }
        MidiSkinDressInfo value2 = this.a.xl1().getValue();
        KtvComponentMidiView ktvComponentMidiView5 = this.f;
        if (ktvComponentMidiView5 != null) {
            ktvComponentMidiView5.LJLLI(value2);
        }
        RxUtilKt.LIZIZ(this.a.xl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 712), 307)), this.h);
        Function0<Unit> function0 = this.i;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jg(java.lang.Long r14) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiWidget.Jg(java.lang.Long):void");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0PT6] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0PTG] */
    public RealTimeChorusMidiWidget(KtvContext ktvContext, RTChorusMidiRtsManager rTChorusMidiRtsManager, InterfaceC648870PQk singInfoProvider) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(singInfoProvider, "singInfoProvider");
        this.a = ktvContext;
        this.b = rTChorusMidiRtsManager;
        this.c = singInfoProvider;
        this.d = new CompositeDisposable();
        this.g = new ViewModelStore();
        this.h = new CompositeDisposable();
        this.l = -1;
        this.f6804m = new C648980PQv();
        this.n = new InterfaceC661600PqV() { // from class: X.0PT6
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
                return false;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZLLL() {
                return true;
            }
        };
        this.o = new C661960Pr5() { // from class: X.0PTG
            @Override // X.C661960Pr5, X.InterfaceC661320Pq3
            public final boolean LJZI() {
                return true;
            }

            @Override // X.C661960Pr5, X.InterfaceC661320Pq3
            public final boolean LLF() {
                return true;
            }

            @Override // X.C661960Pr5, X.InterfaceC661320Pq3
            public final int LJLLJ() {
                return C668970Q5s.LJIL();
            }
        };
    }
}
