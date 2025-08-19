package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.0irw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263250irw {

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

    @SerializedName("update_version_code")
    public long LJII;

    @SerializedName("upload_times")
    public int LJIIIIZZ;

    @SerializedName("base_info")
    public Map<String, String> LJIIIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJIIJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LJIIJJI;

    @SerializedName("rig_oom_session")
    public String LIZJ = "";

    @SerializedName("process_name")
    public String LJ = "";

    public final Map<String, String> LIZ() {
        return this.LJIIIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final int LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJ() {
        String str = this.LJ;
        if (str == null || str.length() == 0 || this.LJI <= 0 || this.LJIIIIZZ >= 5) {
            return false;
        }
        return true;
    }

    public final void LJFF(Map<String, String> map) {
        this.LJIIIZ = map;
    }

    public final void LJI(long j) {
        this.LIZIZ = j;
    }

    public final void LJII(long j) {
        this.LJI = j;
    }

    public final void LJIIIIZZ(Map<String, String> map) {
        this.LJIIJJI = map;
    }

    public final void LJIIIZ(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJIIJ(String str) {
        this.LJ = str;
    }

    public final void LJIIJJI(long j) {
        this.LJII = j;
    }

    public final void LJIIL(int i) {
        this.LJIIIIZZ = i;
    }
}
