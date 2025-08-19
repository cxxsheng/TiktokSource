package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19M0, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C19M0 implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final String b = "homepage_bottom";

    public C19M0(String str) {
        this.a = str;
    }

    public final void LIZ(Aweme aweme, boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scheme", this.a);
        jSONObject.put("enter_from", this.b);
        jSONObject.put("result", z ? 1 : 0);
        if (aweme != null) {
            C16DV.LIZ.getClass();
            if (C16DV.LIZ(aweme)) {
                str = "word";
            } else {
                str = UGCMonitor.TYPE_ARTICLE;
            }
            jSONObject.put("bind_type", str);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("douyin_toutiao_launch_toutiao_result", jSONObject, "com.ss.android.ugc.aweme.feed.bottombar.helper.OpenAppResultMonitor", "com.ss.android.ugc.aweme.feed.bottombar.helper.OpenAppResultMonitor", "sendOpenAppResult", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
