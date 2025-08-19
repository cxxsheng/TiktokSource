package X;

import android.app.Activity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18UC, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C18UC extends AbsSplashState<C18UE> implements C18VH {
    public final SplashStateMachine.SplashState LJIIIZ;
    public final C18UE LJIIJ;

    public void LIZIZ() {
    }

    @Override // X.C18VH
    public void onActivityCreate() {
    }

    public void onActivityResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.C18VP
    public final SplashStateMachine.SplashState LJII() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final C18UI LJIIL() {
        return this.LJIIJ;
    }

    @Override // X.C18VH
    public void onAppEnterBackground() {
        String str;
        C18NE.LIZ(new C18MI(this.LJIIIZ.name(), 21008));
        C18U6 c18u6 = this.LIZJ.LIZIZ.LJIIL;
        if (c18u6 != null && (str = c18u6.LIZJ) != null) {
            C18NF.LIZ(str, new C18MI(this.LJIIIZ.name(), 21008));
        }
        this.LJ.LJI(new C18V1("pickInterrupt", (Integer) null, 6));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18UC(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIIZ = SplashStateMachine.SplashState.PICK;
        this.LJIIJ = new C18UE(null, "", true);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
        C18UK c18uk = this.LIZJ.LIZIZ;
        c18uk.LJ = false;
        c18uk.LIZLLL = false;
    }
}
