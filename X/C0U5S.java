package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.ProfileNaviTabModel;
import com.bytedance.ies.logic.model.ProfileNaviTabPromotionType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5S, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U5S {
    public static ProfileNaviTabModel LIZ(JsonObject jsonObject) {
        String asString;
        int asInt;
        int asInt2;
        int asInt3;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            String asString2 = jsonObject.get("key").getAsString();
            String asString3 = jsonObject.get("name").getAsString();
            if (jsonObject.has("high-tab")) {
                asString = jsonObject.get("high-tab").getAsString();
            } else {
                asString = "";
            }
            if (jsonObject.has("android_version")) {
                asInt = jsonObject.get("android_version").getAsInt();
            } else {
                asInt = 0;
            }
            if (jsonObject.has("promotion")) {
                JsonObject asJsonObject = jsonObject.getAsJsonObject("promotion");
                ProfileNaviTabPromotionType profileNaviTabPromotionType = ProfileNaviTabPromotionType.DEFAULT;
                JsonElement jsonElement = asJsonObject.get("type");
                if (jsonElement != null && Intrinsics.areEqual(jsonElement.getAsString(), "reddot")) {
                    profileNaviTabPromotionType = ProfileNaviTabPromotionType.REDDOT;
                }
                JsonElement jsonElement2 = asJsonObject.get("force_landing");
                if (jsonElement2 != null) {
                    asInt2 = jsonElement2.getAsInt();
                } else {
                    asInt2 = -1;
                }
                JsonElement jsonElement3 = asJsonObject.get("reddot_version");
                if (jsonElement3 != null) {
                    asInt3 = jsonElement3.getAsInt();
                } else {
                    asInt3 = 0;
                }
                Intrinsics.checkNotNull(asString2);
                Intrinsics.checkNotNull(asString);
                Intrinsics.checkNotNull(asString3);
                return new ProfileNaviTabModel(asString2, asString, asString3, profileNaviTabPromotionType, asInt3, asInt2, asInt);
            }
            Intrinsics.checkNotNull(asString2);
            Intrinsics.checkNotNull(asString);
            Intrinsics.checkNotNull(asString3);
            return new ProfileNaviTabModel(asString2, asString, asString3, ProfileNaviTabPromotionType.DEFAULT, 0, -1, asInt);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro136", "c", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return null;
        }
    }
}
