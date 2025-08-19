package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C382701Ty {

    @SerializedName("status")
    public final int LIZ;

    @SerializedName("target")
    public final String LIZIZ;

    @SerializedName("token")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C382701Ty) {
            return CheckNpe.checkEqual(((C382701Ty) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TokenData:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C382701Ty(int i, String target, String token) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = i;
        this.LIZIZ = target;
        this.LIZJ = token;
    }
}
