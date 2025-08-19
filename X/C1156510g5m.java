package X;

import android.text.TextUtils;
import com.bytedance.forest.model.PreloadConfig;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.ResourceConfig;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0g5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156510g5m {

    @SerializedName("main_resource")
    public C1156530g5o LJFF;

    @SerializedName("sub_resource")
    public List<C1156520g5n> LJI;
    public transient PreloadConfig LJII;

    @SerializedName("preload_type")
    public String LIZ = "";

    @SerializedName("trigger_type")
    public String LIZIZ = "";

    @SerializedName("delay")
    public Integer LIZJ = 0;

    @SerializedName("start_time_ms")
    public Long LIZLLL = 0L;

    @SerializedName("end_time_ms")
    public Long LJ = 0L;
    public final transient HashMap<String, List<ResourceConfig>> LJIIIIZZ = new HashMap<>();

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LJ;
    }

    public final C1156530g5o LIZLLL() {
        return this.LJFF;
    }

    public final Long LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final void LIZ() {
        PreloadType preloadType;
        ResourceConfig resourceConfigLIZ;
        List<C1156520g5n> listFilterNotNull;
        HashMap<String, List<ResourceConfig>> map;
        List<C1156520g5n> list = this.LJI;
        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            for (C1156520g5n c1156520g5n : listFilterNotNull) {
                if (!TextUtils.isEmpty(c1156520g5n.LIZIZ()) && (map = this.LJIIIIZZ) != null) {
                    String strLIZIZ = c1156520g5n.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "other";
                    }
                    map.put(strLIZIZ, CollectionsKt___CollectionsKt.filterNotNull(c1156520g5n.LIZ()));
                }
            }
        }
        if (TextUtils.equals("web", this.LIZ)) {
            preloadType = PreloadType.WEB;
        } else {
            preloadType = PreloadType.LYNX;
        }
        C1156530g5o c1156530g5o = this.LJFF;
        if (c1156530g5o != null) {
            resourceConfigLIZ = c1156530g5o.LIZ();
        } else {
            resourceConfigLIZ = null;
        }
        this.LJII = new PreloadConfig(resourceConfigLIZ, preloadType, this.LJIIIIZZ);
    }
}
