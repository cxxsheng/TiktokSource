package X;

import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nB9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428920nB9 implements C07VH, C17I1 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17I1
    public final C1428930nBA getCurrentLinkMicState() {
        JsonObject jsonObject;
        IDataProvider iDataProviderLIZ = C1428430nAM.LIZ(IStateObservingService.StaticState.Linkmic.LIZIZ.getKeyString());
        Object objLIZJ = null;
        if (iDataProviderLIZ != null) {
            objLIZJ = iDataProviderLIZ.LIZJ();
        }
        if ((objLIZJ instanceof JsonObject) && (jsonObject = (JsonObject) objLIZJ) != null) {
            return new C1428930nBA(LIZ(jsonObject));
        }
        return new C1428930nBA(new JsonObject());
    }

    public static JsonObject LIZ(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (jsonElement instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                if (jsonPrimitive.isNumber()) {
                    if (jsonPrimitive.getAsLong() <= 2147483647L && jsonPrimitive.getAsLong() >= -2147483647L) {
                        jsonObject2.add((String) entry.getKey(), jsonElement);
                    } else {
                        jsonObject2.add((String) entry.getKey(), new JsonPrimitive(jsonPrimitive.getAsString()));
                    }
                } else {
                    jsonObject2.add((String) entry.getKey(), (JsonElement) entry.getValue());
                }
            } else if (jsonElement instanceof JsonObject) {
                jsonObject2.add((String) entry.getKey(), LIZ((JsonObject) jsonElement));
            } else {
                jsonObject2.add((String) entry.getKey(), (JsonElement) entry.getValue());
            }
        }
        return jsonObject2;
    }
}
