package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.ECInteractionCheckParam;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.android.ec.model.response.ActionType;
import com.bytedance.android.livesdk.livecommerce.model.ECV2InteractionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A3A, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A3A {
    public static ECPromotionInterationData LIZ(ECV2InteractionData.InteractionContent item) {
        ArrayList arrayList;
        ECInteractionCheckParam eCInteractionCheckParam;
        C0A45 c0a45;
        ArrayList arrayList2;
        C0A42 c0a42;
        String str;
        ArrayList arrayList3;
        List<String> list;
        int i;
        Intrinsics.checkNotNullParameter(item, "item");
        List<ECV2InteractionData.InteractionElement> list2 = item.content;
        String str2 = null;
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(LIZIZ((ECV2InteractionData.InteractionElement) it.next()));
            }
        } else {
            arrayList = null;
        }
        ECV2InteractionData.InteractionContentCheck interactionContentCheck = item.check;
        if (interactionContentCheck != null) {
            eCInteractionCheckParam = new ECInteractionCheckParam(interactionContentCheck.product_id, interactionContentCheck.index);
        } else {
            eCInteractionCheckParam = null;
        }
        Map<String, String> map = item.eventParam;
        ECV2InteractionData.MessageProduct messageProduct = item.product;
        if (messageProduct != null) {
            ECUrlModel eCUrlModel = new ECUrlModel();
            ECV2InteractionData.ProductCover productCover = messageProduct.cover;
            if (productCover != null) {
                list = productCover.urlList;
            } else {
                list = null;
            }
            eCUrlModel.setUrlList(list);
            ECV2InteractionData.ProductCover productCover2 = messageProduct.cover;
            int i2 = 0;
            if (productCover2 != null) {
                i = productCover2.width;
            } else {
                i = 0;
            }
            eCUrlModel.setWidth(i);
            ECV2InteractionData.ProductCover productCover3 = messageProduct.cover;
            if (productCover3 != null) {
                i2 = productCover3.height;
            }
            eCUrlModel.setHeight(i2);
            c0a45 = new C0A45(eCUrlModel, messageProduct.showIndex, messageProduct.index);
        } else {
            c0a45 = null;
        }
        List<ECV2InteractionData.ListTopInteractionRow> list3 = item.rows;
        if (list3 != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                List<ECV2InteractionData.InteractionElement> list4 = ((ECV2InteractionData.ListTopInteractionRow) it2.next()).content;
                if (list4 != null) {
                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(LIZIZ((ECV2InteractionData.InteractionElement) it3.next()));
                    }
                } else {
                    arrayList3 = null;
                }
                arrayList2.add(new C0A3C(arrayList3));
            }
        } else {
            arrayList2 = null;
        }
        ECV2InteractionData.ListAction listAction = item.action;
        if (listAction != null) {
            ActionType actionType = ActionType.Biz;
            ECV2InteractionData.BizActionMeta bizActionMeta = listAction.bizAction;
            if (bizActionMeta != null) {
                str = bizActionMeta.actionName;
                str2 = bizActionMeta.actionParam;
            } else {
                str = null;
            }
            c0a42 = new C0A42(actionType, new C262040A8p(str, str2), null);
        } else {
            c0a42 = null;
        }
        return new ECPromotionInterationData(item.priority, item.loopCount, arrayList, eCInteractionCheckParam, map, c0a45, arrayList2, c0a42, item.bgColors);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ec.model.live.ECCustomizedElement LIZIZ(com.bytedance.android.livesdk.livecommerce.model.ECV2InteractionData.InteractionElement r40) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A3A.LIZIZ(com.bytedance.android.livesdk.livecommerce.model.ECV2InteractionData$InteractionElement):com.bytedance.android.ec.model.live.ECCustomizedElement");
    }
}
