package X;

import Y.ACListenerS40S0100000_2;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131570fRY implements InterfaceC1130010fP2 {
    public final NewGiftPendant a;
    public RelativeLayout b;
    public Function0<Unit> c;
    public boolean d;

    @Override // X.InterfaceC1130010fP2
    public final void release() {
        this.c = null;
        this.d = false;
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void show() {
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    public C1131570fRY(NewGiftPendant pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.a = pendantView;
    }

    @Override // X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.a.a(R.id.tv_title);
        this.a.a(R.id._3f6_res_0x7f0abf4e);
        this.a.a(R.id.tv_subtitle);
        this.a.a(R.id.w4t);
        this.a.a(R.id._11f_res_0x7f0ab612);
        this.a.a(R.id.oaj);
        this.a.a(R.id.war);
        RelativeLayout relativeLayout = (RelativeLayout) this.a.a(R.id.k22);
        this.b = relativeLayout;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS40S0100000_2(this, 4465));
        }
    }
}
