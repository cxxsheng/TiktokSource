package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.miniluna.idl.media.BitRateInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ao6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194631Ao6 {
    public static final Quality LIZ(Quality target, List<BitRateInfo> availableBitRates, Track track) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(availableBitRates, "availableBitRates");
        Intrinsics.checkNotNullParameter(track, "track");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = availableBitRates.iterator();
        while (it.hasNext()) {
            Quality qualityLIZ = C2199011AvA.LIZ(Quality.Companion, ((BitRateInfo) it.next()).getQuality());
            if (qualityLIZ != null) {
                arrayList.add(qualityLIZ);
            }
        }
        if (arrayList.isEmpty()) {
            return target;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (it2.next() == target) {
                    return target;
                }
            }
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (((Quality) objPrevious).getValue() <= target.getValue()) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        Quality quality = (Quality) objPrevious;
        if (quality != null) {
            return quality;
        }
        return (Quality) CollectionsKt___CollectionsKt.first((List) arrayList);
    }
}
