package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19905212nf {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("max_heat_num")
    public final int LIZIZ;

    @SerializedName("pre_heat_num")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19905212nf) {
            return CheckNpe.checkEqual(((C19905212nf) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMPicUploadPreHeatExp$IMPicUploadPreHeatConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C19905212nf() {
        this(false, 10, 4);
    }

    public C19905212nf(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
