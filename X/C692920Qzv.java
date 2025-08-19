package X;

import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.widget.TouchSensitiveRelativeLayout;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEListener;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* renamed from: X.0Qzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692920Qzv extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ {

    /* renamed from: t, reason: collision with root package name */
    public static final C682930Qjo f2053t;
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final C689040Qtf<Integer> b;
    public final C705340Rer<Unit> c;
    public final C689040Qtf<Pair<Boolean, Boolean>> d;
    public final C694510R5y<Unit> e;
    public final C694510R5y f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public TouchSensitiveRelativeLayout j;
    public boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public UploadButton f2054m;
    public FrameLayout n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final C682090QiS s;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final InterfaceC687550QrG LLJJIJIIJIL() {
        return (InterfaceC687550QrG) this.h.getValue(this, u[1]);
    }

    public final UploadButton LLJJIJIL() {
        UploadButton uploadButton = this.f2054m;
        if (uploadButton != null) {
            return uploadButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
        return null;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final void LLJJJ() {
        if (this.k) {
            return;
        }
        this.k = true;
        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0QiT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLJJIJIL().LIZ(false);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJJIJIL(), new AbstractViewOnClickListenerC693200R0x() { // from class: X.0R0B
            {
                super(800L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                this.d.LLJJJIL();
            }
        });
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        MutableLiveData mutableLiveDataBV;
        super.onDestroyView();
        InterfaceC685160QnP interfaceC685160QnP = (InterfaceC685160QnP) this.i.getValue(this, u[2]);
        if (interfaceC685160QnP != null && (mutableLiveDataBV = interfaceC685160QnP.BV()) != null) {
            mutableLiveDataBV.removeObserver(this.s.LIZLLL);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Qjo] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C692920Qzv.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C692920Qzv.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C692920Qzv.class, "aspectRatioAPiComponent", "getAspectRatioAPiComponent()Lcom/ss/android/ugc/gamora/recorder/aspectratio/AspectRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C692920Qzv.class, "intent", "getIntent()Landroid/content/Intent;", 0);
        Reflection.property1(propertyReference1Impl4);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f2053t = new Object() { // from class: X.0Qjo
        };
    }

    public final void LLJJJIL() {
        InterfaceC686860Qq9 interfaceC686860Qq9 = (InterfaceC686860Qq9) this.a.LJIILIIL(null, InterfaceC686860Qq9.class);
        if (interfaceC686860Qq9 != null) {
            interfaceC686860Qq9.o9();
        }
        LLJJIJIIJIL().l0().getEffectController().pauseEffectAudio(true);
        IMediaController.DefaultImpls.stopPrePlay$default(LLJJIJIIJIL().l0().getMediaController(), null, 1, null);
        LLJJIJIIJIL().Kf1(C1496380ovx.LIZ("bpea-camera_tools_commerce_record_upload_release"), true, false);
        LLJJIJIIJIL().DM0(new VEListener.VECallListener() { // from class: X.0Qjs
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                C692920Qzv c692920Qzv = this.LIZ;
                c692920Qzv.LLJJIJIIJIL().l0().getEffectController().pauseEffectAudio(true);
                C0RK2 c0rk2 = C0RK2.LIZ;
                AbstractC422060Ga1 abstractC422060Ga1 = new AbstractC422060Ga1((InterfaceC682950Qjq) c692920Qzv.a.LJII(null, InterfaceC682950Qjq.class)) { // from class: X.0Qjr
                    public final InterfaceC682950Qjq LIZ;

                    @Override // X.AbstractC422060Ga1
                    public final void LIZ() {
                        this.LIZ.K61(true);
                    }

                    {
                        Intrinsics.checkNotNullParameter(apiComponent, "apiComponent");
                        this.LIZ = apiComponent;
                    }
                };
                c0rk2.getClass();
                abstractC422060Ga1.LIZ();
            }
        });
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C694510R5y c694510R5yR0;
        C694510R5y c694510R5yLU;
        Activity activity;
        Intent intent;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.wc_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.j = (TouchSensitiveRelativeLayout) viewRequireViewById;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.p9r), "requireViewById(...)");
        View viewRequireViewById2 = requireViewById(R.id.coy);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        UploadButton uploadButton = (UploadButton) viewRequireViewById2;
        Intrinsics.checkNotNullParameter(uploadButton, "<set-?>");
        this.f2054m = uploadButton;
        View viewRequireViewById3 = requireViewById(R.id.rc7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewRequireViewById3;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.n = frameLayout;
        LLJJIJIL().setText(R.string.__res_0x7f11b54f);
        LLJJJ();
        this.d.observe(this, new AObjectS286S0100000_16(this, 880));
        if (TextUtils.equals(((ShortVideoContext) this.g.getValue(this, u[0])).getEditReportModel().getShootWay(), "upload_anchor") || ((activity = getActivity()) != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("auto_open_upload_page", false))) {
            LLJJJIL();
        }
        if (this.l) {
            LLJJIJIL().setVisibility(8);
        } else {
            this.b.observe(this, new AObjectS286S0100000_16(this, 881));
        }
        this.c.observe(this, new AObjectS286S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) this.a.LJIILIIL(null, InterfaceC684500QmL.class);
        if (interfaceC684500QmL != null && (c694510R5yLU = interfaceC684500QmL.LU()) != null) {
            c694510R5yLU.observe(this, new AObjectS286S0100000_16(this, 883));
        }
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.a.LJIILIIL(null, InterfaceC689590QuY.class);
        if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 884));
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d445b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0QiS] */
    public C692920Qzv(ObjectContainer diContainer, C692300Qyv uploadVisibility, C694510R5y needNoTouchListener, C689040Qtf relayoutEvent) {
        boolean booleanExtra;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(uploadVisibility, "uploadVisibility");
        Intrinsics.checkNotNullParameter(needNoTouchListener, "needNoTouchListener");
        Intrinsics.checkNotNullParameter(relayoutEvent, "relayoutEvent");
        this.a = diContainer;
        this.b = uploadVisibility;
        this.c = needNoTouchListener;
        this.d = relayoutEvent;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.e = c694510R5y;
        this.f = c694510R5y;
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC685160QnP.class);
        Intent intent = (Intent) C680170QfM.LIZ(diContainer, Intent.class).getValue(this, u[3]);
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("block_album", false);
        } else {
            booleanExtra = false;
        }
        this.l = booleanExtra;
        this.o = C2276541Dwv.LIZIZ();
        this.p = C2276541Dwv.LIZJ();
        this.q = C2276541Dwv.LIZ();
        this.r = StudioCreateCameraSpecificationsRecord.LIZ() ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : 0;
        this.s = new C0RDK() { // from class: X.0QiS
            @Override // X.C0RDH
            public final List<C0RDL> LJI() {
                ArrayList arrayList = new ArrayList();
                TextView tvUpload = this.LJ.LLJJIJIL().getTvUpload();
                Intrinsics.checkNotNullExpressionValue(tvUpload, "getTvUpload(...)");
                FrameLayout frameLayout = this.LJ.n;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uploadButtonContainer");
                    frameLayout = null;
                }
                arrayList.add(new C682120QiV(frameLayout, tvUpload));
                return arrayList;
            }
        };
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
