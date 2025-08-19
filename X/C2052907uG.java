package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2052907uG {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("time_frequency")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2052907uG) {
            return CheckNpe.checkEqual(((C2052907uG) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyByteSyncRefreshConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C2052907uG() {
        this(0, LivePhotoEditExperiments.DEFAULT);
    }

    public C2052907uG(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
