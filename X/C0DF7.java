package X;

import android.content.Context;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.feed.enumeration.GoodPriceCardOrStripType;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DF7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DF7 {
    public final Context LIZ;
    public final ProductFeedViewModel LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public List<C0DE8> LJFF;
    public List<C0DE8> LJI;

    public static List LIZ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0DHV c0dhvLJIIIIZZ = ((C0DE8) it.next()).LJIIIIZZ();
            if (c0dhvLJIIIIZZ != null && c0dhvLJIIIIZZ.LIZIZ == 1001) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C0DHV c0dhvLJIIIIZZ2 = ((C0DE8) obj).LJIIIIZZ();
                    if (c0dhvLJIIIIZZ2 == null || c0dhvLJIIIIZZ2.LJIIZILJ() != 7) {
                        arrayList.add(obj);
                    }
                }
                return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            }
        }
        return list;
    }

    public final void LIZIZ(C0DE8 c0de8) {
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        String productId2;
        String strLJ = c0de8.LJ();
        if (strLJ != null && strLJ.length() != 0 && (!false) && strLJ != null) {
            if (Intrinsics.areEqual(c0de8.LJIIZILJ, GoodPriceCardOrStripType.GOOD_PRICE_CARD_1.getType())) {
                List<? extends Object> list = this.LIZIZ.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
                    if (orNull instanceof PromotionProductStruct) {
                        PromotionProductBaseStruct baseInfo2 = ((PromotionProductStruct) orNull).getBaseInfo();
                        if (baseInfo2 != null) {
                            productId2 = baseInfo2.getProductId();
                        } else {
                            productId2 = null;
                        }
                        if (Intrinsics.areEqual(productId2, strLJ)) {
                            this.LJI.add(0, c0de8);
                            List<C0DE8> listLIZ = LIZ(this.LJI);
                            this.LJI = listLIZ;
                            ProductFeedViewModel productFeedViewModel = this.LIZIZ;
                            productFeedViewModel.getClass();
                            Intrinsics.checkNotNullParameter(listLIZ, "<set-?>");
                            productFeedViewModel.f = listLIZ;
                            return;
                        }
                    }
                }
                return;
            }
            if (Intrinsics.areEqual(c0de8.LJIIZILJ, GoodPriceCardOrStripType.GOOD_PRICE_CARD_2.getType())) {
                int size2 = this.LJFF.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C0DE8 c0de82 = (C0DE8) CollectionsKt___CollectionsKt.getOrNull(this.LJFF, i2);
                    if (c0de82 != null) {
                        Promotion promotionLJFF = c0de82.LJFF();
                        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                            productId = baseInfo.getProductId();
                        } else {
                            productId = null;
                        }
                        if (Intrinsics.areEqual(productId, strLJ)) {
                            c0de82.LJJIJIIJI = true;
                            this.LJFF.add(i2 + 1, c0de8);
                            return;
                        }
                    }
                }
            }
        }
    }

    public C0DF7(Context context, ProductFeedViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = context;
        this.LIZIZ = viewModel;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
    }
}
