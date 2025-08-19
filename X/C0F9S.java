package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F9S, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F9S {
    public final String LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final List<C389860FAf> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F9S)) {
            return false;
        }
        C0F9S c0f9s = (C0F9S) obj;
        return Intrinsics.areEqual(this.LIZ, c0f9s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0f9s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0f9s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0f9s.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<C389860FAf> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceAccountChangeInfo(id=");
        sb.append(this.LIZ);
        sb.append(", isSubscribe=");
        sb.append(this.LIZIZ);
        sb.append(", isUnDisturb=");
        sb.append(this.LIZJ);
        sb.append(", subcategoryInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0F9S() {
        this("", null, null, null);
    }

    public C0F9S(String str, Boolean bool, Boolean bool2, List<C389860FAf> list) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = list;
    }
}
