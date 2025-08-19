package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037550czu extends UIModule<C1035300cwH, C1037490czo> implements InterfaceC1037510czq {
    public BuryView2 e;
    public Comment f;

    @Override // X.InterfaceC1037510czq
    public final void updateState() {
        BuryView2 buryView2 = this.e;
        if (buryView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            buryView2 = null;
        }
        buryView2.LIZJ(0L, ((C1035300cwH) this.a.bl1()).LIZ.getUserBuried(), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037550czu(C1037490czo viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // X.InterfaceC1037510czq
    public final void d31(int i) {
        BuryView2 buryView2 = this.e;
        if (buryView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            buryView2 = null;
        }
        buryView2.LIZJ(0L, C1037560czv.LIZ(i), true);
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        this.f = s.LIZ;
        BuryView2 buryView2 = this.e;
        BuryView2 buryView22 = null;
        if (buryView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            buryView2 = null;
        }
        buryView2.LIZJ(0L, s.LIZ.getUserBuried(), false);
        BuryView2 buryView23 = this.e;
        if (buryView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
        } else {
            buryView22 = buryView23;
        }
        buryView22.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cs8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        BuryView2 buryView2 = (BuryView2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = buryView2;
        if (buryView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            buryView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buryView2, new ACListenerS61S0100000_24(this, 60));
        C1037490czo c1037490czo = (C1037490czo) this.a;
        c1037490czo.getClass();
        c1037490czo.g = this;
    }
}
