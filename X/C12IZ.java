package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12IZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IZ {

    @SerializedName("content_id")
    public String LIZ = "";

    @SerializedName("traffic_source")
    public String LIZIZ = "";

    @SerializedName("promote_scene")
    public String LIZJ = "";

    @SerializedName("promote_scene_sub")
    public String LIZLLL = "";

    @SerializedName("game_info")
    public Map<String, String> LJ = new LinkedHashMap();

    @SerializedName("traffic_extra")
    public Map<String, String> LJFF = new LinkedHashMap();

    @SerializedName("ad_params")
    public String LJI = "";

    @SerializedName("user_type")
    public String LJII = AttributeSet.CREATOR;

    @SerializedName("enter_way")
    public String LJIIIIZZ = "";

    @SerializedName("enter_page")
    public String LJIIIZ = "";

    @SerializedName("enter_method")
    public String LJIIJ = "click_label";

    @SerializedName("creator_id")
    public String LJIIJJI = "";

    @SerializedName("log_pb")
    public String LJIIL = "";

    @SerializedName("game_id")
    public String LJIILIIL = "";

    @SerializedName("biz_id")
    public String LJIILJJIL = "";

    @SerializedName("biz_type")
    public String LJIILL = "";

    @SerializedName("biz_mode")
    public String LJIILLIIL = "";

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final Map<String, String> LIZJ() {
        return this.LJ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final void LJIIJJI() {
        this.LJIIIZ = "videopublish_invite";
    }

    public final void LJIIL() {
        this.LJIIIIZZ = "click_star";
    }

    public final void LJIILLIIL() {
        this.LIZJ = UGCMonitor.TYPE_VIDEO;
    }

    public final void LJIJJ() {
        this.LJII = AttributeSet.CREATOR;
    }

    public final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILJJIL = str;
    }

    public final void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILLIIL = str;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILL = str;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJJI = str;
    }

    public final void LJIILIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILIIL = str;
    }

    public final void LJIILJJIL(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJ = map;
    }

    public final void LJIILL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIL = str;
    }

    public final void LJIIZILJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJIJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJFF = map;
    }

    public final void LJIJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
