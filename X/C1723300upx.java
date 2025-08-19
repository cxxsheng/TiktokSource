package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0upx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723300upx {

    @SerializedName("exit_strategy")
    public final int LIZ;

    @SerializedName("show_position")
    public final int LIZIZ;

    @SerializedName("pre_check_msg_count")
    public final int LIZJ;

    @SerializedName("show_times")
    public final int LIZLLL;

    @SerializedName("hide_sender_avatar")
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1723300upx) {
            return CheckNpe.checkEqual(((C1723300upx) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterChatResponse$MsgStrategy:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1723300upx() {
        this(0, 0, 0, 0, false);
    }

    public C1723300upx(int i, int i2, int i3, int i4, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = z;
    }
}
