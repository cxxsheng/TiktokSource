package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01r2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C504101r2 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("sub_title")
    public String LIZIZ;

    @SerializedName("schema")
    public String LIZJ;

    @SerializedName("icon_url")
    public String LIZLLL;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.LIZ;
        int iHashCode4 = 0;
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
        }
        return i3 + iHashCode4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504101r2)) {
            return false;
        }
        C504101r2 c504101r2 = (C504101r2) obj;
        if (Intrinsics.areEqual(this.LIZ, c504101r2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504101r2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c504101r2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c504101r2.LIZLLL)) {
            return true;
        }
        return false;
    }
}
