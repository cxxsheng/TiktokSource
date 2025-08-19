package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.0irJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262860irJ {

    @SerializedName("feedback_id")
    public int LIZ;

    @SerializedName("build_time")
    public long LIZIZ;

    @SerializedName("main_process")
    public boolean LIZLLL;

    @SerializedName("hprof_type")
    public int LJFF;

    @SerializedName("dump_timestamp")
    public long LJI;

    @SerializedName("launch_timestamp")
    public long LJII;

    @SerializedName("update_version_code")
    public long LJIIIIZZ;

    @SerializedName("upload_times")
    public int LJIIIZ;

    @SerializedName("base_info")
    public Map<String, String> LJIIJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJIIJJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LJIIL;

    @SerializedName("page_activity")
    public String LJIILIIL;

    @SerializedName("page_fragment")
    public String LJIILJJIL;

    @SerializedName("rig_oom_session")
    public String LIZJ = "";

    @SerializedName("process_name")
    public String LJ = "";

    public final Map<String, String> LIZ() {
        return this.LJIIJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJIIL;
    }

    public final String LIZJ() {
        return this.LJIIJJI;
    }

    public final int LIZLLL() {
        return this.LJIIIZ;
    }

    public final boolean LJ() {
        String str = this.LJ;
        if (str == null || str.length() == 0 || this.LJI <= 0 || this.LJIIIZ >= 5) {
            return false;
        }
        return true;
    }

    public final void LJFF(Map<String, String> map) {
        this.LJIIJ = map;
    }

    public final void LJI(long j) {
        this.LIZIZ = j;
    }

    public final void LJII(long j) {
        this.LJI = j;
    }

    public final void LJIIIIZZ(Map<String, String> map) {
        this.LJIIL = map;
    }

    public final void LJIIIZ(long j) {
        this.LJII = j;
    }

    public final void LJIIJ(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJIIJJI(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIIL(String str) {
        this.LJIILJJIL = str;
    }

    public final void LJIILIIL(String str) {
        this.LJ = str;
    }

    public final void LJIILJJIL(String str) {
        this.LJIIJJI = str;
    }

    public final void LJIILL(long j) {
        this.LJIIIIZZ = j;
    }

    public final void LJIILLIIL(int i) {
        this.LJIIIZ = i;
    }
}
