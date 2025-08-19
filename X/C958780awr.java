package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958780awr {

    @SerializedName("impression_day_interval")
    public final int LIZ;

    @SerializedName("maximum_impression_days_without_interaction")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958780awr) {
            return CheckNpe.checkEqual(((C958780awr) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileAddFriendsDotConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C958780awr() {
        this(3, 99999);
    }

    public C958780awr(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
