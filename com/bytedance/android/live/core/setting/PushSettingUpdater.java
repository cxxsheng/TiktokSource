package com.bytedance.android.live.core.setting;

import X.C937920aPD;
import Y.AConsumerS109S0100000_22;
import android.text.TextUtils;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PushSettingUpdater {
    public static JsonObject LIZ;
    public static Disposable LIZIZ;

    @JvmStatic
    public static final void LIZ(final JsonObject jsonObject, final String scene) {
        JsonElement jsonElement;
        String asString;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (jsonObject == null || (jsonElement = jsonObject.get("_full_setting")) == null || !jsonElement.isJsonObject()) {
            return;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (asJsonObject.size() == 0) {
            return;
        }
        JsonElement jsonElement2 = jsonObject.get("setting_update_mode");
        if (jsonElement2 != null) {
            asString = jsonElement2.getAsString();
        } else {
            asString = null;
        }
        if (Intrinsics.areEqual(asString, "full")) {
            return;
        }
        Disposable disposable = LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZIZ = Single.just(asJsonObject).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) new Function1<JsonObject, Unit>() { // from class: com.bytedance.android.live.core.setting.PushSettingUpdater$checkDiff$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonObject jsonObject2) throws JSONException {
                String asString2;
                JsonObject jsonObject3 = jsonObject2;
                Intrinsics.checkNotNull(jsonObject3);
                GsonMap gsonMapLJIIIIZZ = UtilsKt.LJIIIIZZ(jsonObject3);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : gsonMapLJIIIIZZ.LIZLLL()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set setKeySet = linkedHashMap.keySet();
                Map<String, Object> mapLJFF = SettingIncStrategy.LIZ.LIZ.LIZ.LJFF();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, Object> entry2 : mapLJFF.entrySet()) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(entry2.getKey(), "__origin_Type__", false, 2, null)) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Set setKeySet2 = new HashMap(linkedHashMap2).keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                int size = setKeySet.size();
                int size2 = setKeySet2.size();
                JsonElement jsonElement3 = jsonObject.get("log_id");
                if (jsonElement3 == null || (asString2 = jsonElement3.getAsString()) == null) {
                    asString2 = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check diff, server full setting count is ");
                sb.append(size);
                sb.append(", current setting count is ");
                sb.append(size2);
                sb.append(", logId: ");
                sb.append(asString2);
                C937920aPD.LIZ(StringBuilderCache.release(sb));
                Set setSubtract = CollectionsKt___CollectionsKt.subtract(setKeySet2, setKeySet);
                Set setSubtract2 = CollectionsKt___CollectionsKt.subtract(setKeySet, setKeySet2);
                if (size != size2 || (!setSubtract.isEmpty()) || (!setSubtract2.isEmpty())) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Scene.SCENE_SERVICE, scene);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("log_id", asString2);
                    jSONObject2.put("local_key_count", size2);
                    jSONObject2.put("remote_key_count", size);
                    jSONObject2.put("local_only", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, setSubtract));
                    jSONObject2.put("remote_only", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, setSubtract2));
                    LiveTracingMonitor.LJ("ttlive_setting_update_exist_diff", LiveTracingMonitor.EventModule.LIVE_MESSAGE, jSONObject, new JSONObject(), jSONObject2);
                }
                return Unit.INSTANCE;
            }
        }, 5), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(33), 5));
    }
}
