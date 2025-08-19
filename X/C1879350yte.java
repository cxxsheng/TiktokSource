package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879350yte {
    public static final C1879350yte LIZJ = new C1879350yte(6, 4);

    @SerializedName("month")
    public final int LIZ;

    @SerializedName("day")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1879350yte) {
            return CheckNpe.checkEqual(((C1879350yte) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DenyDateModel:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1879350yte(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
