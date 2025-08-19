package X;

import X.C339950DEg;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339950DEg extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public final PriceView a;
    public PromotionProductStruct b;
    public final String c;
    public PromotionProductPriceStruct d;

    public final void LIZIZ() {
        long jLongValue;
        long jLongValue2;
        Long maxPrice;
        Long lLJ = C0DAJ.LJ(this.d);
        long jLongValue3 = 0;
        if (lLJ != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 0;
        }
        PromotionProductPriceStruct promotionProductPriceStruct = this.d;
        if (promotionProductPriceStruct != null && (maxPrice = promotionProductPriceStruct.getMaxPrice()) != null) {
            jLongValue2 = maxPrice.longValue();
        } else {
            jLongValue2 = 0;
        }
        Long lLIZJ = C0DAJ.LIZJ(this.d);
        if (lLIZJ != null) {
            lLIZJ.longValue();
        }
        Long minPrice = C0DAJ.LIZIZ(this.d).getMinPrice();
        if (minPrice != null) {
            jLongValue3 = minPrice.longValue();
        }
        PromotionProductPriceStruct promotionProductPriceStruct2 = this.d;
        if (promotionProductPriceStruct2 != null) {
            promotionProductPriceStruct2.getHeader();
        }
        LIZJ(jLongValue, jLongValue2, jLongValue3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.w.InFlowPriceViewV1", "com_bytedance_android_shopping_feed_widget_InFlowPriceViewV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C339950DEg(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = PluginResourcesKt.string(context, R.string.__res_0x7f11193c);
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dda, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0dda, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ndf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PriceView priceView = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = priceView;
        if (C0DCA.LJIJ()) {
            priceView.updateBasePriceTextSize(C0D55.LIZ(24.0f));
        }
    }

    public static String LIZ(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(' ');
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return str2;
    }

    public final void LIZJ(final long j, long j2, final long j3) {
        boolean z;
        final String header;
        PromotionDiscountPrice discountPrice;
        PromotionDepositPresaleActivity depositPresaleActivity;
        PromotionProductStruct promotionProductStruct = this.b;
        if (promotionProductStruct != null && (depositPresaleActivity = C339470DCk.LIZJ(promotionProductStruct).getDepositPresaleActivity()) != null && PromotionDepositPresaleActivityKt.isInDepositPresale(depositPresaleActivity) && C02YH.LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        PromotionProductPriceStruct promotionProductPriceStruct = this.d;
        final String str = null;
        if (promotionProductPriceStruct == null || (discountPrice = promotionProductPriceStruct.getDiscountPrice()) == null || (header = discountPrice.getHeader()) == null) {
            PromotionProductPriceStruct promotionProductPriceStruct2 = this.d;
            if (promotionProductPriceStruct2 != null) {
                header = promotionProductPriceStruct2.getHeader();
            } else {
                header = null;
            }
        }
        PromotionProductStruct promotionProductStruct2 = this.b;
        if (promotionProductStruct2 != null) {
            promotionProductStruct2.setActivityLabel(header);
        }
        PromotionDiscountPrice promotionDiscountPriceLIZIZ = C0DAJ.LIZIZ(this.d);
        if (C0D9W.LJIJJLI(Long.valueOf(j), promotionDiscountPriceLIZIZ, Long.valueOf(j3))) {
            if (j2 > j || C0D9W.LJIL(promotionDiscountPriceLIZIZ)) {
                str = this.c;
            }
            final String str2 = str;
            final String str3 = header;
            this.a.updatePrice(new Function1<PriceBuilder, Unit>() { // from class: com.bytedance.android.shopping.feed.widget.InFlowPriceViewV1$updatePrice$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PriceBuilder priceBuilder) {
                    PriceBuilder it = priceBuilder;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.setPriceInFen(Long.valueOf(j3));
                    C339950DEg c339950DEg = this;
                    String str4 = str2;
                    String str5 = str3;
                    c339950DEg.getClass();
                    it.setSuffixText(C339950DEg.LIZ(str4, str5));
                    return Unit.INSTANCE;
                }
            });
        } else {
            if (j2 > j) {
                str = this.c;
            }
            this.a.updatePrice(new Function1<PriceBuilder, Unit>() { // from class: com.bytedance.android.shopping.feed.widget.InFlowPriceViewV1$updatePrice$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PriceBuilder priceBuilder) {
                    PriceBuilder it = priceBuilder;
                    Intrinsics.checkNotNullParameter(it, "it");
                    long j4 = j3;
                    if (1 > j4 || j4 >= j) {
                        j4 = j;
                    }
                    it.setPriceInFen(Long.valueOf(j4));
                    C339950DEg c339950DEg = this;
                    String str4 = str;
                    String str5 = header;
                    c339950DEg.getClass();
                    it.setSuffixText(C339950DEg.LIZ(str4, str5));
                    return Unit.INSTANCE;
                }
            });
        }
        if (z) {
            this.a.updatePrice(new ALambdaS891S0100000_7(this, 373));
        }
    }
}
