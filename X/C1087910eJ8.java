package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eJ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087910eJ8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        Integer type;
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 13010) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        Integer type;
        String extra;
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        boolean zOptBoolean = false;
        if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 2) {
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            if (anchorInfo2 != null) {
                extra = anchorInfo2.getExtra();
            } else {
                extra = null;
            }
            if (TextUtils.isEmpty(extra)) {
                return false;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(extra).optJSONObject("life_extra");
                if (jSONObjectOptJSONObject == null) {
                    return false;
                }
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_ad_life_promote", false);
                return zOptBoolean;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha27.ba.ut.che6", "norandlocanc", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return zOptBoolean;
    }

    public static boolean LIZJ(Aweme aweme) {
        Integer type;
        JSONObject jSONObjectOptJSONObject;
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        boolean zOptBoolean = false;
        if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 2) {
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            String extra = null;
            if (anchorInfo2 != null) {
                extra = anchorInfo2.getExtra();
            }
            if (TextUtils.isEmpty(extra)) {
                return false;
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = new JSONObject(new JSONObject(extra).optString("ext_json")).optJSONObject("item_ext");
                if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("anchor_info")) == null) {
                    return false;
                }
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_commerce_intention", false);
                return zOptBoolean;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha27.ba.ut.che6", "sto1pro11anc", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return zOptBoolean;
    }
}
