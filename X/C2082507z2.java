package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07z2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2082507z2 {

    @SerializedName("left_count")
    public final int LIZ;

    @SerializedName("right_count")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2082507z2) {
            return CheckNpe.checkEqual(((C2082507z2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OneClickFilmPreloadConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C2082507z2() {
        this(5, 5);
    }

    public C2082507z2(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
