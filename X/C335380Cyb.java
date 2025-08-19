package X;

import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0Cyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335380Cyb {
    public static final String LJI;
    public static final C335380Cyb LJII;

    @SerializedName("hide_wireframe_half")
    public final Integer LIZ;

    @SerializedName("hide_wireframe_full")
    public final Integer LIZIZ;

    @SerializedName("ahead_scene")
    public final Map<String, C335830CzK> LIZJ;

    @SerializedName("max_cache_size")
    public final Integer LIZLLL;

    @SerializedName("max_preload_num")
    public final Integer LJ;

    @SerializedName("enable_preload_ahead")
    public final boolean LJFF = true;

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        C335830CzK c335830CzK;
        Map<String, C335830CzK> map = this.LIZJ;
        if (map != null && (c335830CzK = map.get("search")) != null) {
            return c335830CzK.LIZ();
        }
        return false;
    }

    static {
        String strLJIIIIZZ;
        C335380Cyb c335380Cyb;
        if (BusinessSample.LJ() >= 0) {
            strLJIIIIZZ = BusinessSample.LJII();
        } else {
            strLJIIIIZZ = ECExperiments.LJIIIIZZ();
        }
        LJI = strLJIIIIZZ;
        try {
            c335380Cyb = (C335380Cyb) GsonUtil.fromJson(strLJIIIIZZ, C335380Cyb.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.per1.pre1.PdpPreloadConfig", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c335380Cyb = null;
        }
        LJII = c335380Cyb;
    }
}
