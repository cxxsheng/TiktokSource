package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C717902kQ {
    public static final void LIZ(JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        try {
            synchronized (jsonObject) {
                String strC = O.C(" signature: ", jsonObject.get("signature").getAsString());
                Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.get("strategy_set").getAsJsonObject().entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    JsonObject asJsonObject = ((JsonElement) entry.getValue()).getAsJsonObject();
                    if (!asJsonObject.has("sub_signature")) {
                        String strMd5Hex = DigestUtils.md5Hex(((JsonElement) entry.getValue()).toString());
                        Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
                        String string = StringsKt__StringsKt.trim((CharSequence) strMd5Hex).toString();
                        new StringBuilder();
                        strC = O.C(strC, "; ", (String) entry.getKey(), ", calculate sub_signature: ", string);
                        asJsonObject.addProperty("sub_signature", string);
                    } else {
                        new StringBuilder();
                        strC = O.C(strC, "; ", (String) entry.getKey(), ", sub_signature: ", asJsonObject.get("sub_signature").getAsString());
                    }
                }
                jsonObject.toString();
            }
            Result.m1866constructorimpl(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rul.UtilsKt", "calculateSignature", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LIZIZ(JsonArray array, Function1<? super JsonObject, Unit> action) {
        Intrinsics.checkNotNullParameter(array, "array");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<JsonElement> it = array.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next.isJsonObject()) {
                JsonObject asJsonObject = next.getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                LIZJ(asJsonObject, action);
            } else if (next.isJsonArray()) {
                JsonArray asJsonArray = next.getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                LIZIZ(asJsonArray, action);
            }
        }
    }

    public static final void LIZJ(JsonObject obj, Function1<? super JsonObject, Unit> action) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(action, "action");
        Set<Map.Entry<String, JsonElement>> setEntrySet = obj.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((String) entry.getKey()).equals("cel") && ((JsonElement) entry.getValue()).isJsonPrimitive() && ((JsonElement) entry.getValue()).getAsJsonPrimitive().isString()) {
                z = true;
            } else if (((JsonElement) entry.getValue()).isJsonObject()) {
                JsonObject asJsonObject = ((JsonElement) entry.getValue()).getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                LIZJ(asJsonObject, action);
            } else if (((JsonElement) entry.getValue()).isJsonArray()) {
                JsonArray asJsonArray = ((JsonElement) entry.getValue()).getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                LIZIZ(asJsonArray, action);
            }
        }
        if (z) {
            action.invoke(obj);
        }
    }
}
