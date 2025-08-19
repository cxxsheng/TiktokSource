package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UYQ {

    @SerializedName("reply_type")
    public Integer LIZ;

    @SerializedName("image")
    public C20952082p LIZIZ;

    @SerializedName("text")
    public C0UND LIZJ;

    @SerializedName("group_invite_card")
    public C0UYP LIZLLL;

    @SerializedName("item")
    public C0UYR LJ;

    public final int hashCode() {
        int iIntValue;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        Integer num = this.LIZ;
        int iHashCode4 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue * 31;
        C20952082p c20952082p = this.LIZIZ;
        if (c20952082p != null) {
            iHashCode = c20952082p.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        C0UND c0und = this.LIZJ;
        if (c0und != null) {
            iHashCode2 = c0und.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        C0UYP c0uyp = this.LIZLLL;
        if (c0uyp != null) {
            iHashCode3 = c0uyp.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 31;
        C0UYR c0uyr = this.LJ;
        if (c0uyr != null) {
            iHashCode4 = c0uyr.hashCode();
        }
        return i4 + iHashCode4;
    }

    public final boolean equals(Object obj) {
        Integer num;
        C0UYR c0uyr;
        C20952082p c20952082p;
        C0UND c0und;
        if (obj != null && !(obj instanceof C0UYQ)) {
            return false;
        }
        Integer num2 = this.LIZ;
        C0UYQ c0uyq = (C0UYQ) obj;
        C0UYP c0uyp = null;
        if (c0uyq != null) {
            num = c0uyq.LIZ;
        } else {
            num = null;
        }
        if (Intrinsics.areEqual(num2, num)) {
            C0UYR c0uyr2 = this.LJ;
            if (c0uyq != null) {
                c0uyr = c0uyq.LJ;
            } else {
                c0uyr = null;
            }
            if (Intrinsics.areEqual(c0uyr2, c0uyr)) {
                C20952082p c20952082p2 = this.LIZIZ;
                if (c0uyq != null) {
                    c20952082p = c0uyq.LIZIZ;
                } else {
                    c20952082p = null;
                }
                if (Intrinsics.areEqual(c20952082p2, c20952082p)) {
                    C0UND c0und2 = this.LIZJ;
                    if (c0uyq != null) {
                        c0und = c0uyq.LIZJ;
                    } else {
                        c0und = null;
                    }
                    if (Intrinsics.areEqual(c0und2, c0und)) {
                        C0UYP c0uyp2 = this.LIZLLL;
                        if (c0uyq != null) {
                            c0uyp = c0uyq.LIZLLL;
                        }
                        if (Intrinsics.areEqual(c0uyp2, c0uyp)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
