package X;

import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DBM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DBM {
    public static final /* synthetic */ int LIZLLL = 0;
    public final ArrayList<String> LIZ = new ArrayList<>();
    public final ArrayList<String> LIZIZ = new ArrayList<>();
    public final ArrayList<String> LIZJ = new ArrayList<>();

    public final String LIZ() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.LIZIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            String next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append(next);
            if (i < this.LIZIZ.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZJ(List<String> productIds) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        this.LIZ.addAll(productIds);
        int size = this.LIZIZ.size();
        if (productIds.size() + size > 100) {
            ArrayList<String> arrayList = this.LIZIZ;
            List<String> listSubList = arrayList.subList(0, (size + productIds.size()) - 100);
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            arrayList.removeAll(listSubList);
        }
        this.LIZIZ.addAll(productIds);
    }

    public final void LIZIZ(List<C0DE8> productList) {
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(productList, "productList");
        int size = this.LIZIZ.size();
        if (productList.size() + size > 100) {
            ArrayList<String> arrayList = this.LIZIZ;
            List<String> listSubList = arrayList.subList(0, (size + productList.size()) - 100);
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            arrayList.removeAll(listSubList);
        }
        int size2 = this.LIZJ.size();
        if (productList.size() + size2 > 100) {
            ArrayList<String> arrayList2 = this.LIZJ;
            List<String> listSubList2 = arrayList2.subList(0, (size2 + productList.size()) - 100);
            Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
            arrayList2.removeAll(CollectionsKt___CollectionsKt.toSet(listSubList2));
        }
        for (C0DE8 c0de8 : productList) {
            Integer numLJIIIZ = c0de8.LJIIIZ();
            if (numLJIIIZ != null && numLJIIIZ.intValue() == 2) {
                Promotion promotionLJFF = c0de8.LJFF();
                if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                    productId = baseInfo.getProductId();
                } else {
                    productId = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("2_");
                sb.append(productId);
                this.LIZIZ.add(StringBuilderCache.release(sb));
                if (productId != null) {
                    this.LIZJ.add(productId);
                }
            }
        }
    }
}
