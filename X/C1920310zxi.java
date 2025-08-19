package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920310zxi {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("debug")
    public final int LIZIZ;

    @SerializedName("clip_percent")
    public final float LIZJ;

    @SerializedName("enable_ocr")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920310zxi) {
            return CheckNpe.checkEqual(((C1920310zxi) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedMediaRegionAdaptionConfig:%s,%s,%s,%s", LJ());
    }

    public final float LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C1920310zxi() {
        this(0, 0, 0.08f, false);
    }

    public C1920310zxi(int i, int i2, float f, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = z;
    }
}
