package X;

import android.app.Activity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.18Uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21335918Uw extends AbsSplashState<C18VF> implements C18VL {
    public boolean LJIIIZ;
    public final SplashStateMachine.SplashState LJIIJ;
    public final String LJIIJJI;
    public final C18VF LJIIL;

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final boolean LJIIIZ() {
        return false;
    }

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
    public C21335918Uw(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIJ = SplashStateMachine.SplashState.IDLE;
        this.LJIIJJI = "IdleState";
        this.LJIIL = new C18VF("EmptyBundle");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.Unit] */
    @Override // X.C18VL
    public final void LJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SplashAdLogger.IDLE.i("IdleState", "onBeforeSuperCreate");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        LJIJ(activity, "create");
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // X.C18VL
    public final void onAppEnterForeground(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SplashAdLogger.IDLE.i("IdleState", "onAppEnterForeground");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJIJ(activity, "foreground");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILL(C18UI c18ui) {
        C18VF bundle = (C18VF) c18ui;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!Intrinsics.areEqual(bundle.LIZ, "init")) {
            C21335318Uq c21335318Uq = this.LIZJ;
            c21335318Uq.getClass();
            SplashAdLogger.STATE.i("SSM:SplashLifecycle", "onSplashComplete");
            QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), c21335318Uq.LIZJ);
            c21335318Uq.LIZIZ = new C18UK(SplashStateMachine.SplashState.IDLE);
            C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
            C777590UVm.LIZ.LIZIZ = false;
        }
        this.LJIIIZ = Intrinsics.areEqual(bundle.LIZ, "init");
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
        C21335318Uq c21335318Uq = this.LIZJ;
        boolean z = c21335318Uq.LIZIZ.LIZIZ;
        SplashAdLogger.STATE.e("SSM:SplashLifecycle", "onEnterSplash");
        if (!SplashDisableLogReport.LIZ()) {
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "try_pick_splash", null, null, null, null, "top_view", 60));
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(z ? 1 : 0), "is_cold_start");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LJ ? 1 : 0), "is_app_cold_start");
            c1570200qr1LIZ.LIZIZ();
        }
        QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), c21335318Uq.LIZJ);
        ThreadUtils.getMainThreadHandler().postDelayed(c21335318Uq.LIZJ, 240000L);
    }

    public final void LJIJ(Activity activity, String str) {
        boolean z = this.LIZLLL.LIZIZ;
        this.LIZJ.LIZIZ.LIZIZ = z;
        if (!this.LJIIIZ) {
            C18NE.LIZ((AbstractC21288118Cm) this.LJII.getValue());
        }
        C21336118Uy c21336118Uy = this.LJ;
        C18UE c18ue = new C18UE(activity, str, z);
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "idleToPrepare");
        if (c21336118Uy.LIZJ() instanceof C18VL) {
            if (c21336118Uy.LIZJ() != null) {
                c21336118Uy.LIZJ().LJIILJJIL(C18V3.LIZ(InterfaceC21336618Vd.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = c21336118Uy.LIZLLL().LIZ(InterfaceC21336618Vd.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + c21336118Uy.LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                c21336118Uy.LIZIZ = absSplashStateLIZ;
                if (c21336118Uy.LIZJ() instanceof InterfaceC21336618Vd) {
                    if (c21336118Uy.LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(c18ue);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPrepareState");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkCurrentState: current: ");
                sb.append(c21336118Uy.LIZJ().LJII());
                sb.append(" not: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC21336618Vd.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
                c21336118Uy.LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IIdleState");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkCurrentState: current: ");
        sb2.append(c21336118Uy.LIZJ().LJII());
        sb2.append(" not: ");
        sb2.append(Reflection.getOrCreateKotlinClass(C18VL.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
        c21336118Uy.LIZIZ();
    }
}
