package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vG6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739510vG6 {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        C1739510vG6 c1739510vG6;
        String str;
        String str2;
        if (obj == null || !(obj instanceof C1739510vG6) || (str = (c1739510vG6 = (C1739510vG6) obj).LIZ) == null || str.length() == 0 || (str2 = c1739510vG6.LIZIZ) == null || str2.length() == 0 || this.LIZJ <= 0) {
            return false;
        }
        return Intrinsics.areEqual(c1739510vG6.LIZ, this.LIZ);
    }
}
