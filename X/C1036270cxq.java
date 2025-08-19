package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0cxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036270cxq {
    public static final C1036270cxq LJFF = new C1036270cxq();

    @SerializedName("edit_feature_list")
    public List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"live_photo", "brush", "crop", "erase"});

    @SerializedName("edit_guide_bubble_max_count")
    public Integer LIZIZ = 2;

    @SerializedName("edit_guide_bubble_text")
    public String LIZJ = "点击支持编辑";

    @SerializedName("live_state_guide_bubble_text")
    public String LIZLLL = "点击可切换为静图";

    @SerializedName("preview_live_edit_bubble_max_count")
    public Integer LJ = 1;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LJ;
    }
}
