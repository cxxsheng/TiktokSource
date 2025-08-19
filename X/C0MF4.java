package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.MLChannelRepeatFilterStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.MLChannelRepeatFilterTTL;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.MLChannelRepeatGidsMaxNum;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.RepeatFilter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MF4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MF4 {
    public static List LIZ() {
        if (MLChannelRepeatFilterStrategy.LIZ() == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis() - MLChannelRepeatFilterTTL.LIZ();
            ConcurrentHashMap<String, Long> concurrentHashMap = RepeatFilter.LIZIZ;
            int size = concurrentHashMap.values().size();
            Collection<Long> collectionValues = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            int iIntValue = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (iIntValue < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((Long) next).longValue() >= jCurrentTimeMillis) {
                    if (iIntValue >= 0) {
                        int i = size - iIntValue;
                        Lazy lazy = MLChannelRepeatGidsMaxNum.LIZ;
                        if (i > ((Number) lazy.getValue()).intValue()) {
                            iIntValue = size - ((Number) lazy.getValue()).intValue();
                        }
                        ConcurrentHashMap<String, Long> concurrentHashMap2 = RepeatFilter.LIZIZ;
                        Set<String> setKeySet = concurrentHashMap2.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        return C1688520tvr.LIZLLL(iIntValue, concurrentHashMap2.size(), CollectionsKt___CollectionsKt.toList(setKeySet));
                    }
                } else {
                    iIntValue++;
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static void LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            ConcurrentHashMap<String, Long> concurrentHashMap = RepeatFilter.LIZIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            concurrentHashMap.put(aid, Long.valueOf(C552300Leb.LIZIZ(aweme)));
        }
    }
}
