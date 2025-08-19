package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPA {

    @SerializedName("client_asr_priority")
    public final int LIZ;

    @SerializedName("client_ocr_priority")
    public final int LIZIZ;

    @SerializedName("client_erotic_priority")
    public final int LIZJ;

    @SerializedName("client_qrCodeScan_priority")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPA) {
            return CheckNpe.checkEqual(((C0UPA) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ModelUsePriority:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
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

    public C0UPA(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
