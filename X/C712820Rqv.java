package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712820Rqv {
    public static final void LIZIZ(CreationData creationData) {
        creationData.getEditorData().saveCoverPackData((InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData()));
    }

    public static final int LIZ(List<Float> list) {
        float fFloatValue;
        float fFloatValue2;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str = String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(((Number) it.next()).floatValue())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                arrayList.add(Float.valueOf(Float.parseFloat(str)));
            }
            if (arrayList != null) {
                float fFloatValue3 = ((Number) arrayList.get(0)).floatValue();
                float fFloatValue4 = ((Number) arrayList.get(1)).floatValue();
                if (arrayList != null) {
                    fFloatValue = ((Number) arrayList.get(2)).floatValue();
                    fFloatValue2 = ((Number) arrayList.get(3)).floatValue();
                } else {
                    fFloatValue = 1.0f;
                    fFloatValue2 = 1.0f;
                }
                if (fFloatValue3 != 0.0f || fFloatValue4 != 0.0f || fFloatValue != 1.0f || fFloatValue2 != 1.0f) {
                    return 1;
                }
            }
        }
        return 0;
    }
}
