package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcActivity;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21479618v1 implements C19IH {
    public final BaseAd LIZ;
    public final Context LIZIZ;

    @Override // X.C19IH
    public final void onIpcFailure() {
    }

    @Override // X.C19IH
    public final void onIpcSuccess() {
    }

    @Override // X.C19IH
    public final void doSomething() throws JSONException {
        String clickButtonTag;
        JSONObject extraJson;
        BaseAd baseAd = this.LIZ;
        if (baseAd != null) {
            AdIpcActivity.LIZLLL(this.LIZIZ, baseAd.getOpenUrl(), this.LIZ.getWebUrl(), this.LIZ.getMicroAppUrl(), null, this.LIZ);
            ExcitingDownloadAdEventModel downloadEvent = this.LIZ.getDownloadEvent();
            if (downloadEvent != null && !TextUtils.isEmpty(downloadEvent.getClickButtonTag())) {
                clickButtonTag = downloadEvent.getClickButtonTag();
            } else {
                clickButtonTag = "detail_ad";
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("refer", "download_button");
                jSONObject.put("is_ad_event", ProfileManager.VERSION);
                jSONObject.put("log_extra", this.LIZ.getLogExtra());
                if (downloadEvent != null) {
                    extraJson = downloadEvent.getExtraJson();
                } else {
                    extraJson = null;
                }
                jSONObject.put("ad_extra_data", extraJson);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.sup.abs68", "dosom1", "org/json/JSONException", ProfileManager.VERSION);
            }
            InnerVideoAd.inst().onAdEvent(this.LIZIZ, clickButtonTag, "click", this.LIZ.getId(), jSONObject);
        }
    }

    public C21479618v1(BaseAd baseAd, Context context) {
        this.LIZ = baseAd;
        this.LIZIZ = context;
    }
}
