package X;

import com.ss.android.ugc.aweme.feed.danmaku.model.BaseDanmakuResp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0X99, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X99 {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(C0XAI c0xai, BaseDanmakuResp baseDanmakuResp, Throwable th) {
        Aweme aweme;
        String eventType = null;
        if (c0xai != null) {
            aweme = c0xai.getAweme();
            eventType = c0xai.getEventType();
        } else {
            aweme = null;
        }
        return LIZIZ(aweme, eventType, baseDanmakuResp, th);
    }

    public static JSONObject LIZIZ(Aweme aweme, String str, BaseDanmakuResp baseDanmakuResp, Throwable th) throws JSONException {
        String aid;
        Integer numValueOf;
        int i;
        String message;
        LogPbBean logPb;
        JSONObject jSONObject = new JSONObject();
        String imprId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("aweme_id", aid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        jSONObject.put("aweme_type", numValueOf);
        jSONObject.put("enter_from", str);
        if (baseDanmakuResp != null) {
            i = baseDanmakuResp.status_code;
        } else {
            i = 600100;
        }
        jSONObject.put("error_code", i);
        if (baseDanmakuResp == null || (message = baseDanmakuResp.status_msg) == null) {
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
        }
        jSONObject.put("status_msg", message);
        if (baseDanmakuResp != null && (logPb = baseDanmakuResp.getLogPb()) != null) {
            imprId = logPb.getImprId();
        }
        jSONObject.put("log_id", imprId);
        return jSONObject;
    }
}
