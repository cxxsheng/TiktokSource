package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2006507mm {

    @SerializedName("mute_aweme_inner_push_delay_time")
    public final int LIZ;

    @SerializedName("cancel_mute_aweme_target_volume")
    public final float LIZIZ;

    @SerializedName("mute_aweme_inner_push_observe_time")
    public final int LIZJ;

    @SerializedName("mute_aweme_inner_push_volume_percent")
    public final float LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2006507mm) {
            return CheckNpe.checkEqual(((C2006507mm) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MuteOpenDouyinConfigs:%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C2006507mm() {
        this(5, 0.1f, 10, 0.2f);
    }

    public C2006507mm(int i, float f, int i2, float f2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = i2;
        this.LIZLLL = f2;
    }
}
