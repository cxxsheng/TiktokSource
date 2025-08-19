package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QUA {
    public final String LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QUA)) {
            return false;
        }
        C0QUA c0qua = (C0QUA) obj;
        return Intrinsics.areEqual(this.LIZ, c0qua.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0qua.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0qua.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0qua.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumSearchActionData(input=");
        sb.append(this.LIZ);
        sb.append(", searchClickMethod=");
        sb.append(this.LIZIZ);
        sb.append(", needShowStatus=");
        sb.append(this.LIZJ);
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0QUA(String input, String searchClickMethod, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(searchClickMethod, "searchClickMethod");
        this.LIZ = input;
        this.LIZIZ = searchClickMethod;
        this.LIZJ = bool;
        this.LIZLLL = str;
    }
}
