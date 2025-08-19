package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0voE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760670voE {

    @SerializedName("search_enable")
    public final int LIZ;

    @SerializedName("search_user_enable")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1760670voE) {
            return CheckNpe.checkEqual(((C1760670voE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrFeedShareSearchConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1760670voE() {
        this(1, 1);
    }

    public C1760670voE(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
