package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727120uw7 {

    @SerializedName("fps")
    public final int LIZ;

    @SerializedName("bitrate")
    public final int LIZIZ;

    @SerializedName("aspect_ratio")
    public final float LIZJ;

    @SerializedName("scroll_time_per_page")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1727120uw7) {
            return CheckNpe.checkEqual(((C1727120uw7) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMMsgPublishConfigSetting$VideoConfig:%s,%s,%s,%s", LIZLLL());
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

    public final int LJ() {
        return this.LIZLLL;
    }

    public C1727120uw7() {
        this(30, 1048576, 1.7777778f, 11000);
    }

    public C1727120uw7(int i, int i2, float f, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = i3;
    }
}
