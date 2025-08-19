package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389880FAh {
    public final String LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final List<C389890FAi> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389880FAh)) {
            return false;
        }
        C389880FAh c389880FAh = (C389880FAh) obj;
        return Intrinsics.areEqual(this.LIZ, c389880FAh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c389880FAh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c389880FAh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c389880FAh.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<C389890FAi> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceAccountChangeInfoStub(id=");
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

    public C389880FAh(String str, Boolean bool, Boolean bool2, List<C389890FAi> list) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = list;
    }
}
