package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466870oAM {

    @SerializedName("game_id")
    public final String LIZ;

    @SerializedName("channel")
    public final String LIZIZ;

    @SerializedName("game_direction")
    public final int LIZJ;

    @SerializedName("height")
    public final int LIZLLL;

    @SerializedName("width")
    public final int LJ;

    @SerializedName("h5_url")
    public final String LJFF;

    @SerializedName("mobile_h5_url")
    public final String LJI;

    @SerializedName("support_guide_enabled")
    public final boolean LJII;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI, Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1466870oAM) {
            return CheckNpe.checkEqual(((C1466870oAM) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public C1466870oAM() {
        this("", "", 0, 0, 0, "", "", false);
    }

    public C1466870oAM(String gameId, String channel, int i, int i2, int i3, String h5Url, String mobileH5Url, boolean z) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(h5Url, "h5Url");
        Intrinsics.checkNotNullParameter(mobileH5Url, "mobileH5Url");
        this.LIZ = gameId;
        this.LIZIZ = channel;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = h5Url;
        this.LJI = mobileH5Url;
        this.LJII = z;
    }
}
