package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ua6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778830Ua6 {
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778830Ua6)) {
            return false;
        }
        C778830Ua6 c778830Ua6 = (C778830Ua6) obj;
        return Intrinsics.areEqual(this.LIZ, c778830Ua6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778830Ua6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c778830Ua6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c778830Ua6.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedVoipShareProfileDialogParam(userId=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", userType=");
        sb.append(this.LIZJ);
        sb.append(", needDim=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C778830Ua6() {
        this(-1L, "", "", Boolean.FALSE);
    }

    public C778830Ua6(Long l, String str, String str2, Boolean bool) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool;
    }
}
