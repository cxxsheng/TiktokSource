package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Hzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463540Hzp {

    @SerializedName("donation_type")
    public final int LIZ;

    @SerializedName("success_count")
    public final int LIZIZ;

    @SerializedName("fail_count")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C463540Hzp) {
            return CheckNpe.checkEqual(((C463540Hzp) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemResult:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C463540Hzp(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
