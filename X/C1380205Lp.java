package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1380205Lp extends RecyclerView.ViewHolder {
    public final DmtStatusView a;
    public final DmtTextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1380205Lp(Context context) {
        super(new DmtStatusView(context));
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        this.a = dmtStatusView;
        dmtStatusView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-1, -2));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(14.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3));
        dmtTextView.setText(R.string.__res_0x7f11226e);
        builderCreateDefaultBuilder.setEmptyView(dmtTextView);
        DmtTextView dmtTextView2 = new DmtTextView(context);
        dmtTextView2.setGravity(17);
        dmtTextView2.setTextSize(14.0f);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3));
        dmtTextView2.setText(R.string.__res_0x7f118911);
        this.b = dmtTextView2;
        builderCreateDefaultBuilder.setErrorView(dmtTextView2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setStartAnimationAfterAttach(true);
    }
}
