package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TE, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TE {

    @SerializedName("operate")
    public final String LIZ;

    @SerializedName("value_type")
    public final String LIZIZ;

    @SerializedName("value")
    public final Object LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03TE) {
            return CheckNpe.checkEqual(((C03TE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobOperation:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Object LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C03TE(int i) {
        this("or", "instant", Integer.valueOf(i));
    }

    public C03TE(String operate, String valueType, Object value) {
        Intrinsics.checkNotNullParameter(operate, "operate");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = operate;
        this.LIZIZ = valueType;
        this.LIZJ = value;
    }
}
