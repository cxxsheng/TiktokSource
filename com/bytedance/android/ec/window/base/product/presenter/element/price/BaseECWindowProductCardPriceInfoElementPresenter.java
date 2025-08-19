package com.bytedance.android.ec.window.base.product.presenter.element.price;

import X.AbstractC609120No3;
import X.C337620D5h;
import X.C345000DXr;
import X.C357840Dtj;
import X.C609000Nnr;
import X.C609010Nns;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public class BaseECWindowProductCardPriceInfoElementPresenter extends AbstractC609120No3<WindowV2ProductItemVO> implements View.OnClickListener {
    public final WindowLayoutTypes g;
    public final Lazy h;
    public final float i;
    public final int j;
    public final int k;

    public void LLJLIL(PriceBuilder priceBuilder, WindowV2ProductItemVO windowV2ProductItemVO) {
        throw null;
    }

    public void LLJLILLLLZIIL(WindowV2ProductItemVO item) throws Resources.NotFoundException {
        C609010Nns c609010Nns;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        PriceView priceView = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7n);
        if (priceView != null) {
            priceView.updatePrice(new C609000Nnr(this, item));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7t);
        if (textView == null) {
            return;
        }
        Boolean bool = item.A;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) || ((c609010Nns = item.z) != null && Intrinsics.areEqual(c609010Nns.LIZLLL, bool2) && (str = item.i) != null && !StringsKt__StringsKt.isBlank(str) && this.g == WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE)) {
            textView.setVisibility(8);
            return;
        }
        if (C337620D5h.LIZJ(item.D)) {
            string = item.D;
        } else {
            string = ((Resources) this.h.getValue()).getString(R.string.__res_0x7f118300, C345000DXr.LIZIZ(item.l));
        }
        textView.setText(string);
        textView.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseECWindowProductCardPriceInfoElementPresenter(Fragment fragment, WindowLayoutTypes layoutType) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.g = layoutType;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 86));
        this.i = C357840Dtj.LIZIZ(17);
        this.j = C357840Dtj.LIZIZ(1);
        this.k = C357840Dtj.LIZIZ(2);
    }
}
