package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339100DAz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(BaseMetricsEvent baseMetricsEvent, Context context) {
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object obj = ((C0DBC) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C0DBC.class)).a;
            if (!(obj instanceof C2043507sk)) {
                obj = null;
            }
            C2043507sk c2043507sk = (C2043507sk) obj;
            if (c2043507sk != null) {
                baseMetricsEvent.appendExtraParams(c2043507sk.LIZ);
            }
        }
        baseMetricsEvent.post(null, null);
    }

    public static void LIZLLL(BaseMetricsEvent baseMetricsEvent, Context context) {
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (context != null) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object obj = ((C0DBC) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C0DBC.class)).a;
            if (!(obj instanceof C2043507sk)) {
                obj = null;
            }
            C2043507sk c2043507sk = (C2043507sk) obj;
            if (c2043507sk != null) {
                baseMetricsEvent.appendBaseParams(c2043507sk.LIZ);
            }
        }
        baseMetricsEvent.post(null, null);
    }

    public static void LIZ(Context context, C0DE8 c0de8) {
        String strLIZ;
        String str;
        Integer numValueOf;
        String productId;
        String promotionId;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo2;
        Promotion promotionLJFF3;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo3;
        C0DBP c0dbpLIZLLL;
        Integer promotionSource = null;
        C340730DHg c340730DHg = new C340730DHg(null);
        c340730DHg.v = "guess_you_like_product";
        if (c0de8 != null && (c0dbpLIZLLL = c0de8.LIZLLL()) != null) {
            strLIZ = c0dbpLIZLLL.LIZ();
        } else {
            strLIZ = null;
        }
        c340730DHg.F = strLIZ;
        if (c0de8 != null) {
            str = c0de8.LJIJJ;
        } else {
            str = null;
        }
        c340730DHg.S = str;
        if (c0de8 != null) {
            numValueOf = Integer.valueOf(c0de8.LJIL);
        } else {
            numValueOf = null;
        }
        c340730DHg.w = String.valueOf(numValueOf);
        if (c0de8 != null && (promotionLJFF3 = c0de8.LJFF()) != null && (promotionInfo3 = promotionLJFF3.getPromotionInfo()) != null && (baseInfo3 = promotionInfo3.getBaseInfo()) != null) {
            productId = baseInfo3.getProductId();
        } else {
            productId = null;
        }
        c340730DHg.f1492t = productId;
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
            promotionId = baseInfo2.getPromotionId();
        } else {
            promotionId = null;
        }
        c340730DHg.c = promotionId;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            promotionSource = baseInfo.getPromotionSource();
        }
        c340730DHg.d = String.valueOf(promotionSource);
        LIZLLL(c340730DHg, context);
    }

    public static void LIZIZ(Context context, SameProductViewModel viewModel, C0DE8 c0de8) {
        String productId;
        String strLIZ;
        String str;
        String string;
        String promotionId;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo2;
        C0DBP c0dbpLIZLLL;
        Promotion promotionLJFF3;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (c0de8 == null || (promotionLJFF3 = c0de8.LJFF()) == null || (promotionInfo3 = promotionLJFF3.getPromotionInfo()) == null || (baseInfo3 = promotionInfo3.getBaseInfo()) == null || (productId = baseInfo3.getProductId()) == null) {
            productId = "";
        }
        if (viewModel.n.contains(productId)) {
            return;
        }
        viewModel.n.add(productId);
        C340700DHd c340700DHd = new C340700DHd();
        c340700DHd.o = "guess_you_like_product";
        Integer promotionSource = null;
        if (c0de8 != null && (c0dbpLIZLLL = c0de8.LIZLLL()) != null) {
            strLIZ = c0dbpLIZLLL.LIZ();
        } else {
            strLIZ = null;
        }
        c340700DHd.f1496t = strLIZ;
        if (c0de8 != null) {
            str = c0de8.LJIJJ;
        } else {
            str = null;
        }
        c340700DHd.u = str;
        if (c0de8 != null) {
            string = Integer.valueOf(c0de8.LJIL).toString();
        } else {
            string = null;
        }
        c340700DHd.p = string;
        c340700DHd.l = productId;
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
            promotionId = baseInfo2.getPromotionId();
        } else {
            promotionId = null;
        }
        c340700DHd.c = promotionId;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            promotionSource = baseInfo.getPromotionSource();
        }
        c340700DHd.d = String.valueOf(promotionSource);
        LIZLLL(c340700DHd, context);
    }
}
