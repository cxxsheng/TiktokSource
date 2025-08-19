package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961730b1c {

    @SerializedName("soft_ad_duration")
    public final int LIZ;

    @SerializedName("hard_ad_duration")
    public final int LIZIZ;

    @SerializedName("pre_boost")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961730b1c) {
            return CheckNpe.checkEqual(((C961730b1c) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdFeedBoostConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C961730b1c() {
        this(0, 0, false);
    }

    public C961730b1c(int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
