package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0B4O, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B4O {

    @SerializedName("no_notice")
    public boolean LIZ;

    @SerializedName("notice_time")
    public int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0B4O) {
            return CheckNpe.checkEqual(((C0B4O) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorGroupPurchaseCache:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C0B4O() {
        this(false, 0);
    }

    public final void LIZLLL(boolean z) {
        this.LIZ = z;
    }

    public final void LJ(int i) {
        this.LIZIZ = i;
    }

    public C0B4O(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
