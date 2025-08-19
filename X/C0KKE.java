package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KKE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KKE {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("max_count")
    public final int LIZIZ;

    @SerializedName("save_interval")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0KKE) {
            return CheckNpe.checkEqual(((C0KKE) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContinuePlayLocalCacheExp$Config:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C0KKE() {
        this(0, 128, 5000);
    }

    public C0KKE(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
