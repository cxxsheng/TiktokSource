package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0az3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960140az3 {

    @SerializedName("sample")
    public final int LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960140az3) {
            return CheckNpe.checkEqual(((C960140az3) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserTokenChaseSettings:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C960140az3() {
        this(10, false);
    }

    public C960140az3(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
