package com.bytedance.android.ec.store.product.presenter.element.price;

import X.AbstractC605140Nhd;
import X.C0NV7;
import X.C337620D5h;
import X.C345000DXr;
import X.C357840Dtj;
import X.C605550NiI;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.element.price.ECProductCardPriceInfoElementPresenter;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public class ECProductCardPriceInfoElementPresenter extends AbstractC605140Nhd<StoreV2ProductItemVO> implements View.OnClickListener {
    public final LayoutTypes h;
    public final Lazy i;
    public final float j;
    public final int k;
    public final int l;

    public void LLJLILLLLZIIL(PriceBuilder priceBuilder, StoreV2ProductItemVO storeV2ProductItemVO) {
        throw null;
    }

    public void LLJLLL(StoreV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public boolean LLJZ(StoreV2ProductItemVO item) {
        C605550NiI c605550NiI;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Boolean bool = item.z;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) || ((c605550NiI = item.y) != null && Intrinsics.areEqual(c605550NiI.LIZLLL, bool2) && (str = item.h) != null && !StringsKt__StringsKt.isBlank(str) && this.h == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC605140Nhd
    public final void LLJL(final StoreV2ProductItemVO storeV2ProductItemVO) throws Resources.NotFoundException {
        String string;
        if (storeV2ProductItemVO != null) {
            PriceView priceView = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7n);
            if (priceView != null) {
                priceView.updatePrice(new Function1<PriceBuilder, Unit>(this, storeV2ProductItemVO) { // from class: X.0NiQ
                    public final StoreV2ProductItemVO a;
                    public final /* synthetic */ ECProductCardPriceInfoElementPresenter b;

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(PriceBuilder priceBuilder) {
                        PriceBuilder builder = priceBuilder;
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        this.b.LLJLILLLLZIIL(builder, this.a);
                        return Unit.INSTANCE;
                    }

                    {
                        Intrinsics.checkNotNullParameter(storeV2ProductItemVO, "vo");
                        this.b = this;
                        this.a = storeV2ProductItemVO;
                    }
                });
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7t);
            if (textView != null) {
                if (LLJZ(storeV2ProductItemVO)) {
                    textView.setVisibility(8);
                } else {
                    if (C337620D5h.LIZJ(storeV2ProductItemVO.C)) {
                        string = storeV2ProductItemVO.C;
                    } else {
                        string = ((Resources) this.i.getValue()).getString(R.string.__res_0x7f118300, C345000DXr.LIZIZ(storeV2ProductItemVO.k));
                    }
                    textView.setText(string);
                    textView.setVisibility(0);
                }
                LLJLLL(storeV2ProductItemVO);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardPriceInfoElementPresenter(Fragment fragment, LayoutTypes layoutType) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.h = layoutType;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 53));
        this.j = C0NV7.LIZ(17);
        this.k = C357840Dtj.LIZIZ(1);
        this.l = C357840Dtj.LIZIZ(2);
    }
}
