package com.bytedance.android.live.profit.livepet.container;

import O.O;
import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1641050shI;
import X.C17MI;
import X.C21060317Mw;
import X.C21061217Nf;
import X.C21064617On;
import X.C21065017Or;
import X.C21065417Ov;
import X.C21075617St;
import X.C21075717Su;
import X.C21223317um;
import X.C21234017wV;
import X.InterfaceC15980067j;
import X.InterfaceC1605870rmY;
import X.InterfaceC1936107bQ;
import X.InterfaceC20867216eR;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.livepet.LivePetService;
import com.bytedance.android.live.profit.livepet.container.LivePetContainerScope;
import com.bytedance.android.live.profit.livepet.instance.LivePetInstance;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiPredicate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.ALambdaS119S0400000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public final class LivePetContainerWidget extends MiddlewareRoomWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public ViewGroup b;
    public LivePetContainerScope c;
    public LivePetInstance d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f1f;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Kg() {
        C21223317um.LIZLLL("LivePet/ContainerWidget", "unloading pet instance");
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        LivePetInstance livePetInstance = this.d;
        if (livePetInstance == null) {
            return;
        }
        if (!livePetInstance.LIZLLL) {
            livePetInstance.LIZLLL = true;
            C21223317um.LIZ("LivePet/Instance", "instance destroy");
            C17MI c17mi = livePetInstance.LJ;
            if (c17mi != null) {
                c17mi.dispose();
            }
            livePetInstance.LJ = null;
            livePetInstance.LJFF.onSuccess(new C21065017Or());
        }
        this.d = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Kg();
        try {
            LivePetContainerScope livePetContainerScope = this.c;
            if (livePetContainerScope != null && C21234017wV.LIZIZ(livePetContainerScope)) {
                C21234017wV.LIZJ(livePetContainerScope);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.livepet.con.LivePetContainerWidget", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZIZ("LivePet/ContainerWidget", O.C("onDestroy: ", th.getMessage()), th);
        }
        this.c = null;
        this.a.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1605870rmY interfaceC1605870rmY;
        super.onCreate();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
        if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
            ((LivePetService) C1486800ogV.LIZIZ(interfaceC1605870rmY, LivePetService.class)).d = this;
            LivePetContainerScope.__ScopeImpl __scopeimpl = new LivePetContainerScope.__ScopeImpl(interfaceC1605870rmY.getScope());
            __scopeimpl.setDataCenter(this.dataCenter);
            __scopeimpl.setWidget(this);
            __scopeimpl.__buildScope();
            this.c = __scopeimpl;
            C21234017wV.LIZ(__scopeimpl);
            ViewGroup petContainer = (ViewGroup) findViewById(R.id.s_w_res_0x7f0a7ef1);
            this.b = petContainer;
            LivePetContainerScope livePetContainerScope = this.c;
            ScopeManager scopeManager = ScopeManager.LIZ;
            if (livePetContainerScope != null) {
                scopeManager.getClass();
                Object objLJFF = ScopeManager.LJFF(livePetContainerScope, C21061217Nf.class);
                if (objLJFF != null) {
                    C21061217Nf c21061217Nf = (C21061217Nf) ((C07VH) objLJFF);
                    Intrinsics.checkNotNull(petContainer);
                    Intrinsics.checkNotNullParameter(petContainer, "petContainer");
                    if (c21061217Nf.c == null) {
                        c21061217Nf.c = petContainer;
                        RxUtilKt.LIZIZ(RxUtilKt.getOnGlobalLayoutObservable(petContainer, true).map(new AFunctionS475S0100000_43((Function1) new ALambdaS885S0100000_1(petContainer, 11), 24)).distinctUntilChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(c21061217Nf, 154), 118)), c21061217Nf.b);
                        c21061217Nf.e.LIZJ = C1641050shI.LIZIZ(128);
                        C21060317Mw c21060317Mw = c21061217Nf.e;
                        c21060317Mw.LIZIZ = 0;
                        c21060317Mw.LIZLLL = 0;
                        Observable observableAsObservable = RxUtilKt.asObservable(c21061217Nf.a, "cmd_data_interact_public_screen_height_change", true);
                        final AFLambdaS443S0000000_30 aFLambdaS443S0000000_30 = AFLambdaS443S0000000_30.get$arr$(18);
                        Observable map = observableAsObservable.distinctUntilChanged(new BiPredicate(aFLambdaS443S0000000_30) { // from class: X.17Oq
                            public final /* synthetic */ Function2 LIZ;

                            {
                                Intrinsics.checkNotNullParameter(aFLambdaS443S0000000_30, "function");
                                this.LIZ = aFLambdaS443S0000000_30;
                            }

                            @Override // io.reactivex.functions.BiPredicate
                            public final /* synthetic */ boolean test(Object obj, Object obj2) {
                                return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
                            }
                        }).map(new AFunctionS475S0100000_43((Function1) AFLambdaS388S0000000_30.get$arr$(244), 24));
                        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                        RxUtilKt.LIZIZ(map.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(c21061217Nf, 155), 118)), c21061217Nf.b);
                        C21064617On.LIZ.LIZ().getClass();
                        return;
                    }
                    "petContainer is already set".toString();
                    throw new IllegalArgumentException("petContainer is already set");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Service ");
                sb.append(Reflection.getOrCreateKotlinClass(C21061217Nf.class));
                sb.append(" does not exist");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            "Scope is null".toString();
            throw new IllegalArgumentException("Scope is null");
        }
        C21223317um.LIZJ(4, "LivePet/ContainerWidget", "onCreate: revenueInstance cast failed", null);
    }

    public final <T> T Ig(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        LivePetContainerScope livePetContainerScope = this.c;
        if (livePetContainerScope == null) {
            return null;
        }
        ScopeManager.LIZ.getClass();
        return (T) ScopeManager.LJFF(livePetContainerScope, serviceCls);
    }

    public final void Jg(C21065417Ov loadParams) {
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        C21075617St c21075617StLIZIZ = C21075717Su.LIZIZ();
        ALambdaS568S0200000_43 aLambdaS568S0200000_43 = new ALambdaS568S0200000_43(c21075617StLIZIZ, loadParams, 12);
        ALambdaS516S0200000_43 aLambdaS516S0200000_43 = new ALambdaS516S0200000_43(c21075617StLIZIZ, loadParams, 23);
        long j = loadParams.LIZ;
        String str = loadParams.LIZIZ;
        if (str == null) {
            str = "";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("pet_type", String.valueOf(j));
        c1148680ft9.LIZ("scheme", str);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pet_open_container_tech", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            if (this.d != null) {
                aLambdaS516S0200000_43.invoke("petInstance already exists");
                return;
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup == null) {
                aLambdaS516S0200000_43.invoke("pet container does not exist");
                return;
            }
            Context context = this.context;
            if (context == null) {
                aLambdaS516S0200000_43.invoke("context is null");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loading pet instance, scheme = ");
            sb.append(loadParams.LIZIZ);
            C21223317um.LIZLLL("LivePet/ContainerWidget", StringBuilderCache.release(sb));
            LivePetInstance livePetInstance = new LivePetInstance(context, loadParams);
            livePetInstance.LIZ();
            this.d = livePetInstance;
            C17MI c17mi = livePetInstance.LJ;
            if (c17mi != null) {
                viewGroup.addView(c17mi.Md());
                RxUtilKt.LIZIZ(livePetInstance.LJI.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS119S0400000_43((Function1) aLambdaS516S0200000_43, (Function1<? super String, Unit>) this, (LivePetContainerWidget) livePetInstance, (LivePetInstance) aLambdaS568S0200000_43, (Function0<Unit>) 3), 115)), this.a);
                return;
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
