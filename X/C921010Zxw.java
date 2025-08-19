package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Zxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921010Zxw {
    public static final List<String> LJFF = CollectionsKt__CollectionsKt.mutableListOf("video_id", "drawer_page", "is_other_channel", "is_ecom_room", "recommend_info", "is_sale", "is_life");

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("params_list")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("double_report")
    public int LIZJ = 3;

    @SerializedName("max_session_range")
    public int LIZLLL = -1;

    @SerializedName("use_thread")
    public boolean LJ = true;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }
}
