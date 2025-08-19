package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2594809zT {

    @SerializedName("index")
    public final int LIZ;

    @SerializedName("gift_name")
    public final String LIZIZ;

    @SerializedName("icon")
    public final String LIZJ;

    @SerializedName("value")
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2594809zT) {
            return CheckNpe.checkEqual(((C2594809zT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Gift:%s,%s,%s,%s", LIZ());
    }

    public C2594809zT() {
        this(0, "", "", 0);
    }

    public C2594809zT(int i, String giftName, String icon, int i2) {
        Intrinsics.checkNotNullParameter(giftName, "giftName");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.LIZ = i;
        this.LIZIZ = giftName;
        this.LIZJ = icon;
        this.LIZLLL = i2;
    }
}
