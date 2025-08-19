package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Si2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732790Si2 {

    @SerializedName("ratio")
    public final float LIZ;

    @SerializedName("max_width")
    public final float LIZIZ;

    @SerializedName("max_height")
    public final float LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C732790Si2) {
            return CheckNpe.checkEqual(((C732790Si2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfoStickerSizeConfig$Config:%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZJ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZ;
    }

    public C732790Si2() {
        this(0.5625f, 0.4f, 0.8888889f);
    }

    public C732790Si2(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
