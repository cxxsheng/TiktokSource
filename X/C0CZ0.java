package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZ0, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZ0 {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZ0)) {
            return false;
        }
        C0CZ0 c0cz0 = (C0CZ0) obj;
        return Intrinsics.areEqual(this.LIZ, c0cz0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cz0.LIZIZ) && this.LIZJ == c0cz0.LIZJ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonOpenImagePreviewData(images=");
        sb.append(this.LIZ);
        sb.append(", descriptionList=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZ0() {
        this(null, null, 0);
    }

    public C0CZ0(List<String> list, List<String> list2, int i) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = i;
    }
}
