package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QVU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QVU extends RecyclerView.ViewHolder {
    public final TextView a;
    public final SmartImageView b;
    public final int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0QVU(ViewGroup parent) throws Throwable {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d80, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1pq_res_0x7f0ab43b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mky);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = smartImageView;
        this.c = 48;
        View view = this.itemView;
        if ((view instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) view) != null) {
            int iLIZJ = C19446310vq.LIZ.LIZJ(48, LargeFontRule.MAX_115);
            constraintLayout.setMinWidth(DimensUtilKt.LIZIZ(iLIZJ == null ? 48 : iLIZJ) + DimensUtilKt.LIZIZ(14));
        }
        C19446310vq c19446310vq = C19446310vq.LIZ;
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        c19446310vq.LIZLLL(smartImageView, 48, 48, largeFontRule);
        c19446310vq.LIZIZ(textView, 12, largeFontRule);
    }
}
