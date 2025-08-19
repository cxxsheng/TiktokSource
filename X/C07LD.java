package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.07LD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07LD {

    @SerializedName("align_new_panel_enable")
    public boolean LIZ;

    @SerializedName("click_jump_login_enable")
    public boolean LIZIZ;

    @SerializedName("auto_guide_login_enable")
    public boolean LIZJ;

    @SerializedName("auto_guide_login_count")
    public int LIZLLL = 3;

    @SerializedName("auto_guide_login_play_time")
    public int LJ = 10;

    @SerializedName("auto_guide_login_title")
    public List<String> LJFF = CollectionsKt__CollectionsJVMKt.listOf("登录后，优化你的直播推荐体验");

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }
}
