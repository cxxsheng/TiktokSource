package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776350UQs {

    @SerializedName("priority")
    public final int LIZ;

    @SerializedName("requestParams")
    public final Map<String, Object> LIZIZ;

    @SerializedName("transactionId")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776350UQs) {
            return CheckNpe.checkEqual(((C776350UQs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ParamsControlValue:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C776350UQs(int i, Map<String, ? extends Object> requestParams, String transactionId) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        this.LIZ = i;
        this.LIZIZ = requestParams;
        this.LIZJ = transactionId;
    }
}
