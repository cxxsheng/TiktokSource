package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1437405dB {

    @SerializedName("back_ground")
    public String LIZ;

    @SerializedName("main_title")
    public String LIZIZ;

    @SerializedName("sub_title")
    public String LIZJ;

    @SerializedName("jump_schema")
    public String LIZLLL;

    @SerializedName("banner_id")
    public String LJ;

    @SerializedName("new_back_ground_light")
    public String LJFF;

    @SerializedName("new_back_ground_dark")
    public String LJI;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.LIZ;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.LIZLLL;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str5 = this.LJ;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        }
        return i4 + iHashCode5;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return super.equals(obj);
        }
        if (obj instanceof C1437405dB) {
            return Intrinsics.areEqual(((C1437405dB) obj).LJ, this.LJ);
        }
        return false;
    }
}
