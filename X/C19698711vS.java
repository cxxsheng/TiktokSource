package X;

import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.model.introducecard.ReserveIntroduceCardItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19698711vS {
    public static final boolean LIZJ(GameIntroduceCardItem gameIntroduceCardItem) {
        ReserveIntroduceCardItem reserveIntroduceCardItem;
        Intrinsics.checkNotNullParameter(gameIntroduceCardItem, "<this>");
        if (gameIntroduceCardItem.e != IntroduceCardType.RESERVE.getType() || (reserveIntroduceCardItem = gameIntroduceCardItem.j) == null || reserveIntroduceCardItem.p != 1) {
            return false;
        }
        return true;
    }

    public static final String LIZ(GameIntroduceCardItem gameIntroduceCardItem) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(gameIntroduceCardItem, "<this>");
        String introduceCardNew = gameIntroduceCardItem.getIntroduceCardNew();
        if (introduceCardNew != null) {
            try {
                jSONObject = new JSONObject(introduceCardNew);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.gam14", "ggaid", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = null;
            }
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("game_info")) != null && (strOptString = jSONObjectOptJSONObject.optString("game_id")) != null) {
                return strOptString;
            }
        }
        return "";
    }

    public static final String LIZIZ(GameIntroduceCardItem gameIntroduceCardItem) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(gameIntroduceCardItem, "<this>");
        String introduceCardNew = gameIntroduceCardItem.getIntroduceCardNew();
        if (introduceCardNew != null) {
            try {
                jSONObject = new JSONObject(introduceCardNew);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.gam14", "ggana", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = null;
            }
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("game_info")) != null && (strOptString = jSONObjectOptJSONObject.optString("game_name")) != null) {
                return strOptString;
            }
        }
        return "";
    }
}
