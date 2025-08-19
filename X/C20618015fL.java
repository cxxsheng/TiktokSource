package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15fL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20618015fL {
    public static void LIZ(List list) {
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        C20619815fd c20619815fdLJIILL;
        C20619615fb c20619615fbLIZ;
        ECUrlModel eCUrlModelLIZJ;
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InFeedProductV2 inFeedProductV2 = (InFeedProductV2) it.next();
            Iterator it2 = ((ArrayList) C15ZK.LIZ(inFeedProductV2)).iterator();
            while (it2.hasNext()) {
                C0OL7.LIZLLL(new C0OL7(((C15WD) it2.next()).LIZIZ, new C1886380z4z("ec_mall_infeed", "mall_infeed_product_image")));
            }
            InFeedProductPackData packData = inFeedProductV2.getPackData();
            if (packData != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null && (c20619815fdLJIILL = c20618315fO.LJIILL()) != null && (c20619615fbLIZ = c20619815fdLJIILL.LIZ()) != null && (eCUrlModelLIZJ = c20619615fbLIZ.LIZJ()) != null) {
                C0OL7.LIZLLL(new C0OL7(eCUrlModelLIZJ, new C1886380z4z("ec_mall_infeed", "mall_infeed_product_image")));
            }
        }
    }
}
