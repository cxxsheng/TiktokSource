package com.bytedance.android.ec.window.base.product.presenter.element.price;

import X.C357840Dtj;
import X.C608990Nnq;
import android.graphics.Typeface;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowProductCardPriceElementPresenterExp extends C608990Nnq {
    public final Lazy n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductCardPriceElementPresenterExp(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(128));
    }

    @Override // X.C608990Nnq, com.bytedance.android.ec.window.base.product.presenter.element.price.BaseECWindowProductCardPriceInfoElementPresenter
    public final void LLJLIL(PriceBuilder it, WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(item, "item");
        super.LLJLIL(it, item);
        it.setPriceTypeface((Typeface) this.n.getValue());
        it.setPriceInFen(Long.valueOf(item.j));
        it.setBasePriceTextSize(DimensUtilKt.getDpFloat(18));
        it.setYuanSymbolTextSizeRatio(0.7777778f);
        it.setPriceDecimalTextSizeRatio(0.7222222f);
        it.setYuanSymbolMarginRight(C357840Dtj.LIZIZ(1));
        it.setYuanSymbolBold(true);
        it.setPrefixAlignOffset(0.0f);
        it.setSuffixAlignOffset(0.0f);
        it.setSuffixText(item.i);
        it.setSuffixTextBold(false);
        it.setSuffixTextSizeRatio(0.6111111f);
        it.setSuffixTextMarginLeft(this.k);
        it.setPriceTextColor(this.f1892m);
        it.setSuffixTextColor(this.f1892m);
    }
}
