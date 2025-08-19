package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12nO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19903512nO {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("after_first_frame_init")
    public final boolean LIZIZ;

    @SerializedName("opt_story_pic")
    public final boolean LIZJ;

    @SerializedName("opt_scroll_stop_gif")
    public final boolean LIZLLL;

    @SerializedName("opt_other")
    public final boolean LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19903512nO) {
            return CheckNpe.checkEqual(((C19903512nO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImAbChatRoomScrollOptimizeV1Config:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public C19903512nO() {
        this(false, false, false, false, false);
    }

    public C19903512nO(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
