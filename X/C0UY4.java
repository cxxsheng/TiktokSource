package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UY4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UY4 {

    @SerializedName("style")
    public int LIZ;

    @SerializedName("enable_dpp")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UY4) {
            return CheckNpe.checkEqual(((C0UY4) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DailyWeeklyAndRecommendGuideTagShowConfigModel:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C0UY4() {
        this(0, false);
    }

    public C0UY4(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
