package X;

import Y.AComparatorS76S0000000_23;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.ConsumeRecordSetting;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.MultiCardRecorder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.SingleCardRecorder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* renamed from: X.0c8W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004450c8W {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        ArrayList arrayList = new ArrayList();
        SingleCardRecorder singleCardRecorder = SingleCardRecorder.LIZJ;
        if (singleCardRecorder.LJFF()) {
            singleCardRecorder.LJIILJJIL();
        }
        Collection collectionValues = ((LinkedHashMap) singleCardRecorder.LIZ).values();
        if (!collectionValues.isEmpty()) {
            arrayList.addAll(collectionValues);
        }
        MultiCardRecorder multiCardRecorder = MultiCardRecorder.LIZJ;
        if (multiCardRecorder.LJFF()) {
            multiCardRecorder.LJIILJJIL();
        }
        Collection collectionValues2 = ((LinkedHashMap) multiCardRecorder.LIZ).values();
        if (!collectionValues2.isEmpty()) {
            arrayList.addAll(collectionValues2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        Lazy lazy = ConsumeRecordSetting.LIZ;
        Collection collectionSubList = arrayList;
        if (size > ((ConsumeRecordSetting.Config) lazy.getValue()).getMaxUploadCount()) {
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS76S0000000_23(0));
            }
            collectionSubList = arrayList.subList(0, ((ConsumeRecordSetting.Config) lazy.getValue()).getMaxUploadCount());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionSubList, 10));
        Iterator it = collectionSubList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AbstractC1004470c8Y) it.next()).format());
        }
        return GsonUtil.toJson(arrayList2);
    }
}
