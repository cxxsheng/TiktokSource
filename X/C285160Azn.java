package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Azn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285160Azn {

    @SerializedName("room_loss_mode")
    public int LIZ;

    @SerializedName("schedule_mode")
    public final int LIZJ;

    @SerializedName("report_predict_result")
    public final int LIZLLL;

    @SerializedName("show_toast_enable")
    public boolean LJFF;

    @SerializedName("schedule_time_interval")
    public final ArrayList<Integer> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(1, 3);

    @SerializedName("schedule_interval_total")
    public final long LJ = 60;

    public final long LIZ() {
        return this.LJ;
    }

    public final ArrayList<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.LIZJ != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (LIZLLL() && this.LIZLLL == 0) {
            return true;
        }
        return false;
    }
}
