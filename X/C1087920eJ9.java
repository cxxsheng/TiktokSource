package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eJ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087920eJ9 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        Integer type;
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 13010) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        AnchorInfo anchorInfo;
        Integer type;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null && type.intValue() == 2 && LIZIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        AnchorInfo anchorInfo;
        String extra = null;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            extra = anchorInfo.getExtra();
        }
        boolean zOptBoolean = false;
        if (TextUtils.isEmpty(extra)) {
            return false;
        }
        if (extra != null) {
            try {
                String strOptString = new JSONObject(extra).optString("ext_json");
                if (strOptString != null && (jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject("item_ext")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("anchor_info")) != null) {
                    zOptBoolean = jSONObjectOptJSONObject2.optBoolean("is_commerce_intention", false);
                    return zOptBoolean;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.act1.localpromotion.che6", "isCommerceIntention", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return zOptBoolean;
    }

    public static boolean LIZJ(Aweme aweme) {
        AnchorInfo anchorInfo;
        Integer type;
        String extra;
        boolean zOptBoolean = false;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null && type.intValue() == 2) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.act1.localpromotion.che6", "norandlocanc", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return zOptBoolean;
    }
}
