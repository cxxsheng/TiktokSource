package X;

import android.net.Uri;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideo;
import com.ss.android.ugc.aweme.feed.model.playable.InteractiveVideoInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19I5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19I5 {
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIJJI;
    public long LJIIL;
    public int LJIJ;
    public long LJIJI;
    public long LJIJJLI;
    public long LJIL;
    public boolean LJJ;
    public long LJJI;
    public long LJJIFFI;
    public long LJJII;
    public long LJJIII;
    public Integer LIZ = -1;
    public Integer LIZIZ = -1;
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public String LJIILL = "";
    public Integer LJIILLIIL = 0;
    public String LJIIZILJ = "";
    public final HashMap<String, Integer> LJIJJ = new HashMap<>();

    public final long LJ() {
        if (this.LJJIFFI == 0) {
            return 0L;
        }
        return (System.currentTimeMillis() - this.LJJIFFI) - this.LJJIII;
    }

    public final JSONObject LIZIZ() {
        JSONObject jSONObjectLIZ = LIZ(null);
        jSONObjectLIZ.put("item_id", this.LJIILL);
        jSONObjectLIZ.put("item_type", this.LJIILLIIL);
        jSONObjectLIZ.put("click_type", this.LJIILIIL);
        jSONObjectLIZ.put("failed_reason", this.LJIIZILJ);
        return jSONObjectLIZ;
    }

    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObjectLIZ = LIZ(null);
        jSONObjectLIZ.put("item_id", this.LJIILL);
        jSONObjectLIZ.put("item_type", this.LJIILLIIL);
        jSONObjectLIZ.put("click_type", this.LJIILIIL);
        jSONObjectLIZ.put("background_show_reason", this.LJIJ);
        jSONObjectLIZ.put("background_show_type", this.LJIJ);
        jSONObjectLIZ.put("background_stay_duration", System.currentTimeMillis() - this.LJIJI);
        return jSONObjectLIZ;
    }

    public final void LJI(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        LJIIIIZZ("draw_ad", label, LIZIZ());
        this.LJIILIIL = "";
    }

    public final void LJII(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        LJIIIIZZ("background_ad", label, LIZJ());
        this.LJIILIIL = "";
    }

    public final void LJIIIZ(String stage) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (Intrinsics.areEqual(stage, "prepared")) {
            str = "playable_bgm_ready_to_play";
        } else {
            str = "playable_bgm_failed";
        }
        JSONObject jSONObjectLIZ = LIZ(str);
        jSONObjectLIZ.put("item_id", this.LJIILL);
        jSONObjectLIZ.put("item_type", this.LJIILLIIL);
        LJIIIIZZ("embeded_ad", "playable_track", jSONObjectLIZ);
    }

    public final void LJIIL(String stage) {
        String str;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (Intrinsics.areEqual(stage, "start")) {
            str = "playable_interactive_video_start";
        } else if (Intrinsics.areEqual(stage, "end")) {
            str = "playable_interactive_video_end";
        } else {
            return;
        }
        JSONObject jSONObjectLIZ = LIZ(str);
        jSONObjectLIZ.put("item_id", this.LJIILL);
        jSONObjectLIZ.put("item_type", this.LJIILLIIL);
        LJIIIIZZ("embeded_ad", "playable_track", jSONObjectLIZ);
    }

    public final JSONObject LIZLLL(Aweme aweme) {
        if (AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("play_order", this.LJI + 1);
        jSONObject.put("ad_rit", 40001);
        jSONObject.put("pricing_type", C21403518ik.LIZ(AwemeRawAdExtensions.LIZIZ(aweme)));
        jSONObject.put("business_type", "feed_ad");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_extra_data", jSONObject);
        jSONObject2.put("log_extra", this.LJIIJ);
        jSONObject2.put("is_ad_event", ProfileManager.VERSION);
        String networkAccessTypeWithCert = NetworkUtils.getNetworkAccessTypeWithCert(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.Companion.with("bpea-aweme_playable_FeedPlayableActionProxy"));
        Intrinsics.checkNotNullExpressionValue(networkAccessTypeWithCert, "getNetworkAccessTypeWithCert(...)");
        jSONObject2.put("nt", networkAccessTypeWithCert);
        return jSONObject2;
    }

    public final JSONObject LIZ(String str) {
        long jCurrentTimeMillis = 0;
        if (this.LJIJJLI != 0) {
            System.currentTimeMillis();
        }
        LJ();
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("playable_event", str);
        }
        jSONObject.put("direct_playable_type", this.LIZ);
        jSONObject.put("playable_pricing_type", this.LIZIZ);
        jSONObject.put("playable_full_url", this.LJ);
        jSONObject.put("playable_url", this.LJFF);
        jSONObject.put("playable_current_section_remark", this.LIZJ);
        jSONObject.put("playable_current_section", this.LIZLLL);
        if (this.LJIJJLI != 0) {
            jCurrentTimeMillis = (System.currentTimeMillis() - this.LJIJJLI) - this.LJJIII;
        }
        jSONObject.put("play_duration", jCurrentTimeMillis);
        jSONObject.put("stay_duration", LJ());
        jSONObject.put("playable_replay_count", this.LJI);
        jSONObject.put("playable_sequence", this.LJII);
        jSONObject.put("playable_enter_from", this.LJIIIIZZ);
        String networkAccessTypeWithCert = NetworkUtils.getNetworkAccessTypeWithCert(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.Companion.with("bpea-aweme_playable_FeedPlayableActionProxy"));
        Intrinsics.checkNotNullExpressionValue(networkAccessTypeWithCert, "getNetworkAccessTypeWithCert(...)");
        jSONObject.put("playable_network_type", networkAccessTypeWithCert);
        jSONObject.put("time_stamp", System.currentTimeMillis());
        String str2 = this.LJIILJJIL;
        if (str2 != null) {
            jSONObject.put("video_play_count", this.LJIJJ.get(str2));
        }
        return jSONObject;
    }

    public final void LJFF(AwemeRawAd awemeRawAd) {
        Integer numValueOf;
        Integer numValueOf2;
        String playableCurrentSectionRemark;
        String playableCurrentSection;
        String playableSceneUrl;
        String string;
        String string2;
        Long creativeId;
        InteractiveVideoInfo interactiveVideoInfo;
        InteractiveVideoInfo interactiveVideoInfo2;
        InteractiveVideo originalVideoInfo;
        InteractiveVideoInfo interactiveVideoInfo3;
        InteractiveVideo originalVideoInfo2;
        if (this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
        String logExtra = null;
        if (awemeRawAd != null) {
            numValueOf = Integer.valueOf(awemeRawAd.getDirectPlayableType());
        } else {
            numValueOf = null;
        }
        this.LIZ = numValueOf;
        if (awemeRawAd != null) {
            numValueOf2 = Integer.valueOf(awemeRawAd.pricingType);
        } else {
            numValueOf2 = null;
        }
        this.LIZIZ = numValueOf2;
        if (awemeRawAd != null && (interactiveVideoInfo3 = awemeRawAd.getInteractiveVideoInfo()) != null && (originalVideoInfo2 = interactiveVideoInfo3.getOriginalVideoInfo()) != null) {
            playableCurrentSectionRemark = originalVideoInfo2.getPlayableCurrentSectionRemark();
        } else {
            playableCurrentSectionRemark = null;
        }
        this.LIZJ = playableCurrentSectionRemark;
        if (awemeRawAd != null && (interactiveVideoInfo2 = awemeRawAd.getInteractiveVideoInfo()) != null && (originalVideoInfo = interactiveVideoInfo2.getOriginalVideoInfo()) != null) {
            playableCurrentSection = originalVideoInfo.getPlayableCurrentSection();
        } else {
            playableCurrentSection = null;
        }
        this.LIZLLL = playableCurrentSection;
        if (awemeRawAd != null && (interactiveVideoInfo = awemeRawAd.getInteractiveVideoInfo()) != null) {
            playableSceneUrl = interactiveVideoInfo.getPlayableSceneUrl();
        } else {
            playableSceneUrl = null;
        }
        this.LJ = playableSceneUrl;
        if (playableSceneUrl == null) {
            string = "";
        } else {
            Uri uri = Uri.parse(playableSceneUrl);
            String queryParameter = uri.getQueryParameter("surl");
            String queryParameter2 = uri.getQueryParameter("playable_hash");
            Uri.Builder builderAppendQueryParameter = Uri.parse(playableSceneUrl).buildUpon().clearQuery().appendQueryParameter("surl", queryParameter);
            if (queryParameter2 != null && queryParameter2.length() != 0) {
                builderAppendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            string = builderAppendQueryParameter.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        this.LJFF = string;
        if (awemeRawAd != null && (creativeId = awemeRawAd.getCreativeId()) != null) {
            string2 = creativeId.toString();
        } else {
            string2 = null;
        }
        this.LJIIIZ = string2;
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        }
        this.LJIIJ = logExtra;
    }

    public final void LJIIJ(int i, String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        boolean z = C19IA.LIZ;
        C19IA.LJIJJ = System.currentTimeMillis();
        try {
            JSONObject jSONObjectLIZ = LIZ("playable_alpha_player_show");
            jSONObjectLIZ.put("playable_alpha_player_show_success", i);
            jSONObjectLIZ.put("playable_alpha_video_url", url);
            LJIIIIZZ("embeded_ad", "playable_track", jSONObjectLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.int5.ut.int118", "senfepla3alpplase", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIJJI(String stage, String str) throws JSONException {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (Intrinsics.areEqual(stage, "start")) {
            this.LJIIL = System.currentTimeMillis();
        }
        JSONObject jSONObjectLIZ = LIZ("playable_interactive_resource_prerender");
        jSONObjectLIZ.put("prerender_status", stage);
        jSONObjectLIZ.put("prerender_position", 1);
        if (Intrinsics.areEqual(stage, "start")) {
            jCurrentTimeMillis = 0;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIL;
        }
        jSONObjectLIZ.put("prerender_duration", jCurrentTimeMillis);
        jSONObjectLIZ.put("failed_reason", str);
        LJIIIIZZ("embeded_ad", "playable_track", jSONObjectLIZ);
    }

    public final void LJIILIIL(Integer num, boolean z) {
        String str;
        if (z) {
            if (this.LJJIFFI == 0) {
                this.LJJIFFI = System.currentTimeMillis();
            }
            if (this.LJJII != 0) {
                this.LJJIII += System.currentTimeMillis() - this.LJJII;
                this.LJJII = 0L;
            }
            str = "playable_interactive_video_selected";
        } else {
            this.LJJII = System.currentTimeMillis();
            str = "playable_interactive_video_unselected";
        }
        JSONObject jSONObjectLIZ = LIZ(str);
        jSONObjectLIZ.put("item_id", this.LJIILL);
        jSONObjectLIZ.put("item_type", this.LJIILLIIL);
        if (!z) {
            jSONObjectLIZ.put("playable_left", num);
        }
        LJIIIIZZ("embeded_ad", "playable_track", jSONObjectLIZ);
    }

    public final void LJIIIIZZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", 1);
        jSONObject2.put("refer", "playable");
        jSONObject2.put("log_extra", this.LJIIJ);
        jSONObject2.put("ad_extra_data", jSONObject);
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        String str3 = this.LJIIIZ;
        if (str3 == null) {
            str3 = "0";
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str, str2, str3, null, "0", "umeng");
        c19818112ZcLIZ.LJIIJ(jSONObject2);
        c19818112ZcLIZ.LJIIIZ();
    }
}
