package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0C07;
import X.C0PR3;
import X.C0PSE;
import X.C0PV1;
import X.C0PV5;
import X.C0PV9;
import X.C0PVZ;
import X.C0PX7;
import X.C0PX9;
import X.C0PXA;
import X.C0PXH;
import X.C0PXK;
import X.C0PXP;
import X.C0PYP;
import X.C1621630sBy;
import X.C269190Aa2;
import X.C270280Abn;
import X.C307640Bux;
import X.C315840CJn;
import X.C649480PSt;
import X.C650040PUx;
import X.C650050PUy;
import X.C650240PVr;
import X.C654710PfO;
import X.C657430Pjm;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC281100AtF;
import X.InterfaceC649360PSh;
import X.InterfaceC649440PSp;
import X.InterfaceC649820PUb;
import X.InterfaceC649980PUr;
import X.InterfaceC657900PkX;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.widget.MvLyricWidget;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvRoomChallengeViewWrapper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.DragLinearLayout;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusOrderSongButton;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvOpusMicLabelAnim;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusMvManager;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KClass;

/* loaded from: classes8.dex */
public final class KtvInteractElementWidget extends C0PR3 implements InterfaceC649980PUr, InterfaceC657900PkX, C0PXP {
    public boolean A;
    public final KtvContext d;
    public final C0PV5 e;
    public KtvRoomInteractViewModel f;
    public TextureView g;
    public DragLinearLayout h;
    public C649480PSt i;
    public FrameLayout j;
    public final int k;
    public KtvOpusMidiWidget l;

