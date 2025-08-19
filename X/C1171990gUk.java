package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171990gUk {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("refresh_count")
    public final int LIZIZ;

    @SerializedName("loadmore_count")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1171990gUk) {
            return CheckNpe.checkEqual(((C1171990gUk) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchLoadMoreForceCountAB$Config:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1171990gUk() {
        this(0, 8, 10);
    }

    public C1171990gUk(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
