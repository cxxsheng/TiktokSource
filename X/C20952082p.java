package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.082p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20952082p {

    @SerializedName("uri")
    public String LIZ;

    @SerializedName("url")
    public String LIZIZ;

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
        String str;
        if (obj != null && !(obj instanceof C20952082p)) {
            return false;
        }
        String str2 = this.LIZ;
        C20952082p c20952082p = (C20952082p) obj;
        String str3 = null;
        if (c20952082p != null) {
            str = c20952082p.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            String str4 = this.LIZIZ;
            if (c20952082p != null) {
                str3 = c20952082p.LIZIZ;
            }
            if (Intrinsics.areEqual(str4, str3)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
