package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423650Gca extends RecyclerView.ViewHolder {
    public final TextView a;
    public final DmtStatusView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C423650Gca(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1ng_res_0x7f0ab3df);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uje);
        this.b = dmtStatusView;
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
    }
}
