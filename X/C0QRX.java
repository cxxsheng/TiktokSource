package X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QRX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QRX extends RecyclerView.ViewHolder {
    public final TextView a;
    public final /* synthetic */ C831150WcI b;

    public final GradientDrawable h2(boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UnitUtils.dp2px(14.0d));
        if (z) {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.BGInput));
            gradientDrawable.setStroke(UnitUtils.dp2px(0.5d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600f3));
            return gradientDrawable;
        }
        gradientDrawable.setStroke(UnitUtils.dp2px(0.5d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600f2));
        return gradientDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QRX(C831150WcI c831150WcI, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = c831150WcI;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_m_res_0x7f0a397a);
    }
}
