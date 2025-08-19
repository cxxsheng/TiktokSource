package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051560dMV extends RecyclerView.ViewHolder {
    public final View a;
    public final DmtStatusView b;
    public final TextView c;

    public final void h2() {
        this.b.reset();
        this.c.setText(this.a.getContext().getString(R.string.__res_0x7f111822));
        TextView tvErrorView = this.c;
        Intrinsics.checkNotNullExpressionValue(tvErrorView, "tvErrorView");
        tvErrorView.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1051560dMV(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eaq);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eek);
    }
}
