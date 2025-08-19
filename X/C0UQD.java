package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQD {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("need_high_confidence")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQD) {
            return CheckNpe.checkEqual(((C0UQD) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMIncentiveChatEnableChatEntrance$EntranceConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C0UQD() {
        this(true, true);
    }

    public C0UQD(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
