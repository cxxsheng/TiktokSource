package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0274, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0274 {

    @SerializedName("mappings")
    public final List<C0IPF> LIZ;

    @SerializedName("white_list")
    public final Set<Long> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0274)) {
            return false;
        }
        AnonymousClass0274 anonymousClass0274 = (AnonymousClass0274) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0274.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0274.LIZIZ);
    }

    public final int hashCode() {
        List<C0IPF> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Set<Long> set = this.LIZIZ;
        return iHashCode + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CrosstalkWhiteList(mappings=");
        sb.append(this.LIZ);
        sb.append(", whiteList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0IPF> LIZ() {
        return this.LIZ;
    }

    public final Set<Long> LIZIZ() {
        return this.LIZIZ;
    }

    public AnonymousClass0274() {
        this(null, null);
    }

    public AnonymousClass0274(List<C0IPF> list, Set<Long> set) {
        this.LIZ = list;
        this.LIZIZ = set;
    }
}
