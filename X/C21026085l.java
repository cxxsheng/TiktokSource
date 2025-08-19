package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.085l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21026085l {

    @SerializedName("cash_status")
    public final C21025085k LIZ;

    public final C21025085k LIZ() {
        return this.LIZ;
    }

    public C21026085l() {
        this(new C21025085k(0, ""));
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShortcutProfitData:%s", this.LIZ);
    }

    public C21026085l(C21025085k cashStatus) {
        Intrinsics.checkNotNullParameter(cashStatus, "cashStatus");
        this.LIZ = cashStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21026085l)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21026085l) obj).LIZ}, new Object[]{this.LIZ});
    }
}
