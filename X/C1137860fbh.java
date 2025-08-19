package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fbh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137860fbh {

    @SerializedName("link")
    public final int LIZ;

    @SerializedName("launch_protect_time_client")
    public final int LIZIZ;

    @SerializedName("delay_seconds_client")
    public final int LIZJ;

    @SerializedName("request_interval")
    public final int LIZLLL;

    @SerializedName("max_show_counts")
    public final int LJ;

    @SerializedName("focus_value")
    public final float LJFF;

    @SerializedName("task_list")
    public final List<Integer> LJI;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Float.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1137860fbh) {
            return CheckNpe.checkEqual(((C1137860fbh) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AssistantPitayaConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final float LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final List<Integer> LJII() {
        return this.LJI;
    }

    public C1137860fbh() {
        this(0, 120, 300, 300, 5, 0.0f, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1137860fbh(int i, int i2, int i3, int i4, int i5, float f, List<Integer> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = f;
        this.LJI = taskList;
    }
}
