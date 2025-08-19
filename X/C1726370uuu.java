package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726370uuu {

    @SerializedName("audit_status")
    public Integer LIZ;

    @SerializedName("audit_msg")
    public String LIZIZ;

    @SerializedName("audit_detail")
    public String LIZJ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        int iIntValue;
        int iHashCode;
        Integer num = this.LIZ;
        int iHashCode2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i2 + iHashCode2;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj != null && !(obj instanceof C1726370uuu)) {
            return false;
        }
        C1726370uuu c1726370uuu = (C1726370uuu) obj;
        if (c1726370uuu != null) {
            num = c1726370uuu.LIZ;
        } else {
            num = null;
        }
        return Intrinsics.areEqual(num, this.LIZ);
    }
}
