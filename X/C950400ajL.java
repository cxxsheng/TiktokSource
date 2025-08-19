package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950400ajL {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C950400ajL)) {
            return false;
        }
        C950400ajL c950400ajL = (C950400ajL) obj;
        return Intrinsics.areEqual(this.LIZ, c950400ajL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c950400ajL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c950400ajL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c950400ajL.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenLiveNotificationPanel(userId=");
        sb.append(this.LIZ);
        sb.append(", secUserId=");
        sb.append(this.LIZIZ);
        sb.append(", userName=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C950400ajL(String str, String str2, String str3, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
    }
}
