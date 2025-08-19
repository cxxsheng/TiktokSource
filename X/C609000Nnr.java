package X;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.window.base.product.presenter.element.price.BaseECWindowProductCardPriceInfoElementPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609000Nnr implements Function1<PriceBuilder, Unit> {
    public final WindowV2ProductItemVO a;
    public final /* synthetic */ BaseECWindowProductCardPriceInfoElementPresenter b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(PriceBuilder priceBuilder) {
        PriceBuilder builder = priceBuilder;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.b.LLJLIL(builder, this.a);
        return Unit.INSTANCE;
    }

    public C609000Nnr(BaseECWindowProductCardPriceInfoElementPresenter baseECWindowProductCardPriceInfoElementPresenter, WindowV2ProductItemVO vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        this.b = baseECWindowProductCardPriceInfoElementPresenter;
        this.a = vo;
    }
}
