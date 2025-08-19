package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966060b8b {

    @SerializedName("group")
    public final int LIZ;

    @SerializedName("guide_max_day")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966060b8b) {
            return CheckNpe.checkEqual(((C966060b8b) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenC2RecommendConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C966060b8b() {
        this(0, 3);
    }

    public C966060b8b(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
