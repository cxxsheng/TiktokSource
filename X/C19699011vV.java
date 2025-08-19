package X;

import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePropIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceRequestType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.host_api.model.introducecard.ReserveIntroduceCardItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11vV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19699011vV {
    public static final String LIZ(int i) {
        return i != 2 ? i != 3 ? i != 4 ? i != 5 ? "im_close_game" : "im_close_mini_play" : "im_close_mini_game" : "im_close_reserve" : "im_close_prop";
    }

    public static final GameIntroduceCardItem LIZIZ(C19701911vy c19701911vy, long j) {
        IntroduceShowType introduceShowType;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(c19701911vy, "<this>");
        GameIntroduceCardItem gameIntroduceCardItem = new GameIntroduceCardItem();
        gameIntroduceCardItem.e = c19701911vy.LIZ;
        gameIntroduceCardItem.setIntroduceCardNew(c19701911vy.LIZJ);
        gameIntroduceCardItem.f = c19701911vy.LIZLLL;
        gameIntroduceCardItem.setLynxUrl(c19701911vy.LIZIZ);
        gameIntroduceCardItem.n = c19701911vy.LJ;
        if (j == IntroduceRequestType.MANUAL.getType()) {
            introduceShowType = IntroduceShowType.MANUAL;
        } else if (j == IntroduceRequestType.AUTO.getType()) {
            introduceShowType = IntroduceShowType.AUTO;
        } else if (j == IntroduceRequestType.TIMER.getType()) {
            introduceShowType = IntroduceShowType.TIMER;
        } else if (j == IntroduceRequestType.RULE.getType()) {
            introduceShowType = IntroduceShowType.RULE;
        } else {
            introduceShowType = IntroduceShowType.MANUAL;
        }
        Intrinsics.checkNotNullParameter(introduceShowType, "<set-?>");
        gameIntroduceCardItem.g = introduceShowType;
        String str = c19701911vy.LIZJ;
        if (str != null) {
            String strOptString2 = null;
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("game_info");
                if (jSONObjectOptJSONObject3 != null) {
                    strOptString = jSONObjectOptJSONObject3.optString("game_id");
                } else {
                    strOptString = null;
                }
                gameIntroduceCardItem.z = strOptString;
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("game_info");
                if (jSONObjectOptJSONObject4 != null) {
                    strOptString2 = jSONObjectOptJSONObject4.optString("game_name");
                }
                gameIntroduceCardItem.p = strOptString2;
                if (gameIntroduceCardItem.e == IntroduceCardType.PROP.getType() && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("prop")) != null) {
                    GamePropIntroduceCardItem gamePropIntroduceCardItem = new GamePropIntroduceCardItem();
                    gamePropIntroduceCardItem.f = jSONObjectOptJSONObject2.optString("prop_id");
                    gamePropIntroduceCardItem.e = jSONObjectOptJSONObject2.optString("prop_name");
                    gameIntroduceCardItem.i = gamePropIntroduceCardItem;
                }
                if (gameIntroduceCardItem.e == IntroduceCardType.RESERVE.getType() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("reserve")) != null) {
                    ReserveIntroduceCardItem reserveIntroduceCardItem = new ReserveIntroduceCardItem();
                    reserveIntroduceCardItem.p = jSONObjectOptJSONObject.optInt("reserve_status");
                    gameIntroduceCardItem.j = reserveIntroduceCardItem;
                    return gameIntroduceCardItem;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.liv8.car.gam129", "tra2gaint15carit", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return gameIntroduceCardItem;
    }
}
