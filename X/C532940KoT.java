package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KoT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532940KoT {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("upload_timeout")
    public final long LIZIZ;

    @SerializedName("download_timeout")
    public final long LIZJ;

    @SerializedName("im_share_timeout")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C532940KoT) {
            return CheckNpe.checkEqual(((C532940KoT) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectUGCConfig:%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public C532940KoT() {
        this(false, 30000L, 5000L, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C532940KoT(boolean z, long j, long j2, long j3) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
