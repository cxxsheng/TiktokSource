package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.04OB, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OB {

    @SerializedName("delay_task_enable")
    public boolean LIZJ;

    @SerializedName("delay_time")
    public int LIZLLL;

    @SerializedName("change_report_enable")
    public boolean LJ;

    @SerializedName("enter_animation_type")
    public int LIZ = -1;

    @SerializedName("end_animation_type")
    public int LIZIZ = -1;

    @SerializedName("live_entrance_list")
    public List<String> LJFF = CollectionsKt__CollectionsKt.emptyList();

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final List<String> LJFF() {
        return this.LJFF;
    }
}
