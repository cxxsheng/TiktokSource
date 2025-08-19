package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471140ISv {

    @SerializedName("min_cache")
    public final int LIZ;

    @SerializedName("max_cache")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471140ISv) {
            return CheckNpe.checkEqual(((C471140ISv) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EmojiCacheConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C471140ISv() {
        this(10, 30);
    }

    public C471140ISv(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
