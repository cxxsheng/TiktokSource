package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0LHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544670LHq {

    @SerializedName("authImMessage")
    public final int LIZ = 1;

    @SerializedName("im_share_micro_app")
    public final int LIZIZ = 1;

    @SerializedName("common_type_4_scope_map")
    public final Map<Integer, String> LIZJ;

    @SerializedName("im_share_dsp_music")
    public final int LIZLLL;

    @SerializedName("common_can_direct_schema_list")
    public final List<String> LJ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final Map<Integer, String> LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C544670LHq() {
        HashMap map = new HashMap();
        map.put(1, "jump.im.conversation");
        map.put(1000, "open.ticket");
        this.LIZJ = map;
        this.LIZLLL = 1;
        this.LJ = CollectionsKt__CollectionsJVMKt.listOf("aweme://setting");
    }
}
