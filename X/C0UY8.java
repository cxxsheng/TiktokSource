package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UY8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UY8 {

    @SerializedName("interaction_type")
    public final int LIZ;

    @SerializedName("elements")
    public final List<C1902530zV2> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UY8)) {
            return false;
        }
        C0UY8 c0uy8 = (C0UY8) obj;
        return this.LIZ == c0uy8.LIZ && Intrinsics.areEqual(this.LIZIZ, c0uy8.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<C1902530zV2> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractionContent(type=");
        sb.append(this.LIZ);
        sb.append(", elements=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1902530zV2> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C0UY8() {
        this(0, null);
    }

    public C0UY8(int i, List<C1902530zV2> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
