package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0elW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105510elW {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("icon_url")
    public final String LIZIZ;

    @SerializedName("incentive_type")
    public final String LIZJ;

    @SerializedName("incentive_amount")
    public final String LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public long LJIIIIZZ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1105510elW) {
            return CheckNpe.checkEqual(((C1105510elW) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowTaskShowInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1105510elW() {
        this("", "", "", "", "", 0, 0, 1, 0L);
    }

    public C1105510elW(String title, String iconUrl, String incentiveType, String incentiveAmount, String taskId, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(incentiveType, "incentiveType");
        Intrinsics.checkNotNullParameter(incentiveAmount, "incentiveAmount");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ = title;
        this.LIZIZ = iconUrl;
        this.LIZJ = incentiveType;
        this.LIZLLL = incentiveAmount;
        this.LJ = taskId;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = j;
    }
}
