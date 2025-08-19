package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13Rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20052813Rj extends C20052913Rk {
    public final IVideoModel LJFF;
    public boolean LJII;
    public final C13RB LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public List<C0INY> LJIILL;
    public boolean LJIILLIIL;
    public long LJIIZILJ;
    public int LJIJJLI;
    public boolean LJIL;
    public long LJJ;
    public Resolution LJI = Resolution.Undefine;
    public int LJIILIIL = -1;
    public int LJIILJJIL = -1;
    public String LJIJ = "";
    public String LJIJI = "";
    public String LJIJJ = "";

    @Override // X.C20052913Rk
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.LJFF);
    }

    public final boolean LIZIZ() {
        if (this.LJIILIIL == -1 && this.LJIIL == null && this.LJIJ.length() <= 0 && this.LJIJI.length() <= 0 && this.LJJ <= 0 && this.LJIJJLI <= 0) {
            return false;
        }
        return true;
    }

    public final String LIZJ() {
        JSONObject mediaInfo;
        IVideoModel iVideoModel = this.LJFF;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (iVideoModel == null || (mediaInfo = iVideoModel.getMediaInfo()) == null) {
            return "";
        }
        try {
            LIZ(mediaInfo);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mediaInfo);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.pre1.pre42", "tstr3i", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
    }

    @Override // X.C20052913Rk
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20052813Rj) || !super.equals(obj)) {
            return false;
        }
        return Objects.equals(this.LJFF, ((C20052813Rj) obj).LJFF);
    }

    public C20052813Rj(IVideoModel iVideoModel) {
        this.LJFF = iVideoModel;
    }

    public final void LIZ(JSONObject jSONObject) {
        try {
            jSONObject.put("sc_priority", this.LJIIIZ);
            jSONObject.put("sc_media_source_type", this.LJIJJLI);
            Object obj = this.LJIIJ;
            if (obj != null) {
                jSONObject.put("sc_custom_path", obj);
            }
            Object obj2 = this.LJIIJJI;
            if (obj2 != null) {
                jSONObject.put("sc_context", obj2);
            }
            long j = this.LIZJ;
            if (j > 0) {
                jSONObject.put("sc_preload_size", j);
            }
            Object obj3 = this.LJIIL;
            if (obj3 != null) {
                jSONObject.put("sc_frt_sub_vid", obj3);
            }
            int i = this.LJIILIIL;
            if (i != -1) {
                jSONObject.put("sc_sub_list_index", i);
            }
            int i2 = this.LJIILJJIL;
            if (i2 != -1) {
                jSONObject.put("sc_play_index_gap", i2);
            }
            if (!TextUtils.isEmpty(this.LJIJ)) {
                jSONObject.put("sc_tag", this.LJIJ);
            }
            if (!TextUtils.isEmpty(this.LJIJI)) {
                jSONObject.put("sc_sub_tag", this.LJIJI);
            }
            if (!TextUtils.isEmpty(this.LJIJJ)) {
                jSONObject.put("sc_gid", this.LJIJJ);
            }
            if (this.LJIILL != null && this.LJIILLIIL) {
                JSONArray jSONArray = new JSONArray();
                for (C0INY c0iny : this.LJIILL) {
                    if (c0iny.LIZJ() != null) {
                        jSONArray.put(c0iny.LIZJ());
                    }
                }
                jSONObject.put("sc_dubbed_audios", jSONArray);
                jSONObject.put("sc_dubbed_preload", this.LJIILLIIL);
                jSONObject.put("sc_dubbed_size", this.LJIIZILJ);
            }
            long j2 = this.LJJ;
            if (j2 > 0) {
                jSONObject.put("timestamp", j2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.pre1.pre42", "add15", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
        }
    }

    public C20052813Rj(IVideoModel iVideoModel, C13R6 c13r6) {
        this.LJFF = iVideoModel;
        this.LJIIIIZZ = c13r6;
    }
}
