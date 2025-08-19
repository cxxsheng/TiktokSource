package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18V6, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C18V6 extends AbsSplashState<C18V8> implements InterfaceC21336718Ve {
    @Override // X.C18VP
    public final SplashStateMachine.SplashState LJII() {
        return SplashStateMachine.SplashState.TRANSIT;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final C18UI LJIIL() {
        return new C18V8("EmptyBundle", null, null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18V6(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
