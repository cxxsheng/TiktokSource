package X;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087Z, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087Z {

    @SerializedName("t")
    public final int LIZ;

    @SerializedName("v")
    public final JsonElement LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C087Z) {
            return CheckNpe.checkEqual(((C087Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoConstantItem:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final JsonElement LIZJ() {
        return this.LIZIZ;
    }

    public C087Z(int i, JsonElement value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = i;
        this.LIZIZ = value;
    }
}
