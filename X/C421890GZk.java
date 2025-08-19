package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421890GZk {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C421890GZk() {
        String str = null;
        this(str, str, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421890GZk)) {
            return false;
        }
        C421890GZk c421890GZk = (C421890GZk) obj;
        return Intrinsics.areEqual(this.LIZ, c421890GZk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c421890GZk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c421890GZk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c421890GZk.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterSocialTextParam(shootWay=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", creationId=");
        sb.append(this.LIZJ);
        sb.append(", isInMainShoot=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C421890GZk(String str, String str2, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) == 0 ? null : "", null);
    }

    public C421890GZk(String shootWay, String enterFrom, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = shootWay;
        this.LIZIZ = enterFrom;
        this.LIZJ = str;
        this.LIZLLL = bool;
    }
}
