package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ceH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024140ceH {

    @SerializedName("tolerate_display_feed_limit")
    public final int LIZ;

    @SerializedName("common_display_feed_limit_android")
    public final int LIZIZ;

    @SerializedName("cache_feed_limit_android")
    public final int LIZJ;

    @SerializedName("tolerate_cache_feed_limit_android")
    public final int LIZLLL;

    @SerializedName("cache_expire_threshold")
    public final int LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1024140ceH) {
            return CheckNpe.checkEqual(((C1024140ceH) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarPreloadCacheSettings$PreloadCacheSettings:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public C1024140ceH() {
        this(6, 1, 1, 6, 999999);
    }

    public C1024140ceH(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
