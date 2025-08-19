package X;

import Y.AObserverS268S0100000_38;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10dY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19332910dY extends RecyclerView.ViewHolder {
    public final boolean a;
    public final boolean b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final InterfaceC19333410dd f;
    public final C1318760kJT g;

    public final FragmentActivity h2() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19332910dY(View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = false;
        this.b = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ft8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4__res_0x7f0a0535);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        InterfaceC19333410dd interfaceC19333410ddLJI = c19391710n2.LJI(h2(), !z);
        this.f = interfaceC19333410ddLJI;
        interfaceC19333410ddLJI.LIZIZ();
        interfaceC19333410ddLJI.LIZ();
        c19391710n2.LJIJI(h2(), (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, interfaceC19333410ddLJI);
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(h2());
        FragmentActivity fragmentActivityH2 = h2();
        Intrinsics.checkNotNull(fragmentActivityH2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        C1318760kJT c1318760kJTYk1 = C1318760kJT.Yk1(viewModelProviderOf, fragmentActivityH2);
        c1318760kJTYk1.al1("action_refresh", new AObserverS268S0100000_38(this, 2), false);
        this.g = c1318760kJTYk1;
    }
}
