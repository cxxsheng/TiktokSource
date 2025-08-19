package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0344, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0344 {

    @SerializedName("items")
    public final List<C1016800cSR> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0344) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0344) obj).LIZ);
    }

    public final int hashCode() {
        List<C1016800cSR> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichText(richTextItems=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1016800cSR> LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0344() {
        this(null);
    }

    public AnonymousClass0344(List<C1016800cSR> list) {
        this.LIZ = list;
    }
}
