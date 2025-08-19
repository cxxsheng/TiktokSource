package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212603181u {
    public final String LIZ;
    public final List<C1708310uRm> LIZIZ;
    public final String LIZJ;

    public C212603181u() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C212603181u)) {
            return false;
        }
        C212603181u c212603181u = (C212603181u) obj;
        return Intrinsics.areEqual(this.LIZ, c212603181u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c212603181u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c212603181u.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetSugList(title=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(", bottomText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C212603181u(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = null;
        this.LIZIZ = list;
        this.LIZJ = null;
    }
}
