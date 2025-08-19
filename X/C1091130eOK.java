package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0eOK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091130eOK {

    @SerializedName("lpp_fold_height")
    public final float LIZ;

    @SerializedName("lpp_expand_height")
    public final float LIZIZ;

    @SerializedName("lpp_min_expand_height")
    public final float LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1091130eOK) {
            return CheckNpe.checkEqual(((C1091130eOK) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPPNewStyleHeightConfig$Config:%s,%s,%s", LIZLLL());
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public C1091130eOK() {
        this(0.3f, 0.66f, 0.4f);
    }

    public C1091130eOK(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
