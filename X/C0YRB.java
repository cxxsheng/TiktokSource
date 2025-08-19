package X;

import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.widget.CustomEllipsisTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRB, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YRB extends C0YM8 {
    public static final /* synthetic */ int v1 = 0;
    public final ViewGroup b1;
    public final TextView g1;
    public String p1;
    public String u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YRB(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yzw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b1 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yzy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g1 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.p1 = "";
        this.u1 = "";
    }

    @Override // X.C0YM8
    public final void b3(SearchAggregateCommodity searchAggregateCommodity) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_c_res_0x7f0a9206);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = (int) C085A.LIZIZ(2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        }
        if (C1198550hBa.LIZ(this.p1, this.u1)) {
            CustomEllipsisTextView customEllipsisTextView = (CustomEllipsisTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ej2);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wr0);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.x9k);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hrq);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kxh);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hrt);
            if (customEllipsisTextView != null) {
                customEllipsisTextView.setMaxLines(1);
                customEllipsisTextView.setSingleLine(true);
                customEllipsisTextView.setEnableBreakWord(true);
            }
            if (customEllipsisTextView != null) {
                customEllipsisTextView.setDisableEllipsis(false);
            }
            if (customEllipsisTextView != null) {
                customEllipsisTextView.setTextColor(-1);
            }
            if (textView != null) {
                textView.setTextColor(-1);
            }
            if (textView != null) {
                textView.setAlpha(0.5f);
            }
            if (textView2 != null) {
                textView2.setTextColor(-1);
                textView2.setAlpha(0.5f);
            }
            if (textView3 != null) {
                textView3.setTextColor(-1);
                textView3.setAlpha(0.5f);
            }
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f084b99);
                imageView.setAlpha(0.5f);
                imageView.setColorFilter(-1, PorterDuff.Mode.DST);
                ViewExtensionFunctionsKt.setMargin(imageView, 0, 0, 0, 0);
            }
            if (textView3 != null && textView3.getVisibility() == 8 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, 0, 0, 0);
            }
        }
    }

    @Override // X.C0YM8, X.C0YK8, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder, X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        String productStateText;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        super.s2(searchAggregateCommodity, i);
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null) {
            productStateText = commodity.getProductStateText();
        } else {
            productStateText = null;
        }
        if (!TextUtils.isEmpty(productStateText)) {
            this.b1.setVisibility(0);
            this.g1.setText(productStateText);
        } else {
            this.b1.setVisibility(8);
        }
    }
}
