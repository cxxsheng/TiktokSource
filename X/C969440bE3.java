package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969440bE3 {

    @SerializedName("max")
    public final int LIZ;

    @SerializedName("counts_per_type")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969440bE3) {
            return CheckNpe.checkEqual(((C969440bE3) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AddictionMaskFetchLimit$Config:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C969440bE3() {
        this(30, 7);
    }

    public C969440bE3(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
