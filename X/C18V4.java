package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18V4, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C18V4 extends AbsSplashState<C18V5> implements C18VK {
    public final SplashStateMachine.SplashState LJIIIZ;
    public final C18V5 LJIIJ;

    public void LIZJ() {
    }

    public void LJFF() {
    }

    public void LJI(String finishType) {
        Intrinsics.checkNotNullParameter(finishType, "finishType");
    }

    @Override // X.C18VP
    public final SplashStateMachine.SplashState LJII() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final C18UI LJIIL() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18V4(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIIZ = SplashStateMachine.SplashState.SHOW;
        this.LJIIJ = new C18V5(null, null, null, 7);
    }
}
