package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13p5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20168813p5 {

    @SerializedName("check_time_gap_in_seconds")
    public final int LIZ;

    @SerializedName("time_out_gap_in_minutes")
    public final int LIZIZ;

    @SerializedName("max_check_item_count")
    public final int LIZJ;

    @SerializedName("only_normal_video")
    public final int LIZLLL;

    @SerializedName("data_source")
    public final String LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20168813p5) {
            return CheckNpe.checkEqual(((C20168813p5) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendFeedTimeoutExpConfigBean:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public C20168813p5() {
        this(5, 30, 5, 0, "homepage_hot");
    }

    public C20168813p5(int i, int i2, int i3, int i4, String dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = dataSource;
    }
}
