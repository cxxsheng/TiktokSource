package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799140VGj {

    @SerializedName("account_support_google_login")
    public final int LIZ;

    @SerializedName("account_support_email_login")
    public final int LIZIZ;

    @SerializedName("cache_time")
    public final long LIZJ;

    @SerializedName("top_mobile_regions")
    public final List<String> LIZLLL;

    @SerializedName("current_region")
    public final String LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C799140VGj) {
            return CheckNpe.checkEqual(((C799140VGj) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountOverseaLoginStyleModel:%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final List<String> LJFF() {
        return this.LIZLLL;
    }

    public C799140VGj(int i, int i2, long j, List<String> topRegions, String currentRegion) {
        Intrinsics.checkNotNullParameter(topRegions, "topRegions");
        Intrinsics.checkNotNullParameter(currentRegion, "currentRegion");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = topRegions;
        this.LJ = currentRegion;
    }
}
