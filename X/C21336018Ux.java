package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.18Ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21336018Ux extends AbsSplashState<C18V1> implements C18VO {
    public final SplashStateMachine.SplashState LJIIIZ;
    public final C18V1 LJIIJ;

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final String LJIILIIL() {
        return "EndState";
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
    }

    @Override // X.C18VP
    public final SplashStateMachine.SplashState LJII() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final C18UI LJIIL() {
        return this.LJIIJ;
    }

    @Override // X.C18VO
    public final void onAppEnterForeground() {
        C18NE.LIZIZ(3);
        C18NF.LIZJ();
    }

    @Override // X.C18VO
    public final void onAppEnterBackground() {
        C21336118Uy c21336118Uy = this.LJ;
        C18VF c18vf = new C18VF("app_in_background");
        c21336118Uy.getClass();
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("endToIdle: idleBundle=");
        sb.append(c18vf);
        splashAdLogger.i("SSM:StateController", StringBuilderCache.release(sb));
        if (c21336118Uy.LIZJ() instanceof C18VO) {
            if (c21336118Uy.LIZJ() != null) {
                c21336118Uy.LIZJ().LJIILJJIL(C18V3.LIZ(C18VL.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = c21336118Uy.LIZLLL().LIZ(C18VL.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + c21336118Uy.LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                c21336118Uy.LIZIZ = absSplashStateLIZ;
                if (c21336118Uy.LIZJ() instanceof C18VL) {
                    if (c21336118Uy.LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(c18vf);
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
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IEndState");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkCurrentState: current: ");
        sb3.append(c21336118Uy.LIZJ().LJII());
        sb3.append(" not: ");
        sb3.append(Reflection.getOrCreateKotlinClass(C18VO.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb3));
        c21336118Uy.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21336018Ux(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIIZ = SplashStateMachine.SplashState.END;
        this.LJIIJ = new C18V1("EmptyBundle", (Integer) null, 6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C18UI r10) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21336018Ux.LJIILL(X.18UI):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.lang.Integer r5, com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine.SplashState r6, androidx.fragment.app.Fragment r7) {
        /*
            r4 = this;
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "from:"
            r2.append(r0)
            r2.append(r6)
            r0 = 44
            r2.append(r0)
            if (r5 == 0) goto L93
            int r1 = r5.intValue()
            r0 = 2
            if (r1 != r0) goto L56
            java.lang.String r0 = "发送延迟消息失败，rootView为空"
        L1c:
            r2.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger r2 = com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.END
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "error:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " from:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " errorMsg:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "EndState"
            r2.e(r0, r1)
            X.18Uq r1 = r4.LIZJ
            r0 = 5
            r1.LIZIZ(r0, r7)
            java.lang.String r0 = "splash_apm_state_error_to_end"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            return
        L56:
            int r1 = r5.intValue()
            r0 = 3
            if (r1 != r0) goto L60
            java.lang.String r0 = "跳过按钮为空"
            goto L1c
        L60:
            int r0 = r5.intValue()
            if (r0 != 0) goto L69
            java.lang.String r0 = "MainActivity为空"
            goto L1c
        L69:
            int r1 = r5.intValue()
            r0 = 1
            if (r1 != r0) goto L73
            java.lang.String r0 = "Android ContentView 为空"
            goto L1c
        L73:
            int r1 = r5.intValue()
            r0 = 4
            if (r1 != r0) goto L7d
            java.lang.String r0 = "AwemeSplashMask 为空"
            goto L1c
        L7d:
            int r1 = r5.intValue()
            r0 = 9
            if (r1 != r0) goto L88
            java.lang.String r0 = "QuickRoot 为空"
            goto L1c
        L88:
            int r1 = r5.intValue()
            r0 = 11
            if (r1 != r0) goto L93
            java.lang.String r0 = "StateMachine超时"
            goto L1c
        L93:
            java.lang.String r0 = "未知错误"
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21336018Ux.LJIJ(java.lang.Integer, com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine$SplashState, androidx.fragment.app.Fragment):void");
    }
}