    /* renamed from: m, reason: collision with root package name */
    public C0PX7 f6763m;
    public final CompositeDisposable n;
    public final BaseCoreViewModel o;
    public MvLyricWidget p;
    public KtvDressSyncData q;
    public Integer r;
    public KtvOpusOrderSongButton s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC281100AtF f6764t;
    public final C650050PUy u;
    public View v;
    public boolean w;
    public final C0PXK x;
    public Float y;
    public KtvOpusMicLabelAnim z;

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
        this.w = false;
    }

    @Override // X.InterfaceC658790Ply
    public final void ZA0() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1fec;
    }

    @Override // X.InterfaceC657900PkX
    public final Widget getWidget() {
        return this;
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
    }

    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final KtvRoomInteractViewModel Jg() {
        KtvRoomInteractViewModel ktvRoomInteractViewModel = this.f;
        if (ktvRoomInteractViewModel != null) {
            return ktvRoomInteractViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vm");
        return null;
    }

    @Override // X.InterfaceC649980PUr
    public final void O10() {
        MvLyricWidget mvLyricWidget;
        KtvOpusOrderSongButton ktvOpusOrderSongButton = this.s;
        if (ktvOpusOrderSongButton != null) {
            ktvOpusOrderSongButton.e.dispose();
        }
        if (KtvSettingHelper.LJIILIIL().booleanValue() && (mvLyricWidget = this.p) != null) {
            mvLyricWidget.LJIIJ();
        }
    }

    @Override // X.InterfaceC658790Ply
    public final void p20() {
        TextureView textureView = this.g;
        if (textureView != null) {
            textureView.setVisibility(0);
        }
        if (KtvSettingHelper.LJIJ()) {
            OpusMvManager opusMvManagerBl1 = Jg().Bl1();
            if (opusMvManagerBl1.LJIIIZ) {
                opusMvManagerBl1.LJ.setVisibility(0);
                C657430Pjm c657430Pjm = opusMvManagerBl1.LJ;
                if ((c657430Pjm instanceof C657430Pjm) && c657430Pjm != null) {
                    c657430Pjm.setBusinessVisible(0);
                }
            }
        }
        Jg().p20();
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() {
        KtvOpusOrderSongButton ktvOpusOrderSongButton;
        KtvOpusOrderSongButton ktvOpusOrderSongButton2 = this.s;
        if (ktvOpusOrderSongButton2 != null) {
            ktvOpusOrderSongButton2.e.dispose();
        }
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        C270280Abn.LIZ().LIZJ = null;
        if (C668970Q5s.LJIILJJIL() && (ktvOpusOrderSongButton = this.s) != null) {
            ktvOpusOrderSongButton.setVisibility(8);
        }
        this.A = false;
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        WidgetManager widgetManager;
        C649480PSt c649480PSt = this.i;
        if (c649480PSt != null) {
            c649480PSt.g.dispose();
            InterfaceC649440PSp interfaceC649440PSp = c649480PSt.d;
            if (interfaceC649440PSp != null) {
                interfaceC649440PSp.onDestroy();
            }
        }
        this.n.dispose();
        this.d.Cl1().getValue().LJI(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("ktv_mv_style_flag", Boolean.FALSE);
        }
        RxBus.LIZJ().LIZ(new C315840CJn(null, "KtvMvStageWidget"));
        this.d.dl1().setValue(null);
        KtvOpusMidiWidget ktvOpusMidiWidget = this.l;
        if (ktvOpusMidiWidget != null && (widgetManager = this.subWidgetManager) != null) {
            widgetManager.unload(ktvOpusMidiWidget);
            this.l = null;
            Jg().K.setValue(Boolean.FALSE);
        }
        this.d.h.LIZJ(this);
        this.d.Il1().setValue(Boolean.FALSE);
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        C270280Abn.LIZ().LIZJ = null;
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        MvLyricWidget mvLyricWidget = this.p;
        if (mvLyricWidget != null) {
            mvLyricWidget.onResume();
        }
        KtvOpusMidiWidget ktvOpusMidiWidget = this.l;
        if (ktvOpusMidiWidget != null) {
            ktvOpusMidiWidget.onResume();
        }
        if (this.f != null) {
            KtvRoomInteractViewModel ktvRoomInteractViewModelJg = Jg();
            ktvRoomInteractViewModelJg.getClass();
            if (KtvSettingHelper.LJIJJLI() && ktvRoomInteractViewModelJg.N != null) {
                OpusMvManager opusMvManagerBl1 = ktvRoomInteractViewModelJg.Bl1();
                if (opusMvManagerBl1.LJIIIZ) {
                    C657430Pjm c657430Pjm = opusMvManagerBl1.LJ;
                    if ((c657430Pjm instanceof C657430Pjm) && c657430Pjm != null && c657430Pjm.a) {
                        if (!((Boolean) KtvSettingHelper.LJLIIL.getValue()).booleanValue() || !c657430Pjm.b) {
                            c657430Pjm.attachFromWindow("widget resume");
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe;
        C650040PUx c650040PUxLIZ;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4ACl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        if (this.widgetCallback != null) {
            enableSubWidgetManager();
        }
        this.w = true;
        KtvOpusOrderSongButton ktvOpusOrderSongButton = this.s;
        if (ktvOpusOrderSongButton != null) {
            ktvOpusOrderSongButton.I1();
        }
        C649480PSt c649480PSt = this.i;
        if (c649480PSt != null) {
            if (C650040PUx.o != null && (c650040PUxLIZ = C269190Aa2.LIZ()) != null && (interfaceC1616790s4ACl1 = c650040PUxLIZ.cl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(c649480PSt, 621), 287))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, c649480PSt.g);
            }
            InterfaceC649440PSp interfaceC649440PSp = c649480PSt.d;
            if (interfaceC649440PSp != null) {
                interfaceC649440PSp.LIZJ(c649480PSt.f, c649480PSt.n, null, new KtvControlArea$onRoomContextInit$2(c649480PSt));
            }
            C0PV5 value = c649480PSt.a.fl1().getValue();
            if ((value == null || !value.isAnchor()) && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe = observableObserveCurrentUserAttr.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(c649480PSt, 622), 287))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, c649480PSt.g);
            }
        }
        WidgetManager widgetManager = this.subWidgetManager;
        if (widgetManager != null) {
            widgetManager.dataCenter = this.e.getDataCenter();
        }
        this.d.jl1().setValue(Integer.valueOf(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3f)));
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
        if (c650040PUxLIZ2 != null && (interfaceC1162204ZtHl1 = c650040PUxLIZ2.hl1()) != null && (observableOnValueChanged = interfaceC1162204ZtHl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 625), 279));
        }
        Long lLIZ = C0C07.LJJJIL.LIZ();
        if (lLIZ == null || lLIZ.longValue() != -1) {
            Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
            C270280Abn.LIZ().LIZJ = new ALambdaS899S0100000_15(this, 623);
        }
        KtvOpusOrderSongButton ktvOpusOrderSongButton2 = this.s;
        if (ktvOpusOrderSongButton2 != null) {
            ktvOpusOrderSongButton2.setVisibility(0);
        }
        this.A = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Function1<? super Float, Unit> aLambdaS899S0100000_15;
        Object parent;
        KeyEvent.Callback callbackInflate;
        InterfaceC281100AtF interfaceC281100AtF;
        KtvOpusOrderSongButton ktvOpusOrderSongButton;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int iLJIIIZ;
        View view;
        ViewStub viewStub;
        View view2;
        KtvOpusOrderSongButton ktvOpusOrderSongButton2;
        IMessageManager iMessageManager;
        C0PXA c0pxa;
        super.onCreate();
        C654710PfO c654710PfO = C654710PfO.LIZ;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0PXC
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
                KtvInteractElementWidget ktvInteractElementWidget = this.a;
                return new KtvRoomInteractViewModel(ktvInteractElementWidget.d, ktvInteractElementWidget.e);
            }
        };
        c654710PfO.getClass();
        KtvRoomInteractViewModel ktvRoomInteractViewModel = (KtvRoomInteractViewModel) C654710PfO.LIZ(this, factory).get(KtvRoomInteractViewModel.class);
        Intrinsics.checkNotNullParameter(ktvRoomInteractViewModel, "<set-?>");
        this.f = ktvRoomInteractViewModel;
        KtvRoomInteractViewModel ktvRoomInteractViewModelJg = Jg();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        View view3 = this.contentView;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup container = (ViewGroup) view3;
        ktvRoomInteractViewModelJg.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        ktvRoomInteractViewModelJg.N = new OpusMvManager(ktvRoomInteractViewModelJg.e, container, context, ktvRoomInteractViewModelJg.d);
        ktvRoomInteractViewModelJg.I = ktvRoomInteractViewModelJg.Bl1().LJIIJ;
        C0PXH c0pxh = new C0PXH();
        c0pxh.LIZ = Long.valueOf(ktvRoomInteractViewModelJg.e.getRoomEntity().getRoomId());
        ktvRoomInteractViewModelJg.f6756J = c0pxh.LIZ(context);
        DataCenter dataCenter = ktvRoomInteractViewModelJg.e.getDataCenter();
        DragLinearLayout dragLinearLayout = null;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null && (c0pxa = ktvRoomInteractViewModelJg.f6756J) != null) {
            c0pxa.LIZIZ(iMessageManager, false);
        }
        this.g = Jg().Bl1().LIZLLL;
        Jg().Bl1();
        Jg().kl1(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.l1w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DragLinearLayout dragLinearLayout2 = (DragLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = dragLinearLayout2;
        if (dragLinearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactElementContainer");
            dragLinearLayout2 = null;
        }
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            final WeakReference weakReference = new WeakReference(this);
            aLambdaS899S0100000_15 = new Function1<Float, Unit>(weakReference) { // from class: X.0PXG
                public final WeakReference<KtvInteractElementWidget> a;

                {
                    Intrinsics.checkNotNullParameter(weakReference, "widgetRef");
                    this.a = weakReference;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Float f) {
                    float fFloatValue = f.floatValue();
                    KtvInteractElementWidget ktvInteractElementWidget = this.a.get();
                    if (ktvInteractElementWidget != null) {
                        ktvInteractElementWidget.th(fFloatValue);
                    }
                    return Unit.INSTANCE;
                }
            };
        } else {
            aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 624);
        }
        dragLinearLayout2.setRegionConfirmListener(aLambdaS899S0100000_15);
        DragLinearLayout dragLinearLayout3 = this.h;
        if (dragLinearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactElementContainer");
            dragLinearLayout3 = null;
        }
        dragLinearLayout3.setDraggable(this.d.Fl1());
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0sd_res_0x7f0aae5c);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.n1b);
        KtvOpusMicLabelAnim ktvOpusMicLabelAnim = (KtvOpusMicLabelAnim) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.n01);
        this.z = ktvOpusMicLabelAnim;
        if (ktvOpusMicLabelAnim != null) {
            ktvOpusMicLabelAnim.LIZIZ();
        }
        C307640Bux.LIZ(Jg().C, this, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget$initView$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0PX9) obj).LIZJ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C0PX9) obj).LIZJ = (IImageModel) obj2;
            }
        }, new AObjectS153S0100000_15(this, 193));
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 != null) {
            parent = viewGroup4.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null && (ktvOpusOrderSongButton2 = (KtvOpusOrderSongButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sp_)) != null) {
            ktvOpusOrderSongButton2.H1(this.d, Jg());
            this.s = ktvOpusOrderSongButton2;
        }
        View view4 = this.contentView;
        if (view4 != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.n3l)) != null) {
            callbackInflate = viewStub.inflate();
        } else {
            callbackInflate = null;
        }
        if (callbackInflate instanceof InterfaceC281100AtF) {
            interfaceC281100AtF = (InterfaceC281100AtF) callbackInflate;
        } else {
            interfaceC281100AtF = null;
        }
        if (interfaceC281100AtF != null) {
            interfaceC281100AtF.setKtvRoomViewModel(Jg());
            if ((interfaceC281100AtF instanceof View) && (view = (View) interfaceC281100AtF) != null) {
                view.setVisibility(8);
            }
        } else {
            interfaceC281100AtF = null;
        }
        this.f6764t = interfaceC281100AtF;
        RxUtilKt.LIZIZ(this.d.Jl1(new AConsumerS102S0100000_15(this, 289)), this.n);
        C307640Bux.LIZ(Jg().C, this, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget$initSongEndFeedBack$3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0PX9) obj).LJ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C0PX9) obj).LJ = (Boolean) obj2;
            }
        }, new AObjectS153S0100000_15(this, 189));
        Jg().l.observe(this, new AObjectS153S0100000_15(this, 191));
        this.d.Cl1().getValue().LIZJ(this, 5.0f);
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        KtvContext ktvContext = this.d;
        KtvRoomInteractViewModel ktvRoomInteractViewModelJg2 = Jg();
        Context context3 = this.context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        C649480PSt c649480PSt = new C649480PSt(context2, ktvContext, ktvRoomInteractViewModelJg2, this, new KtvRoomChallengeViewWrapper(context3, Jg()));
        viewGroup3.addView(c649480PSt, 0);
        this.i = c649480PSt;
        if (this.j == null) {
            this.j = new FrameLayout(this.context);
            if (KtvSettingHelper.LJIJJLI()) {
                iLJIIIZ = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070c2f);
            } else {
                iLJIIIZ = -2;
            }
            DragLinearLayout dragLinearLayout4 = this.h;
            if (dragLinearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactElementContainer");
                dragLinearLayout4 = null;
            }
            dragLinearLayout4.addView(this.j, new ViewGroup.LayoutParams(-1, iLJIIIZ));
        }
        DragLinearLayout dragLinearLayout5 = this.h;
        if (dragLinearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactElementContainer");
            dragLinearLayout5 = null;
        }
        if ((dragLinearLayout5 instanceof ViewGroup) && dragLinearLayout5 != null) {
            if (KtvSettingHelper.LJIILIIL().booleanValue()) {
                MvLyricWidget mvLyricWidget = this.p;
                if (mvLyricWidget != null && (viewGroup2 = mvLyricWidget.e) != null) {
                    DragLinearLayout dragLinearLayout6 = this.h;
                    if (dragLinearLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactElementContainer");
                        dragLinearLayout6 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(dragLinearLayout6, viewGroup2);
                }
                MvLyricWidget mvLyricWidget2 = this.p;
                if (mvLyricWidget2 != null) {
                    mvLyricWidget2.LJIIJ();
                }
                this.p = null;
            }
            DragLinearLayout dragLinearLayout7 = this.h;
            if (dragLinearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactElementContainer");
            } else {
                dragLinearLayout = dragLinearLayout7;
            }
            MvLyricWidget mvLyricWidget3 = new MvLyricWidget(this, dragLinearLayout, new C0PYP() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget$initLyricWidget$1$2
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
                    return this.LIZ.d;
                }

                @Override // X.C0PYP
                public final List<SongUniqueInfo> LIZIZ() {
                    return this.LIZ.e.getMusicEntity().LIZIZ();
                }

                @Override // X.C0PYP
                public final MusicPanel LJ() {
                    return this.LIZ.e.getMusicEntity().LIZ();
                }

                @Override // X.C0PYP
                public final boolean currentUserIsSinger() {
                    return this.LIZ.d.Fl1();
                }

                @Override // X.C0PYP
                public final void LJIIIZ(int i) {
                    InterfaceC649820PUb value = this.LIZ.d.vl1().getValue();
                    if (value != null) {
                        value.B60(i);
                    }
                }

                @Override // X.C0PYP
                public final void LJI(C0PX7 receiver) {
                    Intrinsics.checkNotNullParameter(receiver, "receiver");
                    AObjectS153S0100000_15 aObjectS153S0100000_15 = new AObjectS153S0100000_15(receiver, 166);
                    KtvInteractElementWidget ktvInteractElementWidget = this.LIZ;
                    BaseCoreViewModel baseCoreViewModel = ktvInteractElementWidget.o;
                    if (baseCoreViewModel != null) {
                        baseCoreViewModel.Yg0(ktvInteractElementWidget, aObjectS153S0100000_15, false);
                    }
                    receiver.mT0(new ALambdaS540S0200000_15(this.LIZ, (KtvInteractElementWidget) aObjectS153S0100000_15, (Observer<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>>) 56));
                    KtvRoomInteractViewModel ktvRoomInteractViewModelJg3 = this.LIZ.Jg();
                    if (ktvRoomInteractViewModelJg3 != null) {
                        ktvRoomInteractViewModelJg3.u = receiver;
                    }
                    this.LIZ.f6763m = receiver;
                }
            }, Jg());
            this.p = mvLyricWidget3;
            mvLyricWidget3.x = this.w;
            mvLyricWidget3.LJI(new ViewGroup.MarginLayoutParams(-1, C1621630sBy.LIZJ(65.0f)));
            MvLyricWidget mvLyricWidget4 = this.p;
            if (mvLyricWidget4 != null && (viewGroup = mvLyricWidget4.e) != null) {
                viewGroup.setPadding(C1621630sBy.LIZJ(10.0f), 0, C1621630sBy.LIZJ(10.0f), 0);
            }
        }
        this.d.Kl1(this, false, new AConsumerS102S0100000_15(this, 291));
        Jg().K.observeForever(new AObjectS153S0100000_15(this, 194));
        Jg().k.observe(this, new AObjectS153S0100000_15(this, 195));
        Jg().g.observe(this, new AObjectS153S0100000_15(this, 196));
        if (C668970Q5s.LJIILJJIL() && !(this.d.h.a instanceof C0PV1) && (ktvOpusOrderSongButton = this.s) != null) {
            ktvOpusOrderSongButton.setVisibility(8);
        }
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return true;
    }

    public final void th(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fl：");
        sb.append(f);
        sb.append("---");
        ALogger.i("updateSeiInteractRegion", StringBuilderCache.release(sb));
        this.d.v1 = f;
    }

    public final void Kg(String source) {
        boolean zAreEqual;
        boolean z;
        String midiLocalPath;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        MusicPanel musicPanelLIZIZ;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ2;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(source, "source");
        KtvContext ktvContext = this.d;
        boolean z2 = false;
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
        KtvRoomInteractViewModel ktvRoomInteractViewModelJg = Jg();
        KtvMusic music = null;
        if (ktvRoomInteractViewModelJg != null && (curState = ktvRoomInteractViewModelJg.getCurState()) != null && (musicPanelLIZIZ2 = curState.LIZIZ()) != null) {
            midiLocalPath = musicPanelLIZIZ2.getMidiLocalPath();
        } else {
            midiLocalPath = null;
        }
        boolean z3 = !TextUtils.isEmpty(midiLocalPath);
        C0PV9 c0pv9 = C0PV9.LIZ;
        C0PVZ curState2 = Jg().getCurState();
        if (curState2 != null && (musicPanelLIZIZ = curState2.LIZIZ()) != null) {
            music = musicPanelLIZIZ.getMusic();
        }
        c0pv9.getClass();
        boolean zLIZLLL = C0PV9.LIZLLL(music);
        if (z3 && !z) {
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if ((c650040PUxLIZ != null && (interfaceC1162204ZtHl1 = c650040PUxLIZ.hl1()) != null && interfaceC1162204ZtHl1.getValue().booleanValue()) || C0C07.LJJJJI.LIZ().booleanValue()) {
                z2 = true;
            }
        }
        Lg(this, z2, Boolean.valueOf(zLIZLLL), 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0193, code lost:
    
        if (r1.longValue() == r5) goto L92;
     */
    @Override // X.C0PXP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ad(X.C650240PVr r9) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget.ad(X.0PVr):void");
    }

    @Override // X.InterfaceC658790Ply
    public final void s91(int i, int i2) {
        TextureView textureView = this.g;
        if (textureView != null) {
            textureView.setVisibility(8);
        }
        if (KtvSettingHelper.LJIJ()) {
            OpusMvManager opusMvManagerBl1 = Jg().Bl1();
            if (opusMvManagerBl1.LJIIIZ) {
                opusMvManagerBl1.LJ.setVisibility(8);
                C657430Pjm c657430Pjm = opusMvManagerBl1.LJ;
                if ((c657430Pjm instanceof C657430Pjm) && c657430Pjm != null) {
                    c657430Pjm.setBusinessVisible(8);
                }
            }
        }
        if (this.f != null) {
            Jg().s91(i, i2);
        }
    }

    public KtvInteractElementWidget(KtvContext ktvContext, C0PV5 dataEntity) {
        BaseCoreViewModel baseCoreViewModel;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        this.d = ktvContext;
        this.e = dataEntity;
        this.k = C1621630sBy.LIZJ(5.0f);
        this.n = new CompositeDisposable();
        InterfaceC649360PSh value = ktvContext.ol1().getValue();
        if (value instanceof BaseCoreViewModel) {
            baseCoreViewModel = (BaseCoreViewModel) value;
        } else {
            baseCoreViewModel = null;
        }
        this.o = baseCoreViewModel;
        this.u = ktvContext.h;
        this.x = new C0PXK();
        C1621630sBy.LJ(R.color.__res_0x7f06203d);
        ktvContext.h.LIZ(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
    
        if (r10.booleanValue() != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002b, code lost:
    
        if (r8.l != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002f, code lost:
    
        if (r8.j == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0031, code lost:
    
        r6 = r8.d;
        r4 = r8.Jg();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
        r1 = r8.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        if ((r1 instanceof X.C0PXM) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        r3 = new com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvOpusMidiWidget(r6, r4, r1, r8.v);
        r3.k = true;
        r1 = r8.subWidgetManager;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (r1 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        r1.load(r8.j, r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
    
        r1 = X.C0PSP.e;
        r0 = r8.e.getRoomEntity().getAnchorAbMap();
        r1.getClass();
        X.C0PSQ.LIZLLL(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        if (X.C668970Q5s.LIZ() == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        r3.l = new kotlin.jvm.internal.ALambdaS846S0100000_15(r8, 480);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        r8.l = r3;
        r3.n = r8.w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        r0 = r8.Jg().K.getValue();
        r1 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r1) != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
    
        r8.Jg().K.setValue(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0099, code lost:
    
        if (X.C668970Q5s.LIZ() == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009b, code lost:
    
        r0 = r8.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
    
        if (r0 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("interactElementContainer");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a4, code lost:
    
        r2.LIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a8, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b3, code lost:
    
        if (X.C0PV9.LIZ() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Lg(com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget r8, boolean r9, java.lang.Boolean r10, int r11) {
        /*
            r0 = r11 & 2
            r7 = 1
            if (r0 == 0) goto Ld8
            r5 = 1
        L6:
            r0 = r11 & 4
            r2 = 0
            if (r0 == 0) goto Lc
            r10 = r2
        Lc:
            X.0PSt r1 = r8.i
            if (r1 == 0) goto L18
            if (r9 == 0) goto Ld0
            r0 = 2131255958(0x7f086296, float:1.812869E38)
            r1.setBackgroundResource(r0)
        L18:
            com.bytedance.ies.sdk.widgets.Widget$WidgetCallback r0 = r8.widgetCallback
            if (r0 == 0) goto La7
            r8.enableSubWidgetManager()
            if (r9 == 0) goto Lb7
            if (r10 == 0) goto Laa
            boolean r0 = r10.booleanValue()
            if (r0 == 0) goto Lb7
        L29:
            com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvOpusMidiWidget r0 = r8.l
            if (r0 != 0) goto L7a
            android.widget.FrameLayout r0 = r8.j
            if (r0 == 0) goto L7a
            com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvOpusMidiWidget r3 = new com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvOpusMidiWidget
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r6 = r8.d
            com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel r4 = r8.Jg()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            com.bytedance.android.livesdk.ktvimpl.base.lyrics.widget.MvLyricWidget r1 = r8.p
            boolean r0 = r1 instanceof X.C0PXM
            if (r0 != 0) goto L43
            r1 = r2
        L43:
            android.view.View r0 = r8.v
            r3.<init>(r6, r4, r1, r0)
            r3.k = r7
            com.bytedance.ies.sdk.widgets.WidgetManager r1 = r8.subWidgetManager
            if (r1 == 0) goto L53
            android.widget.FrameLayout r0 = r8.j
            r1.load(r0, r3, r5)
        L53:
            X.0PSQ r1 = X.C0PSP.e
            X.0PV5 r0 = r8.e
            X.0PUu r0 = r0.getRoomEntity()
            java.util.Map r0 = r0.getAnchorAbMap()
            r1.getClass()
            X.C0PSQ.LIZLLL(r0)
            boolean r0 = X.C668970Q5s.LIZ()
            if (r0 == 0) goto L74
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 480(0x1e0, float:6.73E-43)
            r1.<init>(r8, r0)
            r3.l = r1
        L74:
            r8.l = r3
            boolean r0 = r8.w
            r3.n = r0
        L7a:
            com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel r0 = r8.Jg()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.K
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto La7
            com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel r0 = r8.Jg()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.K
            r0.setValue(r1)
            boolean r0 = X.C668970Q5s.LIZ()
            if (r0 == 0) goto La7
            com.bytedance.android.livesdk.ktvimpl.ktvroom.view.DragLinearLayout r0 = r8.h
            if (r0 != 0) goto La8
            java.lang.String r0 = "interactElementContainer"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        La4:
            r2.LIZ()
        La7:
            return
        La8:
            r2 = r0
            goto La4
        Laa:
            X.0PV9 r0 = X.C0PV9.LIZ
            r0.getClass()
            boolean r0 = X.C0PV9.LIZ()
            if (r0 != 0) goto Lb7
            goto L29
        Lb7:
            com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvOpusMidiWidget r1 = r8.l
            if (r1 == 0) goto La7
            com.bytedance.ies.sdk.widgets.WidgetManager r0 = r8.subWidgetManager
            if (r0 == 0) goto La7
            r0.unload(r1)
            r8.l = r2
            com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel r0 = r8.Jg()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.K
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            return
        Ld0:
            r0 = 2131255959(0x7f086297, float:1.8128692E38)
            r1.setBackgroundResource(r0)
            goto L18
        Ld8:
            r5 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget.Lg(com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget, boolean, java.lang.Boolean, int):void");
    }
}
