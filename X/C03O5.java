package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03O5, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03O5 extends C03O3 {
    public final Set<String> LIZ;

    public C03O5(Set<String> keyList) {
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        this.LIZ = keyList;
    }

    @Override // X.C03O3
    public final String LIZ(Map<String, String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Set setSubtract = CollectionsKt___CollectionsKt.subtract(this.LIZ, ((LinkedHashMap) param).keySet());
        if (setSubtract.isEmpty()) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("missing key(s): ");
        sb.append(setSubtract);
        return StringBuilderCache.release(sb);
    }
}
