package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ur6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724010ur6 {

    @SerializedName("jump_type")
    public Integer LIZ;

    @SerializedName("schema_type")
    public Integer LIZIZ;

    @SerializedName("jump_schema")
    public String LIZJ;

    @SerializedName("ext")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        int iIntValue;
        int iIntValue2;
        int iHashCode;
        Integer num = this.LIZ;
        int iHashCode2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue * 31;
        Integer num2 = this.LIZIZ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i2 = (i + iIntValue2) * 31;
        String str = this.LIZJ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = (i2 + iHashCode) * 31;
        String str2 = this.LIZLLL;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i3 + iHashCode2;
    }

    public final boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj != null && !(obj instanceof C1724010ur6)) {
            return false;
        }
        C1724010ur6 c1724010ur6 = (C1724010ur6) obj;
        String str2 = null;
        if (c1724010ur6 != null) {
            num = c1724010ur6.LIZ;
        } else {
            num = null;
        }
        if (Intrinsics.areEqual(num, this.LIZ)) {
            if (c1724010ur6 != null) {
                num2 = c1724010ur6.LIZIZ;
            } else {
                num2 = null;
            }
            if (Intrinsics.areEqual(num2, this.LIZIZ)) {
                if (c1724010ur6 != null) {
                    str = c1724010ur6.LIZJ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, this.LIZJ)) {
                    if (c1724010ur6 != null) {
                        str2 = c1724010ur6.LIZLLL;
                    }
                    if (Intrinsics.areEqual(str2, this.LIZLLL)) {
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
}
