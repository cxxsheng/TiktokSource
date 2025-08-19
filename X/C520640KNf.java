package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520640KNf {

    @SerializedName("disable_prefetch")
    public final int LIZ;

    @SerializedName("token_valid_buffer")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C520640KNf) {
            return CheckNpe.checkEqual(((C520640KNf) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCommentTokenPrefetchConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C520640KNf() {
        this(0, 10);
    }

    public C520640KNf(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
