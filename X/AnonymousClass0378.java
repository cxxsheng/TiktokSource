package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0378, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0378 {
    public static final AnonymousClass0379 LIZIZ = new Object() { // from class: X.0379
    };

    @SerializedName("android")
    public final Map<String, Integer> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0378) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0378) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Integer> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PizzaPopViewPriorityModel(androidPriority=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0378() {
        this(null);
    }

    public AnonymousClass0378(Map<String, Integer> map) {
        this.LIZ = map;
    }

    public final Integer LIZ(String triggerIdentifyValue) {
        Intrinsics.checkNotNullParameter(triggerIdentifyValue, "triggerIdentifyValue");
        Map<String, Integer> map = this.LIZ;
        if (map != null) {
            return map.get(triggerIdentifyValue);
        }
        return null;
    }
}
