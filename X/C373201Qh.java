package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C373201Qh {

    @SerializedName("applog_enable_ticket_guard")
    public final boolean LIZ;

    @SerializedName("applog_set_ticket_timeout")
    public final int LIZIZ;

    @SerializedName("applog_enable_event")
    public final boolean LIZJ;

    @SerializedName("applog_enable_miid")
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C373201Qh) {
            return CheckNpe.checkEqual(((C373201Qh) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnableAppLogTicketConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C373201Qh() {
        this(false, 100, true, true);
    }

    public C373201Qh(boolean z, int i, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
