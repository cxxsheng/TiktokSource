package X;

import X.InterfaceC1471260oHR;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductIntroductionLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductLabelLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductPriceView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oH8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1471070oH8<T extends InterfaceC1471260oHR> extends RecyclerView.ViewHolder {
    public final ConstraintLayout a;
    public final HSImageView b;
    public final TextView c;
    public final LinearLayout d;
    public final TextView e;
    public final Button f;
    public final TextView g;
    public final CommonProductIntroductionLayout h;
    public final CommonProductLabelLayout i;
    public final CommonProductPriceView j;

    public abstract boolean h2(T t2);

    public abstract void i2(CommonProductLabelLayout commonProductLabelLayout, T t2);

    public abstract String j2(T t2);

    public abstract String k2(T t2);

    public abstract boolean l2();

    public abstract boolean m2();

    public abstract boolean o2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1471070oH8(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c4f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c4i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b8m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sl0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xro);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ut__res_0x7f0a88b2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (CommonProductIntroductionLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.i = (CommonProductLabelLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qm2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.j = (CommonProductPriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
    }

    public final void p2(T cardInfo) {
        boolean z;
        int i;
        Pair pair;
        int i2;
        boolean z2;
        ProductPriceInfo productPriceInfo;
        List<ProductIntroductionInfo> list;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        this.c.setText(String.valueOf(C1469970oFM.LIZ(cardInfo.getCardId())));
        boolean z3 = false;
        if (cardInfo.getStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        LinearLayout linearLayout = this.d;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        this.e.setText(j2(cardInfo));
        ImageLoader.LJIIJ(this.b, k2(cardInfo));
        boolean zH2 = h2(cardInfo);
        if (zH2) {
            this.g.setVisibility(0);
            this.g.setText(cardInfo.LIZIZ());
        } else {
            this.g.setVisibility(8);
        }
        ProductInfo productInfo = cardInfo.getProductInfo();
        if (l2() && productInfo != null) {
            LinearLayout linearLayout2 = this.d;
            if (productInfo.h) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            linearLayout2.setVisibility(i2);
            if (m2() && (list = productInfo.d) != null && !list.isEmpty()) {
                CommonProductIntroductionLayout commonProductIntroductionLayout = this.h;
                List<ProductIntroductionInfo> list2 = productInfo.d;
                Intrinsics.checkNotNull(list2);
                commonProductIntroductionLayout.LJIJJLI(list2);
                this.h.setVisibility(0);
                z2 = true;
            } else {
                this.h.setVisibility(8);
                z2 = false;
            }
            if (o2() && (productPriceInfo = productInfo.f) != null) {
                CommonProductPriceView commonProductPriceView = this.j;
                Intrinsics.checkNotNull(productPriceInfo);
                commonProductPriceView.LIZIZ(productPriceInfo);
                this.j.setVisibility(0);
            } else {
                this.j.setVisibility(8);
            }
            z3 = z2;
        } else {
            this.h.setVisibility(8);
            this.j.setVisibility(8);
        }
        if (zH2 && z3) {
            this.i.setVisibility(8);
        } else {
            i2(this.i, cardInfo);
        }
        int iLJIILL = C1470590oGM.LIZ.getValue().LJIILL();
        if (iLJIILL != 1) {
            if (iLJIILL != 2) {
                pair = TuplesKt.to(Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(87)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(87)));
            } else {
                AbstractC1461890o2K.d.getClass();
                if (C1469960oFL.LIZLLL(C1461940o2P.LIZIZ())) {
                    pair = TuplesKt.to(Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(116)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(116)));
                } else {
                    pair = TuplesKt.to(Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(87)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(87)));
                }
            }
        } else {
            pair = TuplesKt.to(Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(116)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(116)));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        HSImageView hSImageView = this.b;
        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
        layoutParams.width = iIntValue;
        layoutParams.height = iIntValue2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
    }
}
