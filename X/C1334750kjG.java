package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334750kjG {

    @SerializedName("trend_detail_cache_expire_time")
    public final float LIZ;

    @SerializedName("trend_aweme_cache_expire_time")
    public final float LIZIZ;

    @SerializedName("trend_aweme_request_count_each_time")
    public final int LIZJ;

    @SerializedName("trend_aweme_cover_shrink")
    public final boolean LIZLLL;

    @SerializedName("trend_click_entrance_preload")
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1334750kjG) {
            return CheckNpe.checkEqual(((C1334750kjG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsDetailPerformance:%s,%s,%s,%s,%s", LIZ());
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final float LJFF() {
        return this.LIZ;
    }

    public C1334750kjG() {
        this(15.0f, 15.0f, 12, false, false);
    }

    public C1334750kjG(float f, float f2, int i, boolean z, boolean z2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
