package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CY, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CY {

    @SerializedName("task_status")
    public final int LIZ;

    @SerializedName("toast")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08CY) {
            return CheckNpe.checkEqual(((C08CY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BargainTaskDoneData:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C08CY(int i, String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = i;
        this.LIZIZ = toast;
    }
}
