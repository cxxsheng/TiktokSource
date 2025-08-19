package X;

import android.app.Activity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeOptExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdDowngradeController;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.18Uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21335818Uv extends AbsSplashState<C18UE> implements InterfaceC21336618Vd {
    public boolean LJIIIZ;
    public final SplashStateMachine.SplashState LJIIJ;
    public final String LJIIJJI;
    public final C18UE LJIIL;

    @Override // X.C18VP
    public final SplashStateMachine.SplashState LJII() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final C18UI LJIIL() {
        return this.LJIIL;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final String LJIILIIL() {
        return this.LJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21335818Uv(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIJ = SplashStateMachine.SplashState.PREPARE;
        this.LJIIJJI = "PrepareState";
        this.LJIIL = new C18UE(null, "", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v94, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILL(C18UI c18ui) {
        boolean z;
        Activity activity;
        C18UE bundle = (C18UE) c18ui;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z2 = this.LIZJ.LIZIZ.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(this.LIZLLL.LJIIJJI.LIZ.toString(), "toString(...)");
        this.LIZLLL.LJIIJJI.getClass();
        C1256580ihB c1256580ihB = this.LIZLLL.LJIIJJI;
        c1256580ihB.getClass();
        c1256580ihB.LIZ = new StringBuilder();
        if (z2 && (activity = bundle.LIZIZ) != null) {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C18NE.LIZ(new C21288218Cn("start_activity", simpleName));
        }
        C18NE.LIZ(new C21288218Cn("prepare_from", bundle.LIZJ));
        boolean z3 = !z2;
        this.LIZJ.LIZIZ.LJIIJ = SplashAdRealtimeHelper.LIZIZ(z3);
        if (!this.LIZJ.LIZIZ.LJIIJ) {
            if (SplashAdInterceptorManager.LJIIIZ(z3)) {
                if (!((Boolean) SplashAdDowngradeOptExperiment.LIZ.getValue()).booleanValue()) {
                    Lazy lazy = SplashAdDowngradeController.LIZ;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.FALSE;
                    }
                    if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                        C18TJ.LIZLLL("downgrade", null);
                    }
                }
                z = false;
            }
            z = true;
        } else {
            z = false;
        }
        if (z) {
            SplashAdServices.getSplashAdService().LJJIJ().onNext(TopViewSlideType.NO_RESULT);
            Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LJ.setValue(new C1270060j2v(false));
            SplashAdLogger.IDLE.i("PrepareState", "isEntryEnable false");
            this.LJIIIZ = true;
            C21336118Uy c21336118Uy = this.LJ;
            C18V1 c18v1 = new C18V1("prepareInterrupt", (Integer) null, 6);
            c21336118Uy.getClass();
            SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareToEnd: endBundle=");
            sb.append(c18v1);
            splashAdLogger.i("SSM:StateController", StringBuilderCache.release(sb));
            if (c21336118Uy.LIZJ() instanceof InterfaceC21336618Vd) {
                if (c21336118Uy.LIZJ() != null) {
                    c21336118Uy.LIZJ().LJIILJJIL(C18V3.LIZ(C18VO.class));
                    AbsSplashState<? extends C18UI> absSplashStateLIZ = c21336118Uy.LIZLLL().LIZ(C18VO.class);
                    splashAdLogger.i("SSM:StateController", "changeState: from " + c21336118Uy.LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                    c21336118Uy.LIZIZ = absSplashStateLIZ;
                    if (c21336118Uy.LIZJ() instanceof C18VO) {
                        if (c21336118Uy.LIZJ() != null) {
                            absSplashStateLIZ.LJIIJ(c18v1);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IEndState");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkCurrentState: current: ");
                    sb2.append(c21336118Uy.LIZJ().LJII());
                    sb2.append(" not: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(C18VO.class).getSimpleName());
                    splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
                    c21336118Uy.LIZIZ();
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPrepareState");
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkCurrentState: current: ");
            sb3.append(c21336118Uy.LIZJ().LJII());
            sb3.append(" not: ");
            sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC21336618Vd.class).getSimpleName());
            splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb3));
            c21336118Uy.LIZIZ();
            return;
        }
        this.LJIIIZ = false;
        C21336118Uy c21336118Uy2 = this.LJ;
        c21336118Uy2.getClass();
        SplashAdLogger splashAdLogger2 = SplashAdLogger.STATE;
        splashAdLogger2.i("SSM:StateController", "prepareToPick");
        if (c21336118Uy2.LIZJ() instanceof InterfaceC21336618Vd) {
            if (c21336118Uy2.LIZJ() != null) {
                c21336118Uy2.LIZJ().LJIILJJIL(C18V3.LIZ(C18VH.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ2 = c21336118Uy2.LIZLLL().LIZ(C18VH.class);
                splashAdLogger2.i("SSM:StateController", "changeState: from " + c21336118Uy2.LIZJ().LJII() + " to " + absSplashStateLIZ2.LJII());
                c21336118Uy2.LIZIZ = absSplashStateLIZ2;
                if (c21336118Uy2.LIZJ() instanceof C18VH) {
                    if (c21336118Uy2.LIZJ() != null) {
                        absSplashStateLIZ2.LJIIJ(bundle);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPickState");
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("checkCurrentState: current: ");
                sb4.append(c21336118Uy2.LIZJ().LJII());
                sb4.append(" not: ");
                sb4.append(Reflection.getOrCreateKotlinClass(C18VH.class).getSimpleName());
                splashAdLogger2.d("SSM:StateController", StringBuilderCache.release(sb4));
                c21336118Uy2.LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPrepareState");
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("checkCurrentState: current: ");
        sb5.append(c21336118Uy2.LIZJ().LJII());
        sb5.append(" not: ");
        sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC21336618Vd.class).getSimpleName());
        splashAdLogger2.d("SSM:StateController", StringBuilderCache.release(sb5));
        c21336118Uy2.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
        if (this.LJIIIZ) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ((ArrayList) C934830aKE.LIZ).clear();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ThreadUtils.LIZ(C411570FyC.LJFF);
        C411570FyC.LIZJ = true;
        C411570FyC.LIZLLL = true;
        C411570FyC.LJ = "";
    }
}
