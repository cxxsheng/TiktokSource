package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017500cTZ {
    public static C2186131AaO LIZ(JsonObject jsonObject, C2187101Abx category) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(category, "category");
        try {
            String asString = jsonObject.get("key").getAsString();
            String asString2 = jsonObject.get("thumbnail").getAsString();
            ArrayList arrayList = new ArrayList();
            if (jsonObject.has("show_uids")) {
                JsonArray asJsonArray = jsonObject.get("show_uids").getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                Iterator it = CollectionsKt___CollectionsKt.toList(asJsonArray).iterator();
                while (it.hasNext()) {
                    String asString3 = ((JsonElement) it.next()).getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
                    arrayList.add(asString3);
                }
            }
            Intrinsics.checkNotNull(asString);
            Intrinsics.checkNotNull(asString2);
            return new C2186131AaO(asString, asString2, category, arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro237", "c", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return null;
        }
    }
}
