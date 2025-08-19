package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractC650090PVc;
import X.AbstractC650230PVq;
import X.AbstractC650250PVs;
import X.C0C07;
import X.C0PSE;
import X.C0PV5;
import X.C0PV8;
import X.C0PVZ;
import X.C0PW3;
import X.C0PWA;
import X.C0PWE;
import X.C0PX3;
import X.C0PX7;
import X.C0PX8;
import X.C0PX9;
import X.C0PXM;
import X.C0PXP;
import X.C0PYP;
import X.C0Q6W;
import X.C1621630sBy;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C269950AbG;
import X.C307640Bux;
import X.C315840CJn;
import X.C649780PTx;
import X.C650040PUx;
import X.C650050PUy;
import X.C650240PVr;
import X.C652010Pb2;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC281100AtF;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC649980PUr;
import X.InterfaceC654430Pew;
import X.InterfaceC657690PkC;
import X.InterfaceC657900PkX;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.frame.RecycleWidgetHelper;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.widget.MvLyricWidget;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvRoomChallengeViewWrapper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvMvMidiMicLabelAnim;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvModel;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvWidget;
import com.bytedance.android.livesdk.message.model.KtvMicLabelAnimData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class KtvStageWidget extends C0PX3<KtvRoomViewModel> implements InterfaceC657900PkX, C0PXP, InterfaceC649980PUr {
    public final AObjectS153S0100000_15 A;
    public final KtvContext f;
    public final C0PV5 g;
    public boolean h;
    public KtvMvControlAreaWidget i;
    public KtvMvMidiWidget j;
    public KtvMvWidget k;
    public MvLyricWidget l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC281100AtF f6771m;
    public KtvMvMidiMicLabelAnim n;
    public View o;
    public final CompositeDisposable p;
    public boolean q;
    public Boolean r;
    public final BaseCoreViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f6772t;
    public KtvDressSyncData u;
    public final C650050PUy v;
    public final AObjectS153S0100000_15 w;
    public final boolean x;
    public C0PX7 y;
    public C0PX7 z;

    @Override // X.InterfaceC649980PUr
    public final void O10() {
    }

    @Override // X.InterfaceC649980PUr
    public void Oe0() {
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
    }

    @Override // X.InterfaceC658790Ply
    public final void ZA0() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3da5;
    }

    @Override // X.InterfaceC657900PkX
    public final Widget getWidget() {
        return this;
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
    }

    @Override // X.C0PX3, X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC649980PUr
    public void sU0() {
    }

    @Override // X.C0PX3
    public final AbsKtvControlWidget.WidgetType Jg() {
        return AbsKtvControlWidget.WidgetType.KTV_MV;
    }

    @Override // X.InterfaceC658790Ply
    public final void p20() {
        KtvMvWidget ktvMvWidget = this.k;
        if (ktvMvWidget != null) {
            ktvMvWidget.p20();
        }
    }

    @Override // X.C0PX3, X.C0PX8
    public final ViewModelProvider.Factory getViewModelFactory() {
        final KtvContext ktvContext = this.f;
        final C0PV5 c0pv5 = this.g;
        return new ViewModelProvider.Factory(ktvContext, c0pv5) { // from class: X.0PTm
            public final KtvContext a;
            public final C0PV5 b;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new KtvRoomViewModel(this.a, this.b);
            }

            {
                Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
                Intrinsics.checkNotNullParameter(c0pv5, "dataEntity");
                this.a = ktvContext;
                this.b = c0pv5;
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        KtvMvMidiWidget ktvMvMidiWidget = this.j;
        if (ktvMvMidiWidget != null) {
            ktvMvMidiWidget.onResume();
        }
    }

    public final void zh() {
        if (this.i == null) {
            KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) this.d;
            KtvContext ktvContext = this.f;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.i = new KtvMvControlAreaWidget(ktvRoomViewModel, ktvContext, new KtvRoomChallengeViewWrapper(context, (KtvRoomViewModel) this.d));
            this.subWidgetManager.load(R.id.n0__res_0x7f0a5dc1, (Widget) this.i, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PX3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C0PW3 c0pw3 = this.f.L0;
        c0pw3.getClass();
        Class<?> cls = getClass();
        if (!C0PX8.class.isAssignableFrom(cls)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadKWidget class ERROR:");
            sb.append(cls);
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(C0PW3.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        } else if (c0pw3.LIZ.containsKey(cls)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("kwidget repeat:");
            sb3.append(cls);
            String strRelease2 = StringBuilderCache.release(sb3);
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(", invoke class :");
            sb4.append(C0PW3.class.getSimpleName());
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
        } else {
            c0pw3.LIZ.put(cls, this);
            Lg();
        }
        this.f.Cl1().getValue().LIZJ(this, 5.0f);
        this.f.f.LJ = false;
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        ALogger.e("coreVm排查", "mvstage onDestroy");
        this.f.Cl1().getValue().LJI(this);
        this.f.o.removeObserver(this.w);
        C0PW3 c0pw3 = this.f.L0;
        c0pw3.getClass();
        Class<?> clazz = getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C0PX8<?> c0px8Remove = c0pw3.LIZ.remove(clazz);
        if (c0px8Remove != null) {
            c0px8Remove.onUnLoad();
        }
        this.f.dl1().setValue(null);
        KtvMvControlAreaWidget ktvMvControlAreaWidget = this.i;
        if (ktvMvControlAreaWidget != null) {
            WidgetManager widgetManager = this.subWidgetManager;
            if (widgetManager != null) {
                widgetManager.unload(ktvMvControlAreaWidget);
            }
            this.i = null;
        }
        KtvMvMidiWidget ktvMvMidiWidget = this.j;
        if (ktvMvMidiWidget != null) {
            WidgetManager widgetManager2 = this.subWidgetManager;
            if (widgetManager2 != null) {
                widgetManager2.unload(ktvMvMidiWidget);
            }
            this.j = null;
        }
        this.p.dispose();
        this.f.f.LJ = true;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("ktv_mv_style_flag", Boolean.FALSE);
        }
        RxBus.LIZJ().LIZ(new C315840CJn(null, "KtvMvStageWidget"));
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyJl1 = this.f.jl1();
        if (interfaceC1162704ZyJl1 != null) {
            interfaceC1162704ZyJl1.setValue(0);
        }
        this.f.h.LIZJ(this);
        super.onDestroy();
    }

    public final void xh() {
        KeyEvent.Callback callbackInflate;
        InterfaceC281100AtF interfaceC281100AtF;
        KtvMvMidiMicLabelAnim ktvMvMidiMicLabelAnim;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData;
        MutableLiveData<KtvMicLabelAnimData> mutableLiveData;
        NextLiveData<Boolean> nextLiveData2;
        MutableLiveData<C0PX9> mutableLiveData2;
        MutableLiveData<C0PX9> mutableLiveData3;
        InterfaceC654430Pew interfaceC654430Pew;
        View view;
        ViewStub viewStub;
        KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) this.d;
        if (ktvRoomViewModel != null) {
            ktvRoomViewModel.kl1(this);
        }
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyJl1 = this.f.jl1();
        if (interfaceC1162704ZyJl1 != null) {
            interfaceC1162704ZyJl1.setValue(Integer.valueOf(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3f)));
        }
        View view2 = this.contentView;
        if (view2 != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n3l)) != null) {
            callbackInflate = viewStub.inflate();
        } else {
            callbackInflate = null;
        }
        if (callbackInflate instanceof InterfaceC281100AtF) {
            interfaceC281100AtF = (InterfaceC281100AtF) callbackInflate;
        } else {
            interfaceC281100AtF = null;
        }
        this.f6771m = interfaceC281100AtF;
        if (interfaceC281100AtF != null) {
            interfaceC281100AtF.setKtvRoomViewModel((KtvRoomViewModel) this.d);
        }
        Object obj = this.f6771m;
        if ((obj instanceof View) && (view = (View) obj) != null) {
            view.setVisibility(8);
        }
        View view3 = this.contentView;
        if (view3 != null) {
            ktvMvMidiMicLabelAnim = (KtvMvMidiMicLabelAnim) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.n01);
        } else {
            ktvMvMidiMicLabelAnim = null;
        }
        this.n = ktvMvMidiMicLabelAnim;
        if (ktvMvMidiMicLabelAnim != null) {
            ktvMvMidiMicLabelAnim.LIZIZ();
        }
        View view4 = this.contentView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.n1b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        enableSubWidgetManager();
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        zh();
        this.f.Kl1(this, false, new AConsumerS102S0100000_15(this, 283));
        View view5 = this.contentView;
        if ((view5 instanceof ViewGroup) && view5 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.qbg);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            MvLyricWidget mvLyricWidget = new MvLyricWidget(this, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new C0PYP() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget$initView$3$1
                @Override // X.C0PYP
                public final boolean LJII() {
                    return true;
                }

                @Override // X.C0PYP
                public final boolean LJIIJ() {
                    return true;
                }

                @Override // X.C0PYP
                public final boolean LJIIJJI() {
                    return true;
                }

                @Override // X.C0PYP
                public final KtvContext LIZ() {
                    return this.LIZ.f;
                }

                @Override // X.C0PYP
                public final List<SongUniqueInfo> LIZIZ() {
                    return this.LIZ.g.getMusicEntity().LIZIZ();
                }

                @Override // X.C0PYP
                public final MusicPanel LJ() {
                    return this.LIZ.g.getMusicEntity().LIZ();
                }

                @Override // X.C0PYP
                public final boolean currentUserIsSinger() {
                    return this.LIZ.f.Fl1();
                }

                @Override // X.C0PYP
                public final void LJIIIZ(int i) {
                    InterfaceC649820PUb value = this.LIZ.f.vl1().getValue();
                    if (value != null) {
                        value.B60(i);
                    }
                }

                @Override // X.C0PYP
                public final void LJI(C0PX7 receiver) {
                    Intrinsics.checkNotNullParameter(receiver, "receiver");
                    AObjectS153S0100000_15 aObjectS153S0100000_15 = new AObjectS153S0100000_15(receiver, 174);
                    KtvStageWidget ktvStageWidget = this.LIZ;
                    BaseCoreViewModel baseCoreViewModel = ktvStageWidget.s;
                    if (baseCoreViewModel != null) {
                        baseCoreViewModel.Yg0(ktvStageWidget, aObjectS153S0100000_15, false);
                    }
                    receiver.mT0(new ALambdaS540S0200000_15(this.LIZ, (KtvStageWidget) aObjectS153S0100000_15, (Observer<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>>) 58));
                    KtvStageWidget ktvStageWidget2 = this.LIZ;
                    KtvRoomViewModel ktvRoomViewModel2 = (KtvRoomViewModel) ktvStageWidget2.d;
                    if (ktvRoomViewModel2 != null) {
                        ktvRoomViewModel2.u = receiver;
                    }
                    ktvStageWidget2.y = receiver;
                }
            }, (KtvRoomViewModel) this.d);
            this.l = mvLyricWidget;
            mvLyricWidget.x = false;
            mvLyricWidget.LJI(null);
        }
        InterfaceC657690PkC interfaceC657690PkC = new InterfaceC657690PkC() { // from class: X.0PX4
            @Override // X.InterfaceC657690PkC
            public final KtvContext LIZ() {
                return this.LIZ.f;
            }

            @Override // X.InterfaceC657690PkC
            public final C657820PkP LIZJ() {
                return this.LIZ.f.p;
            }

            @Override // X.InterfaceC657690PkC
            public final DataCenter getDataCenter() {
                return this.LIZ.dataCenter;
            }

            @Override // X.InterfaceC657690PkC
            public final boolean currentUserIsSinger() {
                return this.LIZ.f.Fl1();
            }

            @Override // X.InterfaceC657690PkC
            public final long getRoomId() {
                return this.LIZ.g.getRoomEntity().getRoomId();
            }

            @Override // X.InterfaceC657690PkC
            public final List<MusicPanel> LIZLLL() {
                List<MusicPanel> listLIZJ = C269950AbG.LIZJ(this.LIZ.f);
                if (listLIZJ != null) {
                    return CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ);
                }
                return null;
            }

            @Override // X.InterfaceC657690PkC
            public final void LJFF(String str) {
                this.LIZ.f.dl1().setValue(str);
            }

            @Override // X.InterfaceC657690PkC
            public final void LJIIIIZZ(KtvMvViewModel receiver) {
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                AObjectS153S0100000_15 aObjectS153S0100000_15 = new AObjectS153S0100000_15(receiver, 197);
                KtvStageWidget ktvStageWidget = this.LIZ;
                BaseCoreViewModel baseCoreViewModel = ktvStageWidget.s;
                if (baseCoreViewModel != null) {
                    baseCoreViewModel.Yg0(ktvStageWidget, aObjectS153S0100000_15, ktvStageWidget.g.getRoomEntity().isAnchor());
                }
                new ALambdaS540S0200000_15(this.LIZ, (KtvStageWidget) aObjectS153S0100000_15, (Observer<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>>) 59);
                KtvStageWidget ktvStageWidget2 = this.LIZ;
                KtvRoomViewModel ktvRoomViewModel2 = (KtvRoomViewModel) ktvStageWidget2.d;
                if (ktvRoomViewModel2 != null) {
                    ktvRoomViewModel2.v = receiver;
                }
                ktvStageWidget2.z = receiver;
            }

            @Override // X.InterfaceC657690PkC
            public void onReportEvent(C0PX6 event) throws JSONException {
                Intrinsics.checkNotNullParameter(event, "event");
                C652010Pb2.LIZLLL(String.valueOf(event));
                Integer num = event.LIZIZ;
                if (num != null && num.intValue() == 0) {
                    C0PRG.LIZIZ.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("vId", event.LIZ);
                    Long l = event.LIZLLL;
                    if (l != null) {
                        jSONObject.put("gap", l.longValue());
                    }
                    C0PRG.LJJIIZI(LinkMonitorData.BusinessMvplayGap, jSONObject);
                    return;
                }
                Integer num2 = event.LIZIZ;
                if (num2 == null || num2.intValue() != 2) {
                    return;
                }
                C0PRG.LIZIZ.getClass();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("vId", event.LIZ);
                jSONObject2.put("des", event.LJ);
                Integer num3 = event.LJFF;
                if (num3 != null) {
                    jSONObject2.put("code", num3.intValue());
                }
                C0PRG.LJJIIZI(LinkMonitorData.BusinessMvplayError, jSONObject2);
            }
        };
        View view6 = this.contentView;
        Intrinsics.checkNotNull(view6, "null cannot be cast to non-null type android.view.ViewGroup");
        RecycleWidgetHelper.Builder builder = new RecycleWidgetHelper.Builder((ViewGroup) view6);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            builder.LJ = "mv_widget_recycle_key";
            builder.LIZLLL = dataCenter;
        }
        builder.LIZJ = interfaceC657690PkC;
        builder.LJFF = 2;
        builder.LJI = new ALambdaS899S0100000_15(this, 634);
        AFLambdaS312S0000000_15 cb = AFLambdaS312S0000000_15.get$arr$(186);
        Intrinsics.checkNotNullParameter(cb, "cb");
        builder.LJII = cb;
        KtvMvWidget ktvMvWidget = (KtvMvWidget) builder.LIZ(new ALambdaS1002S0100000_15(this, 12));
        long roomId = this.g.getRoomEntity().getRoomId();
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) ktvMvWidget.f;
        if (ktvMvViewModel != null) {
            KtvMvModel ktvMvModel = ktvMvViewModel.n;
            ktvMvModel.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRoomId:");
            sb.append(roomId);
            C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
            ktvMvModel.a = Long.valueOf(roomId);
        }
        this.k = ktvMvWidget;
        KeyEvent.Callback callback = ktvMvWidget.k;
        if ((callback instanceof InterfaceC654430Pew) && (interfaceC654430Pew = (InterfaceC654430Pew) callback) != null) {
            this.f.i.LIZIZ(interfaceC654430Pew);
        }
        RxUtilKt.LIZIZ(this.f.Jl1(new AConsumerS102S0100000_15(this, 284)), this.p);
        KtvRoomViewModel ktvRoomViewModel2 = (KtvRoomViewModel) this.d;
        if (ktvRoomViewModel2 != null && (mutableLiveData3 = ktvRoomViewModel2.C) != null) {
            C307640Bux.LIZ(mutableLiveData3, this, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget$initView$5
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((C0PX9) obj2).LJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj2, Object obj3) {
                    ((C0PX9) obj2).LJ = (Boolean) obj3;
                }
            }, new AObjectS153S0100000_15(this, 171));
        }
        KtvRoomViewModel ktvRoomViewModel3 = (KtvRoomViewModel) this.d;
        if (ktvRoomViewModel3 != null && (mutableLiveData2 = ktvRoomViewModel3.C) != null) {
            C307640Bux.LIZ(mutableLiveData2, this, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget$initView$7
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((C0PX9) obj2).LIZJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj2, Object obj3) {
                    ((C0PX9) obj2).LIZJ = (IImageModel) obj3;
                }
            }, new AObjectS153S0100000_15(this, 172));
        }
        KtvRoomViewModel ktvRoomViewModel4 = (KtvRoomViewModel) this.d;
        if (ktvRoomViewModel4 != null && (nextLiveData2 = ktvRoomViewModel4.l) != null) {
            nextLiveData2.observe(this, new AObjectS153S0100000_15(this, 173));
        }
        KtvRoomViewModel ktvRoomViewModel5 = (KtvRoomViewModel) this.d;
        if (ktvRoomViewModel5 != null && (mutableLiveData = ktvRoomViewModel5.g) != null) {
            mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 169));
        }
        new ALambdaS846S0100000_15(this, 481);
        KtvRoomViewModel ktvRoomViewModel6 = (KtvRoomViewModel) this.d;
        if (ktvRoomViewModel6 != null && (nextLiveData = ktvRoomViewModel6.k) != null) {
            nextLiveData.observe(this, new AObjectS153S0100000_15(this, 170));
        }
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if (!(abstractC650230PVq instanceof C0PV8) && !(abstractC650230PVq instanceof C649780PTx)) {
            return false;
        }
        return true;
    }

    public final void th(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
        Object obj;
        long j;
        if (c909610ZfY != null) {
            obj = c909610ZfY.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof C0PWA) {
            j = 500;
        } else {
            j = 1000;
        }
        this.p.add(Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15((C909610ZfY) c909610ZfY, (C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs>) this, (KtvStageWidget) 111), 285)));
    }

    public final void uh(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
        if (c909610ZfY == null) {
            return;
        }
        STATE state = c909610ZfY.LIZJ;
        if (state instanceof C0PWE) {
            if (this.f.Fl1()) {
                vh("onPreparing");
            }
        } else {
            if (!(state instanceof C0PWA) || !this.f.Fl1()) {
                return;
            }
            vh("onSinging");
        }
    }

    public final void vh(String source) {
        boolean zAreEqual;
        boolean z;
        boolean z2;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(source, "source");
        KtvContext ktvContext = this.f;
        boolean z3 = false;
        if (ktvContext != null && (mutableLiveData = ktvContext.o) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual && !C0PSE.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) this.d;
        if (ktvRoomViewModel != null && (curState = ktvRoomViewModel.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && KtvUtilsKt.LJJIIJZLJL(musicPanelLIZIZ)) {
            z2 = true;
            if (!z) {
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                if ((c650040PUxLIZ != null && (interfaceC1162204ZtHl1 = c650040PUxLIZ.hl1()) != null && interfaceC1162204ZtHl1.getValue().booleanValue()) || C0C07.LJJJJI.LIZ().booleanValue()) {
                    z3 = true;
                }
            }
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvMvStageWidget, initMidiViewAndSendMidiStatusSei: isChallenging = ");
        sb.append(z);
        sb.append(", supportScore = ");
        sb.append(z2);
        sb.append(", showMidi = ");
        sb.append(z3);
        sb.append(", source = ");
        sb.append(source);
        ALogger.i("ttlive_ktv", StringBuilderCache.release(sb));
        wh(z3, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        if (r1.longValue() == r3) goto L70;
     */
    @Override // X.C0PXP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ad(X.C650240PVr r8) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget.ad(X.0PVr):void");
    }

    @Override // X.InterfaceC658790Ply
    public final void s91(int i, int i2) {
        KtvMvWidget ktvMvWidget = this.k;
        if (ktvMvWidget != null) {
            ktvMvWidget.s91(i, i2);
        }
    }

    public KtvStageWidget(KtvContext ktvContext, C0PV5 dataEntity) {
        BaseCoreViewModel baseCoreViewModel;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        this.f = ktvContext;
        this.g = dataEntity;
        this.p = new CompositeDisposable();
        InterfaceC649360PSh value = ktvContext.ol1().getValue();
        if (value instanceof BaseCoreViewModel) {
            baseCoreViewModel = (BaseCoreViewModel) value;
        } else {
            baseCoreViewModel = null;
        }
        this.s = baseCoreViewModel;
        C650050PUy c650050PUy = ktvContext.h;
        this.v = c650050PUy;
        this.w = new AObjectS153S0100000_15(this, 168);
        c650050PUy.LIZ(this);
        this.x = C0Q6W.LJJLI();
        this.A = new AObjectS153S0100000_15(this, 175);
    }

    public final void wh(boolean z, boolean z2) {
        String strLJIJJLI;
        T t2;
        KtvMusic music;
        MusicPanel musicPanelLIZ = C269950AbG.LIZ(this.f);
        MvLyricWidget mvLyricWidget = null;
        if (musicPanelLIZ != null && (music = musicPanelLIZ.getMusic()) != null) {
            strLJIJJLI = music.LJIJJLI();
        } else {
            strLJIJJLI = null;
        }
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(strLJIJJLI);
        if (Intrinsics.areEqual(this.r, Boolean.FALSE)) {
            z4 = true;
        }
        if (z) {
            if (z4) {
                if (this.j == null && (t2 = this.d) != 0) {
                    KtvContext ktvContext = this.f;
                    Intrinsics.checkNotNull(t2);
                    KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) t2;
                    MvLyricWidget mvLyricWidget2 = this.l;
                    if (mvLyricWidget2 instanceof C0PXM) {
                        mvLyricWidget = mvLyricWidget2;
                    }
                    this.j = new KtvMvMidiWidget(ktvContext, ktvRoomViewModel, mvLyricWidget, this.o);
                    this.subWidgetManager.load(R.id.n1c, this.j, z2);
                }
            }
            this.q = z3;
        }
        KtvMvMidiWidget ktvMvMidiWidget = this.j;
        if (ktvMvMidiWidget != null) {
            this.subWidgetManager.unload(ktvMvMidiWidget);
            this.j = null;
        }
        z3 = false;
        this.q = z3;
    }
}
