package X;

import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DBN, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DBN {
    public static String LIZ(List headResourceCardList, List productList) {
        int size;
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        C0DCO c0dcoLJIIJJI;
        List<Promotion> listLJII;
        String productId2;
        PromotionProductBaseStruct baseInfo2;
        Intrinsics.checkNotNullParameter(headResourceCardList, "headResourceCardList");
        Intrinsics.checkNotNullParameter(productList, "productList");
        StringBuilder sb = new StringBuilder();
        Iterator it = headResourceCardList.iterator();
        while (it.hasNext()) {
            C0DHV c0dhvLJIIIIZZ = ((C0DE8) it.next()).LJIIIIZZ();
            if (c0dhvLJIIIIZZ != null && (c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI()) != null && (listLJII = c0dcoLJIIJJI.LJII()) != null) {
                for (Promotion promotion : listLJII) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("2_");
                    PromotionProductStruct promotionInfo2 = promotion.getPromotionInfo();
                    if (promotionInfo2 != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
                        productId2 = baseInfo2.getProductId();
                    } else {
                        productId2 = null;
                    }
                    sb2.append(productId2);
                    sb.append(StringBuilderCache.release(sb2));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (productList.size() > 100) {
            size = productList.size() - 100;
        } else {
            size = 0;
        }
        int size2 = productList.size();
        while (size < size2) {
            C0DE8 c0de8 = (C0DE8) productList.get(size);
            Integer numLJIIIZ = c0de8.LJIIIZ();
            if (numLJIIIZ != null && numLJIIIZ.intValue() == 2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("2_");
                Promotion promotionLJFF = c0de8.LJFF();
                if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                    productId = baseInfo.getProductId();
                } else {
                    productId = null;
                }
                sb3.append(productId);
                sb.append(StringBuilderCache.release(sb3));
            }
            if (size < productList.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            size++;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
