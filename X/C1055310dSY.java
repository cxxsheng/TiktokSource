package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055310dSY extends AbstractC1055280dSV<Object> implements InterfaceC1055670dT8 {
    public View f;
    public final C1049600dJL g;

    @Override // X.InterfaceC1055670dT8
    public final void C4() {
    }

    @Override // X.InterfaceC1055670dT8
    public final C1049600dJL md() {
        return this.g;
    }

    @Override // X.InterfaceC1055670dT8
    public final void ak0() {
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.AbstractC1055280dSV
    public final /* bridge */ /* synthetic */ void LIZLLL(C1055440dSl c1055440dSl) {
        LIZLLL(c1055440dSl);
    }

    @Override // X.AbstractC1055280dSV
    /* renamed from: LJ */
    public final void LIZLLL(C1055440dSl viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        View viewLIZ = viewProvider.LIZ(this.b);
        this.f = viewLIZ;
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS61S0100000_24(this, 44));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055310dSY(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIIIZZ(InterfaceC1055670dT8.class, this);
        managerContext.D = this;
        this.g = new C1049600dJL(managerContext.l);
    }
}
