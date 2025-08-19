package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Abs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187051Abs {
    public static C2187081Abv LIZIZ(JsonObject jsonObject) {
        String asString = jsonObject.get("category_key").getAsString();
        JsonElement jsonElement = jsonObject.get("color_picker");
        if (jsonElement != null) {
            try {
                C2187081Abv c2187081Abv = new C2187081Abv(null, null, false, 31);
                c2187081Abv.LIZ = asString;
                c2187081Abv.LIZIZ = (C2187191Ac6) new Gson().fromJson(jsonElement.toString(), C2187191Ac6.class);
                return c2187081Abv;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro56", "pacol", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        JsonElement jsonElement2 = jsonObject.get("pure_color_picker");
        if (jsonElement2 == null) {
            return null;
        }
        try {
            C2187081Abv c2187081Abv2 = new C2187081Abv(null, null, false, 31);
            c2187081Abv2.LIZ = asString;
            c2187081Abv2.LIZIZ = (C2187191Ac6) new Gson().fromJson(jsonElement2.toString(), C2187191Ac6.class);
            JsonElement jsonElement3 = jsonObject.get("gradient_color_picker");
            if (jsonElement3 != null) {
                Object objFromJson = new Gson().fromJson(jsonElement3.toString(), C2187191Ac6.class);
                C2187191Ac6 c2187191Ac6 = (C2187191Ac6) objFromJson;
                c2187191Ac6.getClass();
                c2187191Ac6.LJFF = "gradient";
                c2187081Abv2.LIZJ = (C2187191Ac6) objFromJson;
            }
            JsonElement jsonElement4 = jsonObject.get("select_color_picker");
            if (jsonElement4 != null) {
                Object objFromJson2 = new Gson().fromJson(jsonElement4.toString(), C2187191Ac6.class);
                C2187191Ac6 c2187191Ac62 = (C2187191Ac6) objFromJson2;
                c2187191Ac62.getClass();
                c2187191Ac62.LJFF = "select";
                c2187081Abv2.LIZLLL = (C2187191Ac6) objFromJson2;
            }
            return c2187081Abv2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.log1.mo.pro56", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static C2187141Ac1 LIZ(InterfaceC2186311Aag naviEffect, InterfaceC2187131Ac0 category, Map categoryMap) {
        JsonObject asJsonObject;
        ArrayList<InterfaceC2186311Aag> effects;
        InterfaceC2186311Aag next;
        ArrayList<C2186131AaO> arrayListLIZ;
        C2186131AaO next2;
        Intrinsics.checkNotNullParameter(naviEffect, "naviEffect");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(categoryMap, "categoryMap");
        try {
            JsonElement jsonElement = new JsonParser().parse(naviEffect.LIZ().getExtra());
            int asInt = 0;
            if (!jsonElement.isJsonObject() || !jsonElement.getAsJsonObject().has("collection")) {
                asJsonObject = new JsonParser().parse(naviEffect.LIZ().getSdk_extra()).getAsJsonObject();
            } else {
                asJsonObject = new JsonParser().parse(jsonElement.getAsJsonObject().getAsJsonPrimitive("collection").getAsString()).getAsJsonObject();
            }
            String asString = "";
            if (true ^ naviEffect.LIZ().getIcon_url().getUrl_list().isEmpty()) {
                asString = (String) CollectionsKt___CollectionsKt.first((List) naviEffect.LIZ().getIcon_url().getUrl_list());
            } else if (asJsonObject.has("thumbnail")) {
                asString = asJsonObject.get("thumbnail").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            }
            if (asJsonObject.has("resetType")) {
                asInt = asJsonObject.get("resetType").getAsInt();
            }
            C2187141Ac1 c2187141Ac1 = new C2187141Ac1(naviEffect.getKey(), asString, category, naviEffect.LIZ(), asInt);
            Iterator<JsonElement> it = asJsonObject.getAsJsonArray("items").iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                JsonObject asJsonObject2 = it.next().getAsJsonObject();
                if (asJsonObject2.has("inspiration_key")) {
                    String asString2 = asJsonObject2.get("category_key").getAsString();
                    String asString3 = asJsonObject2.get("inspiration_key").getAsString();
                    InterfaceC2187131Ac0 interfaceC2187131Ac0 = (InterfaceC2187131Ac0) categoryMap.get(asString2);
                    if (interfaceC2187131Ac0 != null && (arrayListLIZ = interfaceC2187131Ac0.LIZ()) != null) {
                        Iterator<C2186131AaO> it2 = arrayListLIZ.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (Intrinsics.areEqual(next2.LIZ, asString3)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        C2186131AaO c2186131AaO = next2;
                        if (c2186131AaO != null) {
                            c2187141Ac1.LJI.add(c2186131AaO);
                        }
                    }
                } else if (asJsonObject2.has("sticker_id")) {
                    String asString4 = asJsonObject2.get("category_key").getAsString();
                    String asString5 = asJsonObject2.get("sticker_id").getAsString();
                    InterfaceC2187131Ac0 interfaceC2187131Ac02 = (InterfaceC2187131Ac0) categoryMap.get(asString4);
                    if (interfaceC2187131Ac02 != null && (effects = interfaceC2187131Ac02.getEffects()) != null) {
                        Iterator<InterfaceC2186311Aag> it3 = effects.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (Intrinsics.areEqual(next.getKey(), asString5)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        InterfaceC2186311Aag interfaceC2186311Aag = next;
                        if (interfaceC2186311Aag != null) {
                            c2187141Ac1.LJFF.add(interfaceC2186311Aag);
                        }
                    }
                }
                Intrinsics.checkNotNull(asJsonObject2);
                C2187081Abv c2187081AbvLIZIZ = LIZIZ(asJsonObject2);
                if (c2187081AbvLIZIZ != null) {
                    c2187141Ac1.LJII.add(c2187081AbvLIZIZ);
                }
            }
            return c2187141Ac1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro56", "cfocol5", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return null;
        }
    }
}
