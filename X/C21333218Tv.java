package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18Tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21333218Tv {

    @SerializedName("aweme")
    public final int LIZ;

    @SerializedName("env")
    public final int LIZIZ;

    @SerializedName("before_preload_count")
    public final int LIZJ;

    @SerializedName("after_preload_count")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21333218Tv) {
            return CheckNpe.checkEqual(((C21333218Tv) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RealtimeSplashRequestPreloadConfig:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C21333218Tv() {
        this(0, 0, 1, 1);
    }

    public C21333218Tv(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
