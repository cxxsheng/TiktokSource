package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316910kGU {

    @SerializedName("remind_to_sleep_time")
    public final int LIZ;

    @SerializedName("remind_to_rest")
    public final int LIZIZ;

    @SerializedName("addict_remind_state")
    public final int LIZJ;

    @SerializedName("delay_remind_sleep_time")
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1316910kGU) {
            return CheckNpe.checkEqual(((C1316910kGU) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeManageInfo:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C1316910kGU() {
        this(0, 0, 0, 0);
    }

    public C1316910kGU(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
