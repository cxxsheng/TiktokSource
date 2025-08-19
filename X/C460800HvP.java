package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460800HvP {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(JSONObject jSONObject) {
        try {
            if (jSONObject.has("app_data")) {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "app_data");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strReplace = new Regex("\\\\").replace(string, "");
                if (Intrinsics.areEqual(strReplace, "") || Intrinsics.areEqual(strReplace, " ")) {
                    return 0;
                }
                return new JSONObject(strReplace).optInt(MicroConstants.Key.VERSION);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.gam87", "paappdve", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("GameSeiParser", "parseAppDataVersion error", e);
            return 0;
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.gamestickerv2.gam87", "paappdve", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            ALogger.e("GameSeiParser", "parseAppDataVersion error", e2);
        }
        return 0;
    }

    public static Set LIZIZ(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        int length;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            if (jSONObject.has("multi_view_data")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("multi_view_data");
                if (jSONObjectOptJSONObject2 != null) {
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("displays");
                } else {
                    jSONArrayOptJSONArray = null;
                }
                if (jSONArrayOptJSONArray != null) {
                    length = jSONArrayOptJSONArray.length();
                } else {
                    length = 0;
                }
                for (int i = 0; i < length; i++) {
                    if (jSONArrayOptJSONArray != null) {
                        jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("display_id");
                    } else {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        linkedHashSet.add(strOptString);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.gam87", "parseDisplayId", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("GameSeiParser", "parseDisplayId error", e);
            return linkedHashSet;
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.gamestickerv2.gam87", "parseDisplayId", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            ALogger.e("GameSeiParser", "parseDisplayId error", e2);
        }
        return linkedHashSet;
    }
}
