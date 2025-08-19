package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858320yLj {

    @SerializedName("last_msg_stamp")
    public final int LIZ;

    @SerializedName("continue_un_read_days")
    public final int LIZIZ;

    @SerializedName("unread_count")
    public final int LIZJ;

    @SerializedName("enable")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1858320yLj) {
            return CheckNpe.checkEqual(((C1858320yLj) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SessionExpireConfig:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C1858320yLj() {
        this(7, 0, 0, false);
    }

    public C1858320yLj(int i, int i2, int i3, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
    }
}
