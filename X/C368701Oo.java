package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C368701Oo {

    @SerializedName("enable_fans_tool_scene")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C368701Oo) {
            return CheckNpe.checkEqual(((C368701Oo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Extra:%s", LIZ());
    }

    public C368701Oo() {
        this(false);
    }

    public C368701Oo(boolean z) {
        this.LIZ = z;
    }
}
