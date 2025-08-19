package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919420zwH {

    @SerializedName("skeleton-number")
    public int LIZ;

    @SerializedName("preload-buffer-count")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919420zwH) {
            return CheckNpe.checkEqual(((C1919420zwH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StyleConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1919420zwH() {
        this(6, 4);
    }

    public C1919420zwH(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
