package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ohm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630710Ohm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("fix_target_width")
    public final int LIZIZ;

    @SerializedName("fix_target_height")
    public final int LIZJ;

    @SerializedName("max_size")
    public final int LIZLLL;

    @SerializedName("resolution")
    public final String LJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C630710Ohm() {
        this(true, 1080, 1920, 3500000, "uhd_60");
    }

    public C630710Ohm(boolean z, int i, int i2, int i3, String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = resolution;
    }
}
