package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331000CrX {

    @SerializedName("cells")
    public final List<C330960CrT> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C331000CrX) && Intrinsics.areEqual(this.LIZ, ((C331000CrX) obj).LIZ);
    }

    public final int hashCode() {
        List<C330960CrT> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiPreview(cells=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C330960CrT> LIZ() {
        return this.LIZ;
    }

    public C331000CrX() {
        this(null);
    }

    public C331000CrX(List<C330960CrT> list) {
        this.LIZ = list;
    }
}
