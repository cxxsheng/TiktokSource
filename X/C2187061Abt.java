package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.ProfileNaviCategoryType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Abt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187061Abt {
    public static C2187101Abx LIZ(JsonObject jsonObject) {
        ProfileNaviCategoryType profileNaviCategoryType;
        String asString;
        boolean z;
        String asString2;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            if (jsonObject.has("type")) {
                String asString3 = jsonObject.get("type").getAsString();
                if (Intrinsics.areEqual(asString3, "color_picker")) {
                    profileNaviCategoryType = ProfileNaviCategoryType.COLOR_PICKER;
                } else if (Intrinsics.areEqual(asString3, "collection")) {
                    profileNaviCategoryType = ProfileNaviCategoryType.COLLECTION;
                } else {
                    profileNaviCategoryType = ProfileNaviCategoryType.GRID;
                }
            } else {
                profileNaviCategoryType = ProfileNaviCategoryType.GRID;
            }
            if (jsonObject.has("name")) {
                asString = jsonObject.get("name").getAsString();
            } else {
                asString = "";
            }
            String asString4 = jsonObject.get("key").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
            Intrinsics.checkNotNull(asString);
            String asString5 = jsonObject.get("tab").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString5, "getAsString(...)");
            if (!jsonObject.has("inspiration")) {
                z = true;
            } else {
                z = false;
            }
            C2187101Abx c2187101Abx = new C2187101Abx(asString4, asString, profileNaviCategoryType, asString5, z);
            if (jsonObject.has("color_pickers")) {
                C2187221Ac9 c2187221Ac9 = new C2187221Ac9(null, 15);
                Iterator<JsonElement> it = jsonObject.get("color_pickers").getAsJsonArray().iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    JsonObject asJsonObject = it.next().getAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                    C2187201Ac7 c2187201Ac7LIZ = C2187111Aby.LIZ(asJsonObject);
                    if (c2187201Ac7LIZ != null) {
                        c2187221Ac9.LIZ.add(c2187201Ac7LIZ);
                    }
                }
                Intrinsics.checkNotNullParameter(c2187101Abx.LIZ, "<set-?>");
                c2187101Abx.LJI = c2187221Ac9;
            }
            if (jsonObject.has("color_tab")) {
                JsonObject asJsonObject2 = jsonObject.get("color_tab").getAsJsonObject();
                C2187221Ac9 c2187221Ac92 = new C2187221Ac9(null, 15);
                Iterator<JsonElement> it2 = asJsonObject2.get("candidates").getAsJsonArray().iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    JsonObject asJsonObject3 = it2.next().getAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue(asJsonObject3, "getAsJsonObject(...)");
                    C2187201Ac7 c2187201Ac7LIZ2 = C2187111Aby.LIZ(asJsonObject3);
                    if (c2187201Ac7LIZ2 != null) {
                        c2187221Ac92.LIZ.add(c2187201Ac7LIZ2);
                    }
                }
                Iterator<JsonElement> it3 = asJsonObject2.get("tabs").getAsJsonArray().iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    JsonElement next = it3.next();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(next.getAsJsonObject().get("name").getAsString(), next.getAsJsonObject().get("key").getAsString());
                    c2187221Ac92.LIZIZ = linkedHashMap;
                }
                Intrinsics.checkNotNullParameter(c2187101Abx.LIZ, "<set-?>");
                c2187101Abx.LJI = c2187221Ac92;
            }
            if (jsonObject.has("inspiration")) {
                Iterator<JsonElement> it4 = jsonObject.get("inspiration").getAsJsonArray().iterator();
                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                while (it4.hasNext()) {
                    JsonObject asJsonObject4 = it4.next().getAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue(asJsonObject4, "getAsJsonObject(...)");
                    C2186131AaO c2186131AaOLIZ = C1017500cTZ.LIZ(asJsonObject4, c2187101Abx);
                    if (c2186131AaOLIZ != null) {
                        c2187101Abx.LJII.add(c2186131AaOLIZ);
                    }
                }
            }
            if (jsonObject.has("group") && (asString2 = jsonObject.get("group").getAsString()) != null && asString2.length() != 0) {
                c2187101Abx.LJIIIIZZ = asString2;
            }
            if (jsonObject.has(MiPushMessage.KEY_EXTRA)) {
                JsonObject asJsonObject5 = new JsonParser().parse(jsonObject.get(MiPushMessage.KEY_EXTRA).getAsString()).getAsJsonObject();
                JsonElement jsonElement = asJsonObject5.get("resets");
                if (jsonElement != null) {
                    String asString6 = jsonElement.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString6, "getAsString(...)");
                    List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) asString6, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    Intrinsics.checkNotNullParameter(listSplit$default, "<set-?>");
                    c2187101Abx.LJIIJ = listSplit$default;
                }
                JsonElement jsonElement2 = asJsonObject5.get("sync_color_picker");
                if (jsonElement2 != null) {
                    String asString7 = jsonElement2.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString7, "getAsString(...)");
                    List<String> listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) asString7, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    Intrinsics.checkNotNullParameter(listSplit$default2, "<set-?>");
                    c2187101Abx.LJIILIIL = listSplit$default2;
                }
                JsonElement jsonElement3 = asJsonObject5.get("ignores");
                if (jsonElement3 != null) {
                    String asString8 = jsonElement3.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString8, "getAsString(...)");
                    List<String> listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) asString8, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    Intrinsics.checkNotNullParameter(listSplit$default3, "<set-?>");
                    c2187101Abx.LJIIJJI = listSplit$default3;
                }
                JsonElement jsonElement4 = asJsonObject5.get("edit_ignores");
                if (jsonElement4 != null) {
                    String asString9 = jsonElement4.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString9, "getAsString(...)");
                    List<String> listSplit$default4 = StringsKt__StringsKt.split$default((CharSequence) asString9, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    Intrinsics.checkNotNullParameter(listSplit$default4, "<set-?>");
                    c2187101Abx.LJIIL = listSplit$default4;
                }
            }
            if (jsonObject.has("cancellable")) {
                c2187101Abx.LJIILJJIL = jsonObject.get("cancellable").getAsBoolean();
            }
            return c2187101Abx;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro251", "c", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return null;
        }
    }
}
