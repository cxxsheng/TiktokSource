package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0397, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0397 {

    @SerializedName("avoid_scopes")
    public final List<List<C1790020wZZ>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0397) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0397) obj).LIZ);
    }

    public final int hashCode() {
        List<List<C1790020wZZ>> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvoidScopes(scopesList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<C1790020wZZ>> LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0397() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0397(List<? extends List<C1790020wZZ>> list) {
        this.LIZ = list;
    }
}
