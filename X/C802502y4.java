package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02y4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C802502y4 {

    @SerializedName("hasFailed")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C802502y4) {
            return CheckNpe.checkEqual(((C802502y4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendEndInfo:%s", LIZ());
    }

    public C802502y4() {
        this(false);
    }

    public C802502y4(boolean z) {
        this.LIZ = z;
    }
}
