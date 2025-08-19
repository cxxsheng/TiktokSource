package com.bytedance.android.live.core.utils;

import android.util.SparseArray;
import com.bytedance.android.live.core.utils.functional.Optional;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* loaded from: classes27.dex */
public final class KotlinUtilsKt {
    public static final <T> Optional<T> LIZ(T t2) {
        Optional<T> optionalLIZJ = Optional.LIZJ(t2);
        Intrinsics.checkNotNullExpressionValue(optionalLIZJ, "ofNullable(...)");
        return optionalLIZJ;
    }

    public static final <T> T LIZJ(Optional<T> optional) {
        Intrinsics.checkNotNullParameter(optional, "<this>");
        T t2 = optional.LIZ;
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public static final <E> Sequence<E> LJ(SparseArray<E> sparseArray) {
        Intrinsics.checkNotNullParameter(sparseArray, "<this>");
        return SequencesKt__SequenceBuilderKt.sequence(new KotlinUtilsKt$valueSequence$1(sparseArray, null));
    }

    public static final String LIZLLL(Object obj) {
        int iHashCode;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        String hexString = Integer.toHexString(iHashCode);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public static final <K, V> Map.Entry<K, V> LIZIZ(Map<K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map.entrySet().iterator().hasNext()) {
            return map.entrySet().iterator().next();
        }
        return null;
    }
}
