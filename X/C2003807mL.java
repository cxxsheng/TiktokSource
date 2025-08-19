package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.07mL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003807mL {

    @SerializedName("app_info_not_allow_field_list")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2003807mL() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RifleBridgeSettings:%s", this.LIZ);
    }

    public C2003807mL(List<String> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2003807mL)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2003807mL) obj).LIZ}, new Object[]{this.LIZ});
    }
}
