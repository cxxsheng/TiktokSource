package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522770pcW {

    @SerializedName("task_key")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("sub_title")
    public final String LIZJ;

    @SerializedName("btn_title")
    public final String LIZLLL;

    @SerializedName("task_name")
    public final String LJ;

    @SerializedName("task_type")
    public final int LJFF;

    @SerializedName("token")
    public final String LJI;

    @SerializedName("start_time")
    public final long LJII;

    @SerializedName("end_time")
    public final long LJIIIIZZ;

    @SerializedName("view_video_duration")
    public final long LJIIIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), this.LJI, Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1522770pcW) {
            return CheckNpe.checkEqual(((C1522770pcW) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BargainCountDown:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final long LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final long LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }

    public final String LJIIJ() {
        return this.LJI;
    }

    public C1522770pcW(String taskKey, String title, String sub_title, String btn_title, String taskName, int i, String token, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub_title, "sub_title");
        Intrinsics.checkNotNullParameter(btn_title, "btn_title");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = taskKey;
        this.LIZIZ = title;
        this.LIZJ = sub_title;
        this.LIZLLL = btn_title;
        this.LJ = taskName;
        this.LJFF = i;
        this.LJI = token;
        this.LJII = j;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = j3;
    }
}
