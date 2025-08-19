package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.07yI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2077907yI {

    @SerializedName("high_priority_channels")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2077907yI() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RifleGeckoSettings:%s", this.LIZ);
    }

    public C2077907yI(List<String> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2077907yI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2077907yI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
