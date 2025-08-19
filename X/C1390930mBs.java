package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390930mBs {

    @SerializedName("bottom_alpha")
    public float LIZ;

    @SerializedName("bottom_height")
    public float LIZIZ;

    @SerializedName("top_alpha")
    public float LIZJ;

    @SerializedName("top_height")
    public float LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1390930mBs) {
            return CheckNpe.checkEqual(((C1390930mBs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullPlayVideoMaskExp$MaskConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public C1390930mBs() {
        this(0.68f, 240.0f, 1.0f, 64.0f);
    }

    public C1390930mBs(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
