package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SeriesGift;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0slq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643870slq {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(List seriesGiftList, List list, GiftListRepository giftListRepository) {
        Set set;
        IGift iGiftH1;
        Intrinsics.checkNotNullParameter(seriesGiftList, "seriesGiftList");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((C1649700svF) it.next()).LJIIIIZZ);
            }
            set = CollectionsKt___CollectionsKt.toSet(arrayList);
        } else {
            set = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = seriesGiftList.iterator();
        while (it2.hasNext()) {
            SeriesGift seriesGift = (SeriesGift) it2.next();
            if (set != null && set.contains(Long.valueOf(seriesGift.getGiftId())) && (iGiftH1 = giftListRepository.h1(seriesGift.getGiftId(), null)) != null) {
                linkedHashMap.put(Long.valueOf(seriesGift.getGiftId()), iGiftH1);
            }
        }
        return linkedHashMap;
    }
}
