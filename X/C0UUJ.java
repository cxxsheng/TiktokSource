package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUJ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUJ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public C0UUJ() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUJ)) {
            return false;
        }
        C0UUJ c0uuj = (C0UUJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0uuj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uuj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uuj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uuj.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReflowDoneRequestParams(inviteToken=");
        sb.append(this.LIZ);
        sb.append(", inviteFrom=");
        sb.append(this.LIZIZ);
        sb.append(", inviteBizParams=");
        sb.append(this.LIZJ);
        sb.append(", requireActId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UUJ(String str, String str2, String str3, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = null;
    }
}
