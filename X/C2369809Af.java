package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09Af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2369809Af {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("digg_count")
    public final int LIZIZ;

    @SerializedName("comment_count")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2369809Af) {
            return CheckNpe.checkEqual(((C2369809Af) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QualityCheckConfig:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C2369809Af() {
        this(false, 1000, LivePhotoEditExperiments.DEFAULT);
    }

    public C2369809Af(boolean z) {
        this(z, 1000, LivePhotoEditExperiments.DEFAULT);
    }

    public C2369809Af(boolean z, int i) {
        this(z, i, LivePhotoEditExperiments.DEFAULT);
    }

    public C2369809Af(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
