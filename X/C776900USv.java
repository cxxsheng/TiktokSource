package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776900USv {

    @SerializedName("start_sec")
    public final int LIZ;

    @SerializedName("end_sec")
    public final int LIZIZ;

    @SerializedName("gold_rate")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776900USv) {
            return CheckNpe.checkEqual(((C776900USv) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnhanceVideoGoldRate:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C776900USv() {
        this(0, 0, 0);
    }

    public C776900USv(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
