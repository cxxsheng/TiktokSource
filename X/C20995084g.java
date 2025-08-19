package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20995084g {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("action")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20995084g) {
            return CheckNpe.checkEqual(((C20995084g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogMethod$Result:%s,%s", LIZ());
    }

    public C20995084g(int i, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = i;
        this.LIZIZ = action;
    }
}
