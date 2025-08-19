package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AI9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AI9 extends RecyclerView.ViewHolder {
    public final C2258851DMq a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AI9(View itemView, InterfaceC2258831DMo interfaceC2258831DMo) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wqo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3cl_res_0x7f0abec1);
        C2258851DMq c2258851DMq = new C2258851DMq(interfaceC2258831DMo);
        this.a = c2258851DMq;
        recyclerView.setLayoutManager(new GridLayoutManager(itemView.getContext(), 2));
        textView.setText(StyleRecommendTextManager.LIZ(10));
        recyclerView.setAdapter(c2258851DMq);
    }
}
