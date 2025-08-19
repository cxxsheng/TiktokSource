package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Rsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713920Rsh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("mute_bgm_only")
    public final boolean LIZIZ;

    @SerializedName("fix_volume_bar_jump")
    public boolean LIZJ;

    @SerializedName("enable_follow_music")
    public boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C713920Rsh) {
            return CheckNpe.checkEqual(((C713920Rsh) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VolumeAdjustConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C713920Rsh() {
        this(false, false, true, false);
    }

    public C713920Rsh(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
