package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20815016Qn {

    @SerializedName("priority")
    public final int LIZ;

    @SerializedName("isClosing")
    public final boolean LIZIZ;

    @SerializedName("shouldIntercept")
    public final boolean LIZJ;

    @SerializedName("transactionId")
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20815016Qn) {
            return CheckNpe.checkEqual(((C20815016Qn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterceptControlValue:%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C20815016Qn(int i, boolean z, boolean z2, String transactionId) {
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = transactionId;
    }
}
