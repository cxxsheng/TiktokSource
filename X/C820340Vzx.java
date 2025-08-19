package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vzx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820340Vzx {

    @SerializedName("button_type")
    public final int LIZ;

    @SerializedName("open")
    public final boolean LIZIZ;

    @SerializedName("protect_days")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C820340Vzx) {
            return CheckNpe.checkEqual(((C820340Vzx) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrivacyOneKeyGuardModel$ShieldButtonDataItem:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ && this.LIZJ <= 0) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.LIZIZ && this.LIZJ > 0) {
            return true;
        }
        return false;
    }

    public final String LJFF() {
        if (LIZLLL()) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (LJ()) {
            return String.valueOf(this.LIZJ);
        }
        return "0";
    }

    public C820340Vzx(int i, boolean z, int i2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
    }
}
