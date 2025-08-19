package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1038903v6 {

    @SerializedName("toast")
    public final Map<String, String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1038903v6) && Intrinsics.areEqual(this.LIZ, ((C1038903v6) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupAiPetElfTextConfig(toast=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public C1038903v6() {
        this(null);
    }

    public C1038903v6(Map<String, String> map) {
        this.LIZ = map;
    }
}
