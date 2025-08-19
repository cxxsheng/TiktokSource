package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.101h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192206101h {

    @SerializedName("count_limit")
    public final int LIZ;

    @SerializedName("exit_time")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C192206101h) {
            return CheckNpe.checkEqual(((C192206101h) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateDotUnConsumedCoolDownStrategy:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C192206101h() {
        this(3, 604800);
    }

    public final boolean LIZLLL() {
        if (this.LIZ > 0 && this.LIZIZ > 0) {
            return true;
        }
        return false;
    }

    public C192206101h(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
