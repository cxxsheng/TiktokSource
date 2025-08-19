package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906540Zab {

    @SerializedName("dynamic_sr_mode")
    public int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    @SerializedName("dynamic_sr_predict_mode")
    public int LIZLLL;

    @SerializedName("schedule_mode")
    public final int LJII;

    @SerializedName("dynamic_sr_predict_event_name")
    public String LJ = "";

    @SerializedName("dynamic_sr_predict_interval")
    public int LJFF = 5;

    @SerializedName("schedule_time_interval")
    public final ArrayList<Integer> LJI = CollectionsKt__CollectionsKt.arrayListOf(5, 15);

    @SerializedName("dynamic_sr_predict_skip_list")
    public final List<String> LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("dynamic_sr_disable_list")
    public final List<String> LJIIIZ = CollectionsKt__CollectionsKt.emptyList();

    public final int LIZ() {
        return this.LJFF;
    }

    public final ArrayList<Integer> LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        if (this.LIZ != 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZLLL != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.LIZ == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (this.LIZLLL == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJI(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.LJIIIIZZ.contains(scene)) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.LJIIIZ.contains(scene)) {
            return true;
        }
        return false;
    }
}
