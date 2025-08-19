package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C416801cx {

    @SerializedName("bubble")
    public final List<C615890Nyy> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C416801cx) && Intrinsics.areEqual(this.LIZ, ((C416801cx) obj).LIZ);
    }

    public final int hashCode() {
        List<C615890Nyy> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHeaderBubbleDTO(bubbleList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C615890Nyy> LIZ() {
        return this.LIZ;
    }

    public C416801cx() {
        this(null);
    }

    public C416801cx(List<C615890Nyy> list) {
        this.LIZ = list;
    }
}
