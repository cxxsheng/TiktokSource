package X;

import Y.ACListenerS43S0100000_6;
import android.view.View;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288640BCx implements InterfaceC1130010fP2 {
    public final NewGiftPendant a;
    public final String b;
    public View c;
    public View d;
    public boolean e;
    public String f;
    public String g;
    public JsonObject h;
    public Map<String, String> i;
    public Function1<? super C491101ow, Unit> j;

    public final View LIZ() {
        View view = this.d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extendContentLayout");
        return null;
    }

    public final View LIZIZ() {
        View view = this.c;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extendNewGiftLayout");
        return null;
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        if (this.c != null) {
            LIZIZ().setVisibility(8);
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void show() {
        if (this.c != null) {
            LIZIZ().setVisibility(0);
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void release() {
        this.j = null;
        this.e = false;
        this.f = "";
        this.g = "";
        this.h = null;
        this.i = null;
    }

    public C288640BCx(NewGiftPendant pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.a = pendantView;
        this.b = "ShoppingNormalRightExtendBlock";
        this.f = "";
        this.g = "";
    }

    @Override // X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        View viewA = this.a.a(R.id.k2a);
        Intrinsics.checkNotNullParameter(viewA, "<set-?>");
        this.c = viewA;
        View viewA2 = this.a.a(R.id.pm__res_0x7f0a6827);
        Intrinsics.checkNotNullParameter(viewA2, "<set-?>");
        this.d = viewA2;
        Intrinsics.checkNotNullParameter(this.a.a(R.id._2sv_res_0x7f0abb03), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id.m_e_res_0x7f0a5962), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id._2su_res_0x7f0abb02), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id.m_d_res_0x7f0a5961), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id.x___res_0x7f0a9e80), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id.p8s), "<set-?>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(), new ACListenerS43S0100000_6(this, 617));
    }

    public final void LIZJ(Function0 function0, boolean z) {
        hide();
        if (function0 != null) {
            function0.invoke();
        }
    }
}
