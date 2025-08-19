package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675440tal {

    @SerializedName("enable_guidance")
    public final int LIZ;

    @SerializedName("text_plan")
    public final String LIZIZ;

    @SerializedName("every_day_count")
    public final int LIZJ;

    @SerializedName("enabel_same_music")
    public final int LIZLLL;

    @SerializedName("enter_to_music_detail")
    public final int LJ;

    @SerializedName("play_threshold")
    public final int LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1675440tal) {
            return CheckNpe.checkEqual(((C1675440tal) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicCoverAboutFriendsConfig:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public C1675440tal() {
        this(0, "使用音乐", 0, 0, 1, 0);
    }

    public C1675440tal(int i, String textPlan, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(textPlan, "textPlan");
        this.LIZ = i;
        this.LIZIZ = textPlan;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
    }
}
