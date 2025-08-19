package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0vdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754170vdk {

    @SerializedName("secuids_limit")
    public int LIZ;

    @SerializedName("force_reload_after_relation_change")
    public boolean LIZIZ;

    @SerializedName("enabled")
    public boolean LIZJ;

    @SerializedName("refresh_interval")
    public int LIZLLL;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C1754170vdk() {
        this(1000, true, true, 86400);
    }

    public C1754170vdk(int i, boolean z, boolean z2, int i2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i2;
    }
}
