package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C647602Xv {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("op")
    public final String LIZIZ;

    @SerializedName("value")
    public final Object LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C647602Xv) {
            return CheckNpe.checkEqual(((C647602Xv) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterExpression:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Object LIZLLL() {
        return this.LIZJ;
    }

    public C647602Xv(String key, String op, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = key;
        this.LIZIZ = op;
        this.LIZJ = value;
    }
}
