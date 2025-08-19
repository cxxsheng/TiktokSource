package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ngb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448420ngb {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("preview_polling_internal")
    public final long LIZIZ;

    @SerializedName("sub_device_ping_internal")
    public final long LIZJ;

    @SerializedName("help_url")
    public final String LIZLLL;

    @SerializedName("sub_broadcast_enable")
    public final boolean LJ;

    @SerializedName("interact_tools_enable")
    public final boolean LJFF;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public C1448420ngb() {
        this(false, 5000L, 5000L, null, true, false);
    }

    public C1448420ngb(boolean z, long j, long j2, String str, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
