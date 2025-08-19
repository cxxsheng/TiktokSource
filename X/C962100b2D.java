package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962100b2D {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("count")
    public final int LIZIZ;

    @SerializedName("support_type")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962100b2D) {
            return CheckNpe.checkEqual(((C962100b2D) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrefetchDataPrerenderConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C962100b2D() {
        this(0, 0, 0);
    }

    public C962100b2D(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
