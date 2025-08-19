package com.bytedance.android.ec.store.product.presenter.element.price;

import X.C0NV7;
import X.C337620D5h;
import X.C357840Dtj;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECShopProductCardPriceElementPresenterExp extends ECProductCardPriceInfoElementPresenter {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5322m;

    public /* synthetic */ ECShopProductCardPriceElementPresenterExp(Fragment fragment) {
        this(fragment, LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE);
    }

    @Override // com.bytedance.android.ec.store.product.presenter.element.price.ECProductCardPriceInfoElementPresenter
    public final boolean LLJZ(StoreV2ProductItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item.z, Boolean.TRUE);
    }

    @Override // com.bytedance.android.ec.store.product.presenter.element.price.ECProductCardPriceInfoElementPresenter
    public final void LLJLLL(StoreV2ProductItemVO item) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!LLJZ(item) && (str = item.h) != null && !StringsKt__StringsKt.isBlank(str)) {
            String str3 = item.C;
            if (((str3 == null || StringsKt__StringsKt.isBlank(str3)) && item.k == 0) || (str2 = item.h) == null || StringsKt__StringsKt.isBlank(str2) || this.h != LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7q);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, C357840Dtj.LIZIZ(25), 0);
            }
            final PriceView priceView = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7n);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7t);
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: com.bytedance.android.ec.store.product.presenter.element.price.ECShopProductCardPriceElementPresenterExp$handleConflict$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    Layout layout;
                    TextView textView2 = textView;
                    if (textView2 != null && (layout = textView2.getLayout()) != null) {
                        numValueOf = Integer.valueOf(layout.getEllipsisCount(0));
                    } else {
                        numValueOf = null;
                    }
                    if (C337620D5h.LJI(numValueOf) > 0) {
                        PriceView priceView2 = priceView;
                        if (priceView2 != null) {
                            priceView2.updatePrice(AFLambdaS368S0000000_14.get$arr$(17));
                        }
                        PriceView priceView3 = priceView;
                        if (priceView3 != null) {
                            priceView3.requestLayout();
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopProductCardPriceElementPresenterExp(Fragment fragment, LayoutTypes layoutType) {
        super(fragment, layoutType);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.f5322m = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(114));
    }

    @Override // com.bytedance.android.ec.store.product.presenter.element.price.ECProductCardPriceInfoElementPresenter
    public final void LLJLILLLLZIIL(PriceBuilder it, StoreV2ProductItemVO item) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(item, "item");
        Integer num = item.i;
        if (num != null && num.intValue() == 2) {
            drawable = getQContext().context().getDrawable(R.drawable.__res_0x7f085a47);
        } else {
            drawable = null;
        }
        it.setPriceInFen(Long.valueOf(item.j));
        it.setBasePriceTextSize(C0NV7.LIZ(18));
        it.setYuanSymbolTextSizeRatio(0.7222222f);
        it.setPriceDecimalTextSizeRatio(0.7222222f);
        it.setYuanSymbolMarginRight(C357840Dtj.LIZIZ(1));
        it.setYuanSymbolBold(true);
        it.setPrefixAlignOffset(0.0f);
        it.setSuffixText(item.h);
        it.setSuffixTextIcon(drawable);
        it.setSuffixTextBold(false);
        it.setSuffixTextSizeRatio(0.6111111f);
        it.setSuffixTextMarginLeft(C357840Dtj.LIZIZ(2));
        it.setSuffixAlignOffset(1.0f);
        it.setPriceTypeface((Typeface) this.f5322m.getValue());
    }
}
