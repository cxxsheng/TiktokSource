package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0sGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624630sGo {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("scene_block_list")
    public List<Integer> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("fallback_schema")
    public String LIZJ = "sslocal://webcast_redirect?entry=recognize_fallback";

    @SerializedName("image_quality")
    public int LIZLLL = 30;

    @SerializedName("ming_recog_time")
    public long LJ = 1000;

    @SerializedName("scale_config_map")
    public Map<Integer, C1624640sGp> LJFF = new LinkedHashMap();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final Map<Integer, C1624640sGp> LJ() {
        return this.LJFF;
    }

    public final List<Integer> LJFF() {
        return this.LIZIZ;
    }
}
