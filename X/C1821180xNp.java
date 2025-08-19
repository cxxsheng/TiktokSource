package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821180xNp {

    @SerializedName("enable_rtc_connection_lost_hang_up")
    public boolean LIZ;

    @SerializedName("enable_im_cmd_ring_pre_join_room")
    public boolean LIZIZ;

    @SerializedName("voip_call_wired_headset_use_communication_mode")
    public boolean LIZJ;

    @SerializedName("enable_use_new_rtc_engine")
    public boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1821180xNp) {
            return CheckNpe.checkEqual(((C1821180xNp) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrtcAndroidRTCConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public C1821180xNp() {
        this(false, true, false, true);
    }

    public C1821180xNp(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
