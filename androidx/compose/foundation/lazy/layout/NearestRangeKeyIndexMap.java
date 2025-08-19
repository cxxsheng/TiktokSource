package androidx.compose.foundation.lazy.layout;

import X.AbstractC387670F1u;
import X.C0F2N;
import X.C387700F1x;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS6S0202000_8;
import kotlin.ranges.IntRange;

/* loaded from: classes54.dex */
public final class NearestRangeKeyIndexMap implements C0F2N {
    public final ObjectIntMap<Object> LIZIZ;
    public final Object[] LIZJ;
    public final int LIZLLL;

    @Override // X.C0F2N
    public final int LIZIZ(Object obj) {
        ObjectIntMap<Object> objectIntMap = this.LIZIZ;
        int iFindKeyIndex = objectIntMap.findKeyIndex(obj);
        if (iFindKeyIndex >= 0) {
            return objectIntMap.values[iFindKeyIndex];
        }
        return -1;
    }

    @Override // X.C0F2N
    public final Object getKey(int i) {
        Object[] objArr = this.LIZJ;
        int i2 = i - this.LIZLLL;
        if (i2 >= 0 && i2 <= ArraysKt___ArraysKt.getLastIndex(objArr)) {
            return objArr[i2];
        }
        return null;
    }

    public NearestRangeKeyIndexMap(IntRange intRange, AbstractC387670F1u<?> abstractC387670F1u) {
        C387700F1x c387700F1xLJFF = abstractC387670F1u.LJFF();
        int first = intRange.getFirst();
        if (first >= 0) {
            int iMin = Math.min(intRange.getLast(), c387700F1xLJFF.LIZIZ - 1);
            if (iMin < first) {
                this.LIZIZ = ObjectIntMapKt.emptyObjectIntMap();
                this.LIZJ = new Object[0];
                this.LIZLLL = 0;
                return;
            } else {
                int i = (iMin - first) + 1;
                this.LIZJ = new Object[i];
                this.LIZLLL = first;
                MutableObjectIntMap mutableObjectIntMap = new MutableObjectIntMap(i);
                c387700F1xLJFF.LIZJ(first, iMin, new ALambdaS6S0202000_8(first, iMin, (int) mutableObjectIntMap, (MutableObjectIntMap<Object>) this, (NearestRangeKeyIndexMap) 1));
                this.LIZIZ = mutableObjectIntMap;
                return;
            }
        }
        "negative nearestRange.first".toString();
        throw new IllegalStateException("negative nearestRange.first");
    }
}
