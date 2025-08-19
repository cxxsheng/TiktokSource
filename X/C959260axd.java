package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959260axd {

    @SerializedName("enable_badge_change_verify_result")
    public final boolean LIZ;

    @SerializedName("enable_bubble_change_verify_result")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959260axd) {
            return CheckNpe.checkEqual(((C959260axd) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgLoginVerifyConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C959260axd() {
        this(false, false);
    }

    public C959260axd(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
