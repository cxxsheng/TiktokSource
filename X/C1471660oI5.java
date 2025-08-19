package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.trade.AnchorShelfDisplayTradeLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductLabelLayout;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oI5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471660oI5 extends AbstractC1471070oH8<C1471680oI7> {
    public final InterfaceC2168208Ur k;
    public final InterfaceC2168108Uq l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1478440oT1 f3386m;
    public final TextView n;
    public final AnchorShelfDisplayTradeLayout o;

    @Override // X.AbstractC1471070oH8
    public final boolean l2() {
        return C634170OnM.LIZ.LJII();
    }

    @Override // X.AbstractC1471070oH8
    public final boolean m2() {
        return C634170OnM.LIZ.LJIIIIZZ();
    }

    @Override // X.AbstractC1471070oH8
    public final boolean o2() {
        return C634170OnM.LIZ.LJ();
    }

    @Override // X.AbstractC1471070oH8
    public final boolean h2(InterfaceC1471260oHR interfaceC1471260oHR) {
        C1471680oI7 cardInfo = (C1471680oI7) interfaceC1471260oHR;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        return cardInfo.a.LIZJ(true);
    }

    @Override // X.AbstractC1471070oH8
    public final String j2(InterfaceC1471260oHR interfaceC1471260oHR) {
        C1471680oI7 cardInfo = (C1471680oI7) interfaceC1471260oHR;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        return cardInfo.LIZJ(null);
    }

    @Override // X.AbstractC1471070oH8
    public final String k2(InterfaceC1471260oHR interfaceC1471260oHR) {
        C1471680oI7 cardInfo = (C1471680oI7) interfaceC1471260oHR;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        return cardInfo.a.LJI();
    }

    @Override // X.AbstractC1471070oH8
    public final void i2(CommonProductLabelLayout labelLayout, InterfaceC1471260oHR interfaceC1471260oHR) {
        List<ProductLabelInfo> list;
        C1471680oI7 cardInfo = (C1471680oI7) interfaceC1471260oHR;
        Intrinsics.checkNotNullParameter(labelLayout, "labelLayout");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        ProductInfo productInfo = cardInfo.getProductInfo();
        if (productInfo != null) {
            C634170OnM c634170OnM = C634170OnM.LIZ;
            if (c634170OnM.LJII() && c634170OnM.LJIIIZ() && (list = productInfo.e) != null && (!list.isEmpty())) {
                List<ProductLabelInfo> list2 = productInfo.e;
                Intrinsics.checkNotNull(list2);
                labelLayout.LJIJJLI(list2);
                labelLayout.setVisibility(0);
                return;
            }
            labelLayout.setVisibility(8);
            return;
        }
        labelLayout.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1471660oI5(View itemView, InterfaceC2168208Ur onItemExplainButtonClickListener, InterfaceC2168108Uq onItemClickListener, C1471770oIG config) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onItemExplainButtonClickListener, "onItemExplainButtonClickListener");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(config, "config");
        this.k = onItemExplainButtonClickListener;
        this.l = onItemClickListener;
        this.f3386m = config;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v7x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._04r_res_0x7f0ab04f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (AnchorShelfDisplayTradeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
