package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.18Uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21336118Uy {
    public C21336218Uz LIZ;
    public AbsSplashState<? extends C18UI> LIZIZ;

    public C21336118Uy() {
        new LinkedList();
    }

    public final AbsSplashState<? extends C18UI> LIZJ() {
        AbsSplashState<? extends C18UI> absSplashState = this.LIZIZ;
        if (absSplashState != null) {
            return absSplashState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentState");
        return null;
    }

    public final C21336218Uz LIZLLL() {
        C21336218Uz c21336218Uz = this.LIZ;
        if (c21336218Uz != null) {
            return c21336218Uz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stateFactory");
        return null;
    }

    public final void LIZIZ() {
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: current ");
        sb.append(LIZJ().LJII());
        sb.append(" error, enter END");
        splashAdLogger.e(StringBuilderCache.release(sb));
        EnsureManager.ensureNotReachHere("splash_apm_state_error");
        LIZ(-1);
    }

    public final void LJII() {
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "pickToInsert");
        if (LIZJ() instanceof C18VH) {
            if (LIZJ() != null) {
                LIZJ().LJIILJJIL(C18V3.LIZ(C18VD.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = LIZLLL().LIZ(C18VD.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                this.LIZIZ = absSplashStateLIZ;
                if (LIZJ() instanceof C18VD) {
                    if (LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(absSplashStateLIZ.LJIIL());
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IInsertState");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkCurrentState: current: ");
                sb.append(LIZJ().LJII());
                sb.append(" not: ");
                sb.append(Reflection.getOrCreateKotlinClass(C18VD.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
                LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPickState");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkCurrentState: current: ");
        sb2.append(LIZJ().LJII());
        sb2.append(" not: ");
        sb2.append(Reflection.getOrCreateKotlinClass(C18VH.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
        LIZIZ();
    }

    public final void LIZ(Integer num) {
        C18V1 c18v1 = new C18V1("error", num, LIZJ().LJII());
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anyStateToError: endBundle=");
        sb.append(c18v1);
        splashAdLogger.i("SSM:StateController", StringBuilderCache.release(sb));
        if (LIZJ() instanceof C18VP) {
            if (LIZJ() != null) {
                LIZJ().LJIILJJIL(C18V3.LIZ(C18VO.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = LIZLLL().LIZ(C18VO.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                this.LIZIZ = absSplashStateLIZ;
                if (LIZJ() instanceof C18VO) {
                    if (LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(c18v1);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IEndState");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkCurrentState: current: ");
                sb2.append(LIZJ().LJII());
                sb2.append(" not: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C18VO.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
                LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ISplashState");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkCurrentState: current: ");
        sb3.append(LIZJ().LJII());
        sb3.append(" not: ");
        sb3.append(Reflection.getOrCreateKotlinClass(C18VP.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb3));
        LIZIZ();
    }

    public final void LJ(C18V1 c18v1) {
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertToEnd: endBundle=");
        sb.append(c18v1);
        splashAdLogger.i("SSM:StateController", StringBuilderCache.release(sb));
        if (LIZJ() instanceof C18VD) {
            if (LIZJ() != null) {
                LIZJ().LJIILJJIL(C18V3.LIZ(C18VO.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = LIZLLL().LIZ(C18VO.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                this.LIZIZ = absSplashStateLIZ;
                if (LIZJ() instanceof C18VO) {
                    if (LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(c18v1);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IEndState");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkCurrentState: current: ");
                sb2.append(LIZJ().LJII());
                sb2.append(" not: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C18VO.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
                LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IInsertState");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkCurrentState: current: ");
        sb3.append(LIZJ().LJII());
        sb3.append(" not: ");
        sb3.append(Reflection.getOrCreateKotlinClass(C18VD.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb3));
        LIZIZ();
    }

    public final void LJFF(C18V5 showBundle) {
        Intrinsics.checkNotNullParameter(showBundle, "showBundle");
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        splashAdLogger.i("SSM:StateController", "insertToShow");
        if (LIZJ() instanceof C18VD) {
            if (LIZJ() != null) {
                LIZJ().LJIILJJIL(C18V3.LIZ(C18VK.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = LIZLLL().LIZ(C18VK.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                this.LIZIZ = absSplashStateLIZ;
                if (LIZJ() instanceof C18VK) {
                    if (LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(showBundle);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IShowState");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkCurrentState: current: ");
                sb.append(LIZJ().LJII());
                sb.append(" not: ");
                sb.append(Reflection.getOrCreateKotlinClass(C18VK.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb));
                LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IInsertState");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkCurrentState: current: ");
        sb2.append(LIZJ().LJII());
        sb2.append(" not: ");
        sb2.append(Reflection.getOrCreateKotlinClass(C18VD.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
        LIZIZ();
    }

    public final void LJI(C18V1 c18v1) {
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pickToEnd: endBundle=");
        sb.append(c18v1);
        splashAdLogger.i("SSM:StateController", StringBuilderCache.release(sb));
        if (LIZJ() instanceof C18VH) {
            if (LIZJ() != null) {
                LIZJ().LJIILJJIL(C18V3.LIZ(C18VO.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = LIZLLL().LIZ(C18VO.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                this.LIZIZ = absSplashStateLIZ;
                if (LIZJ() instanceof C18VO) {
                    if (LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(c18v1);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IEndState");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkCurrentState: current: ");
                sb2.append(LIZJ().LJII());
                sb2.append(" not: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C18VO.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
                LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IPickState");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkCurrentState: current: ");
        sb3.append(LIZJ().LJII());
        sb3.append(" not: ");
        sb3.append(Reflection.getOrCreateKotlinClass(C18VH.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb3));
        LIZIZ();
    }

    public final void LJIIIIZZ(C18V8 transitBundle) {
        Intrinsics.checkNotNullParameter(transitBundle, "transitBundle");
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showToTransit: transitBundle=");
        sb.append(transitBundle);
        splashAdLogger.i("SSM:StateController", StringBuilderCache.release(sb));
        if (LIZJ() instanceof C18VK) {
            if (LIZJ() != null) {
                LIZJ().LJIILJJIL(C18V3.LIZ(InterfaceC21336718Ve.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = LIZLLL().LIZ(InterfaceC21336718Ve.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                this.LIZIZ = absSplashStateLIZ;
                if (LIZJ() instanceof InterfaceC21336718Ve) {
                    if (LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(transitBundle);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ITransitState");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkCurrentState: current: ");
                sb2.append(LIZJ().LJII());
                sb2.append(" not: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC21336718Ve.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
                LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IShowState");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkCurrentState: current: ");
        sb3.append(LIZJ().LJII());
        sb3.append(" not: ");
        sb3.append(Reflection.getOrCreateKotlinClass(C18VK.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb3));
        LIZIZ();
    }

    public final void LJIIIZ(C18V1 c18v1) {
        SplashAdLogger splashAdLogger = SplashAdLogger.STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transitToEnd: endBundle=");
        sb.append(c18v1);
        splashAdLogger.i("SSM:StateController", StringBuilderCache.release(sb));
        if (LIZJ() instanceof InterfaceC21336718Ve) {
            if (LIZJ() != null) {
                LIZJ().LJIILJJIL(C18V3.LIZ(C18VO.class));
                AbsSplashState<? extends C18UI> absSplashStateLIZ = LIZLLL().LIZ(C18VO.class);
                splashAdLogger.i("SSM:StateController", "changeState: from " + LIZJ().LJII() + " to " + absSplashStateLIZ.LJII());
                this.LIZIZ = absSplashStateLIZ;
                if (LIZJ() instanceof C18VO) {
                    if (LIZJ() != null) {
                        absSplashStateLIZ.LJIIJ(c18v1);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.IEndState");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkCurrentState: current: ");
                sb2.append(LIZJ().LJII());
                sb2.append(" not: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C18VO.class).getSimpleName());
                splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb2));
                LIZIZ();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ITransitState");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkCurrentState: current: ");
        sb3.append(LIZJ().LJII());
        sb3.append(" not: ");
        sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC21336718Ve.class).getSimpleName());
        splashAdLogger.d("SSM:StateController", StringBuilderCache.release(sb3));
        LIZIZ();
    }
}
