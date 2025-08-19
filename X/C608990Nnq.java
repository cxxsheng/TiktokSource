package X;

import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.product.presenter.element.price.BaseECWindowProductCardPriceInfoElementPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C608990Nnq extends BaseECWindowProductCardPriceInfoElementPresenter {
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final int f1892m;

    @Override // X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) throws Resources.NotFoundException {
        if (windowV2ProductItemVO != null) {
            LLJLILLLLZIIL(windowV2ProductItemVO);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C608990Nnq(Fragment fragment) {
        WindowLayoutTypes layoutType = WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        super(fragment, layoutType);
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(129));
        this.f1892m = -52412;
    }

    @Override // com.bytedance.android.ec.window.base.product.presenter.element.price.BaseECWindowProductCardPriceInfoElementPresenter
    public void LLJLIL(PriceBuilder it, WindowV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(item, "item");
        it.setPriceInFen(Long.valueOf(item.j));
        it.setBasePriceTextSize(this.i);
        it.setYuanSymbolMarginRight(this.j);
        it.setYuanSymbolBold(false);
        it.setSuffixText(item.i);
        it.setSuffixTextBold(false);
        it.setSuffixTextSizeRatio(0.64705884f);
        it.setSuffixTextMarginLeft(this.k);
        it.setPriceTypeface((Typeface) this.l.getValue());
        it.setSuffixTextMarginLeft(this.k);
        it.setYuanSymbolTextSizeRatio(0.7777778f);
        it.setPriceBold(false);
        it.setSuffixTextBold(false);
        it.setPriceTextColor(this.f1892m);
        it.setSuffixTextColor(this.f1892m);
    }
}
