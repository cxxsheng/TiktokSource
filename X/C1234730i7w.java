package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234730i7w {

    @SerializedName("cache_size")
    public final int LIZ;

    @SerializedName("valid_cache_size")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1234730i7w) {
            return CheckNpe.checkEqual(((C1234730i7w) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMStreakCacheSizeSettings$Config:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1234730i7w() {
        this(300, 100);
    }

    public C1234730i7w(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
