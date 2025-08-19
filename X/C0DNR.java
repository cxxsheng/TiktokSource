package X;

import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DNR {
    public static final List<FeedCard> LIZ = new ArrayList();

    public static void LIZ(List list, List newList) {
        ECUrlModel eCUrlModel;
        PromotionProductStruct product;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        Intrinsics.checkNotNullParameter(newList, "newList");
        ArrayList arrayList = (ArrayList) LIZ;
        arrayList.clear();
        if (list != null && !list.isEmpty()) {
            int size = newList.size();
            for (int size2 = list.size(); size2 < size; size2++) {
                ((ArrayList) LIZ).add(newList.get(size2));
            }
        } else {
            arrayList.addAll(newList);
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            FeedCardProduct product2 = ((FeedCard) it.next()).getProduct();
            if (product2 != null && (product = product2.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null && (images = baseInfo.getImages()) != null) {
                eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images);
            } else {
                eCUrlModel = null;
            }
            ECFrescoHelper.requestImage(eCUrlModel, new ECFrescoHelper.Callback() { // from class: X.0DNS
                @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                public final void onFailure(Exception exc) {
                }

                @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    if (dataSource != null) {
                        dataSource.close();
                    }
                }
            });
        }
    }
}
