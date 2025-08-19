package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961750b1e {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("create_count")
    public final int LIZIZ;

    @SerializedName("enable_always_preload_in_page")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961750b1e) {
            return CheckNpe.checkEqual(((C961750b1e) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2ViewPreloadExp$Config:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C961750b1e() {
        this(0, 0, 0);
    }

    public C961750b1e(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
