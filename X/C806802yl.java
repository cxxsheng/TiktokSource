package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C806802yl {

    @SerializedName("index")
    public final int LIZ;

    @SerializedName("miv")
    public final float LIZIZ;

    @SerializedName("max")
    public final float LIZJ;

    @SerializedName("weight")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C806802yl) {
            return CheckNpe.checkEqual(((C806802yl) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentScoreItemConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C806802yl() {
        this(1, 0.0f, 1.0f, 1);
    }

    public C806802yl(int i, float f, float f2, int i2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = i2;
    }
}
