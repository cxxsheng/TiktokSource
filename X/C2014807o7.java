package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07o7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2014807o7 {

    @SerializedName("base_dpi")
    public final int LIZ;

    @SerializedName("radius_scale")
    public final float LIZIZ;

    @SerializedName("offset_y_scale")
    public final float LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2014807o7) {
            return CheckNpe.checkEqual(((C2014807o7) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CertFaceCycleUiUnionConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public C2014807o7() {
        this(0, 0.0f, 0.0f);
    }

    public C2014807o7(int i, float f, float f2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
