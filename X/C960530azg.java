package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960530azg {

    @SerializedName("enable_hubble_preload")
    public final int LIZ;

    @SerializedName("enable_c2feed_preload")
    public final int LIZIZ;

    @SerializedName("disable_x2c_feed_item")
    public int LIZJ;

    @SerializedName("disable_nita_common_feed")
    public int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960530azg) {
            return CheckNpe.checkEqual(((C960530azg) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HubbleNitaPreloadConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C960530azg() {
        this(1, 1, 1, 1);
    }

    public C960530azg(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
