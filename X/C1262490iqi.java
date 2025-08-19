package X;

import com.bytedance.android.ug.Log;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0iqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1262490iqi {

    @SerializedName("is_open")
    public boolean LIZ;

    @SerializedName("oom_collect_rate")
    public int LIZIZ;

    @SerializedName("gc_finish_collect_rate")
    public int LIZJ;

    @SerializedName("gc_max_free_memory")
    public long LIZLLL;

    @SerializedName("gc_pre_collect_rate")
    public int LJ;

    @SerializedName("gc_pre_detail_collect_rate")
    public Map<Integer, Integer> LJFF;

    @SerializedName("update_to_rig")
    public boolean LJI = true;

    @SerializedName("collectOtherProcesses")
    public List<String> LJII;

    @SerializedName("old_vision_ignore_days")
    public int LJIIIIZZ;

    @SerializedName("update_interval_hour")
    public int LJIIIZ;

    public static C1262490iqi LIZ() {
        Log.d("LikoInitTask", "OpenLiko createTestData");
        C1262490iqi c1262490iqi = new C1262490iqi();
        c1262490iqi.LIZ = true;
        c1262490iqi.LJI = true;
        c1262490iqi.LJ = 1;
        HashMap map = new HashMap();
        c1262490iqi.LJFF = map;
        map.put(2, 1);
        return c1262490iqi;
    }
}
