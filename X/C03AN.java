package X;

import com.bytedance.android.livesdkapi.depend.model.live.vr.VrSixdofTransferInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AN, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AN {
    public static final List<Integer> LIZ(VrSixdofTransferInfo vrSixdofTransferInfo) {
        Collection<Long> collectionValues;
        Intrinsics.checkNotNullParameter(vrSixdofTransferInfo, "<this>");
        Map<String, Long> layerStatus = vrSixdofTransferInfo.getLayerStatus();
        if (layerStatus != null && (collectionValues = layerStatus.values()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
            }
            return arrayList;
        }
        return null;
    }
}
