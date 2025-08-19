package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961140b0f {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("value")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961140b0f) {
            return CheckNpe.checkEqual(((C961140b0f) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DurationConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C961140b0f() {
        this(0, 1);
    }

    public C961140b0f(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
