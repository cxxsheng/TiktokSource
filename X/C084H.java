package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084H, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084H {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("data")
    public final C08CY LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C084H) {
            return CheckNpe.checkEqual(((C084H) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BargainTaskDone:%s,%s", LIZIZ());
    }

    public final C08CY LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C084H(int i, C08CY data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = i;
        this.LIZIZ = data;
    }
}
