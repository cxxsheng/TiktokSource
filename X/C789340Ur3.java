package X;

import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ur3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789340Ur3 {
    public static final <K, V> V LIZ(Map<K, ? extends V> map, Function2<? super K, ? super V, Boolean> predict) {
        Intrinsics.checkNotNullParameter(predict, "predict");
        if (map == null) {
            return null;
        }
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            if (predict.invoke(entry.getKey(), entry.getValue()).booleanValue()) {
                return entry.getValue();
            }
        }
        return null;
    }
}
