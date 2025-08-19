package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b72, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965090b72 {

    @SerializedName("features")
    public long LIZ;

    @SerializedName("disable_toast")
    public String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C965090b72) {
            return CheckNpe.checkEqual(((C965090b72) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Feature:%s,%s", LIZ());
    }

    public C965090b72(long j, String disable_toast) {
        Intrinsics.checkNotNullParameter(disable_toast, "disable_toast");
        this.LIZ = j;
        this.LIZIZ = disable_toast;
    }
}
