package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11gI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19604711gI extends C19605011gL<C19712811xj> {
    public final String LJFF() {
        String str;
        Map<String, String> map = this.LIZ;
        if (map == null || (str = map.get("promote_scene")) == null) {
            return "";
        }
        return str;
    }

    public final String LJI() {
        String str;
        Map<String, String> map = this.LIZ;
        if (map == null || (str = map.get("promote_scene_sub")) == null) {
            return "";
        }
        return str;
    }

    public final String LIZIZ() {
        String str;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        try {
            JsonParser jsonParser = C19776212Iz.LIZLLL;
            Map<String, String> map = this.LIZ;
            if (map == null || (str = map.get("ad_params")) == null) {
                str = "{}";
            }
            JsonElement jsonElement2 = jsonParser.parse(str);
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                jsonElement = asJsonObject.get("ad_id");
            } else {
                jsonElement = null;
            }
            return LJ(jsonElement);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.fi.biz2", "gadid", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("BizInfoFilter", e.toString());
            return "";
        }
    }

    public final String LIZJ() {
        String str;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        try {
            JsonParser jsonParser = C19776212Iz.LIZLLL;
            Map<String, String> map = this.LIZ;
            if (map == null || (str = map.get("ad_params")) == null) {
                str = "{}";
            }
            JsonElement jsonElement2 = jsonParser.parse(str);
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                jsonElement = asJsonObject.get("creative_id");
            } else {
                jsonElement = null;
            }
            return LJ(jsonElement);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.fi.biz2", "gcre1id", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("BizInfoFilter", e.toString());
            return "";
        }
    }

    public final String LIZLLL() {
        String str;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        try {
            JsonParser jsonParser = C19776212Iz.LIZLLL;
            Map<String, String> map = this.LIZ;
            if (map == null || (str = map.get("ad_params")) == null) {
                str = "{}";
            }
            JsonElement jsonElement2 = jsonParser.parse(str);
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                jsonElement = asJsonObject.get("is_ad");
            } else {
                jsonElement = null;
            }
            return LJ(jsonElement);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.fi.biz2", "gisad", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("BizInfoFilter", e.toString());
            return "";
        }
    }

    public final String LJII() {
        String str;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        try {
            JsonParser jsonParser = C19776212Iz.LIZLLL;
            Map<String, String> map = this.LIZ;
            if (map == null || (str = map.get("promote_scene_sub")) == null) {
                str = "{}";
            }
            JsonElement jsonElement2 = jsonParser.parse(str);
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                jsonElement = asJsonObject.get("sub_scene");
            } else {
                jsonElement = null;
            }
            return LJ(jsonElement);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.fi.biz2", "gpro6subsce", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("BizInfoFilter", e.toString());
            return "";
        }
    }

    public static String LJ(JsonElement jsonElement) {
        if (jsonElement != null && !(jsonElement instanceof JsonNull)) {
            if (jsonElement instanceof JsonPrimitive) {
                String asString = jsonElement.getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                return asString;
            }
            if (jsonElement instanceof JsonObject) {
                String string = jsonElement.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            if (jsonElement instanceof JsonArray) {
                String string2 = jsonElement.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return string2;
            }
            String string3 = jsonElement.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            return string3;
        }
        return "";
    }
}
