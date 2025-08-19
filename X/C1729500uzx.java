package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uzx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729500uzx {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.LIZJ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZIZ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return i2 + iHashCode3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1729500uzx)) {
            return false;
        }
        C1729500uzx c1729500uzx = (C1729500uzx) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1729500uzx.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c1729500uzx.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c1729500uzx.LIZJ)) {
            return false;
        }
        return true;
    }
}
