package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor;
import com.ss.android.ugc.playerkit.model.PrepareData;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20074213Zp implements C137N {
    public final /* synthetic */ SimplifyPlayerImpl LIZ;
    public final /* synthetic */ PrepareData LIZIZ;

    public /* synthetic */ C20074213Zp(SimplifyPlayerImpl simplifyPlayerImpl, PrepareData prepareData) {
        this.LIZ = simplifyPlayerImpl;
        this.LIZIZ = prepareData;
    }

    @Override // X.C137N
    public final JSONObject write() throws JSONException {
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        PrepareData prepareData = this.LIZIZ;
        IBusinessPlayInterceptor iBusinessPlayInterceptor = SimplifyPlayerImpl.P0;
        simplifyPlayerImpl.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("codec_type", prepareData.LJIIJ);
            jSONObject.put("audio_only", prepareData.LJIIJJI);
            jSONObject.put("from_cache", prepareData.LIZLLL());
            jSONObject.put("is_cold_boot", prepareData.LJJIZ);
            jSONObject.put("render_type", prepareData.LJIILJJIL);
            jSONObject.put("decoder_type", prepareData.LJIILL);
            jSONObject.put("format", prepareData.LJIIZILJ.getJson().optString("format"));
            jSONObject.put("video_width", prepareData.LJJJJZ);
            jSONObject.put("video_height", prepareData.LJJJJZI);
            jSONObject.put("play_url", simplifyPlayerImpl.f11604J);
            jSONObject.put("source_id", simplifyPlayerImpl.g);
            jSONObject.put("surface", simplifyPlayerImpl.f);
            jSONObject.put("business_scene", prepareData.LJJJLL);
            jSONObject.put("pre_render_action", prepareData.LJLJJL);
            jSONObject.put("play_action", prepareData.LJLZ);
            jSONObject.put("prepare_only", prepareData.LJIJ);
            jSONObject.put("player_info", simplifyPlayerImpl.b);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.sim6", "lamsim1rad5log24", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
