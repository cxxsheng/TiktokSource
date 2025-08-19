package X;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.feedbackpanel.enums.WhereType;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DUI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DUI extends RecyclerView.ViewHolder {
    public final LinearLayout a;
    public final View b;
    public final ECDraweeView c;
    public final TextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DUI(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.il0);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.il8);
        this.c = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.il7);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.il6);
    }

    public final void h2(C0DUL c0dul, C0DUJ itemData) {
        String firstUrl;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        WhereType whereType = itemData.LIZLLL;
        if (whereType != null) {
            int i = C0DUK.LIZ[whereType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.a.setBackgroundResource(R.drawable.__res_0x7f081923);
                            this.b.setVisibility(8);
                        }
                    } else {
                        this.a.setBackgroundResource(R.drawable.__res_0x7f081921);
                        this.b.setVisibility(8);
                    }
                } else {
                    this.a.setBackgroundResource(R.drawable.__res_0x7f081922);
                    this.b.setVisibility(0);
                }
            } else {
                this.a.setBackgroundResource(R.drawable.__res_0x7f081924);
                this.b.setVisibility(0);
            }
        }
        ECDraweeView iconView = this.c;
        Intrinsics.checkNotNullExpressionValue(iconView, "iconView");
        ECUrlModel eCUrlModel = itemData.LIZIZ;
        if (eCUrlModel != null) {
            firstUrl = eCUrlModel.getFirstUrl();
        } else {
            firstUrl = null;
        }
        ImageHelper.LJ(iconView, firstUrl, new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, 120);
        this.d.setText(itemData.LIZJ);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C321390Cc2.LIZIZ(itemView, null, null, new ALambdaS480S0200000_7(c0dul, itemData, 107));
    }
}
