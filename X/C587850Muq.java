package X;

import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Muq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587850Muq {
    public final String LIZ;
    public final String LIZIZ;
    public final ResourceFrom LIZJ;
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C587850Muq)) {
            return false;
        }
        C587850Muq c587850Muq = (C587850Muq) obj;
        return Intrinsics.areEqual(this.LIZ, c587850Muq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c587850Muq.LIZIZ) && this.LIZJ == c587850Muq.LIZJ && Intrinsics.areEqual(this.LIZLLL, c587850Muq.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ResourceFrom resourceFrom = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (resourceFrom == null ? 0 : resourceFrom.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridConfigLoadResult(url=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(", version=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C587850Muq(String str, String str2, ResourceFrom resourceFrom, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = resourceFrom;
        this.LIZLLL = l;
    }
}
