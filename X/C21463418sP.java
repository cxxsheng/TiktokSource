package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.utils.FlavorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18sP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21463418sP implements InterfaceC21462518sG {
    public final /* synthetic */ C21462818sJ LIZ;

    public C21463418sP(C21462818sJ c21462818sJ) {
        this.LIZ = c21462818sJ;
    }

    public final void LIZIZ(JSONObject jSONObject) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyStatus() called with: params = [");
        sb.append(jSONObject);
        sb.append("]");
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        int iOptInt = jSONObject.optInt("reward_stage");
        this.LIZ.F = jSONObject.optInt("inspire_time");
        this.LIZ.E = jSONObject.optInt("watched_time");
        C21462818sJ c21462818sJ = this.LIZ;
        if (c21462818sJ.e != null && c21462818sJ.w != null && jSONObject.has(MiPushMessage.KEY_EXTRA)) {
            this.LIZ.G = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            JSONObject jSONObject2 = this.LIZ.G;
            if (jSONObject2 != null) {
                boolean z2 = false;
                if (jSONObject2.optInt("send_reward") == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.LIZ.G.optInt("is_reward_stage") == 1) {
                    z2 = true;
                }
                this.LIZ.e.setLynxStageReward(z2);
                if (z2) {
                    try {
                        LIZ(iOptInt, this.LIZ.G);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.dyn23.ExcitingVideoDynamicAdFragment$3", "handleRewardEvent", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (z) {
                    if (this.LIZ.BV() || this.LIZ.wV()) {
                        int inspireTime = this.LIZ.e.getInspireTime();
                        this.LIZ.zV(inspireTime, inspireTime, inspireTime);
                    }
                }
            }
        }
    }

    public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
        C21462818sJ c21462818sJ = this.LIZ;
        if (c21462818sJ.H == null) {
            c21462818sJ.H = new JSONObject();
        }
        if (FlavorUtils.isToutiao()) {
            this.LIZ.H.put("reward_stage", i);
            return;
        }
        jSONObject.put("reward_stage", i);
        this.LIZ.H.put("ad_stage", jSONObject.optInt("ad_stage"));
        this.LIZ.H.put("award_stage", jSONObject.optInt("award_stage"));
    }
}
