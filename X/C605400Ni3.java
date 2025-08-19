package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ni3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605400Ni3<T> {
    public static final Map<String, C605400Ni3<?>> LIZIZ = new LinkedHashMap();
    public static final Map<String, String> LIZJ = new LinkedHashMap();
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataKey_");
        sb.append(hashCode());
        sb.append('_');
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C605400Ni3(String realKey, T... possibleValues) {
        Intrinsics.checkNotNullParameter(realKey, "realKey");
        Intrinsics.checkNotNullParameter(possibleValues, "possibleValues");
        this.LIZ = realKey;
    }
}
