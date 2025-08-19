package X;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.ClickRecomStyleOptEnableExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885780YiD extends RecyclerView.ViewHolder {
    public final LinearLayout a;
    public final TextView b;
    public final SmartImageView c;
    public final SmartImageView d;
    public TextView e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C885780YiD(View itemView, String columnType, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(columnType, "columnType");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xgx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2fv_res_0x7f0ab8f4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m5t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m5o);
        if (Intrinsics.areEqual(columnType, "dual") && z && linearLayout != null) {
            if (ClickRecomStyleOptEnableExperiment.LIZ()) {
                linearLayout.setPadding((int) C938603ev.LIZ(10), 0, (int) C938603ev.LIZ(10), 0);
                IMExtKt.setHeight(linearLayout, (int) C938603ev.LIZ(44));
                linearLayout.setBackgroundResource(R.drawable.__res_0x7f08543e);
                textView.setTextSize(14.0f);
                C885050Yh2.LIZJ(14, textView);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0601ad));
                return;
            }
            linearLayout.setPadding((int) C938603ev.LIZ(10), linearLayout.getPaddingTop(), (int) C938603ev.LIZ(10), linearLayout.getPaddingBottom());
            linearLayout.setBackgroundResource(R.drawable.__res_0x7f08543d);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0601ae));
        }
    }
}
