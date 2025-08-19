package X;

import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.AnnieParamUtil;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0nAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428440nAN implements IDataProvider<JsonObject> {
    public static final Boolean a = new SSettingKey<Boolean>() { // from class: X.0OpF
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public static final ConcurrentHashMap<String, Pair<JsonElement, Boolean>> b = new ConcurrentHashMap<>();

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
        return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* bridge */ /* synthetic */ JsonObject LIZJ() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
        return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final IDataProvider<JsonObject> LJFF() {
        return this;
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final char LJI() {
        return ':';
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final String key() {
        return IStateObservingService.StaticState.Setting.LIZIZ.getKeyString();
    }

    static {
        SettingIncStrategy.LIZ(new InterfaceC937890aPA() { // from class: X.0nAO
            @Override // X.InterfaceC937890aPA
            public final void onSuccess() {
                C1428440nAN.b.clear();
                AnnieParamUtil.LIZJ.clear();
            }
        });
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final JsonElement LIZ(String key) {
        JsonElement jsonTree;
        Pair<JsonElement, Boolean> pair;
        Intrinsics.checkNotNullParameter(key, "key");
        JsonObject jsonObject = new JsonObject();
        for (String str : CollectionsKt___CollectionsKt.asSequence(StringsKt__StringsKt.split$default((CharSequence) key, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null))) {
            Boolean bool = a;
            if (bool.booleanValue() && (pair = b.get(str)) != null) {
                jsonTree = pair.getFirst();
            } else {
                Gson gson = GsonHelper.get();
                Gson gson2 = C937190aO2.LIZ;
                Object objLIZLLL = C937180aO1.LIZLLL(str);
                boolean z = true;
                if (objLIZLLL != null) {
                    if (objLIZLLL instanceof JSONObject) {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
                    } else if (objLIZLLL instanceof JSONArray) {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01iw
                        }.getType()));
                    } else if (objLIZLLL instanceof Boolean) {
                        if (((Boolean) objLIZLLL).booleanValue()) {
                            jsonTree = GsonProtectorUtils.toJsonTree(gson, 1);
                        } else {
                            jsonTree = GsonProtectorUtils.toJsonTree(gson, 0);
                        }
                    } else {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson, objLIZLLL);
                    }
                } else {
                    jsonTree = null;
                }
                if (bool.booleanValue()) {
                    ConcurrentHashMap<String, Pair<JsonElement, Boolean>> concurrentHashMap = b;
                    if (jsonTree != null) {
                        z = false;
                    }
                    concurrentHashMap.put(str, TuplesKt.to(jsonTree, Boolean.valueOf(z)));
                }
            }
            jsonObject.add(str, jsonTree);
        }
        return jsonObject;
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final JsonElement getValueByKey(String key, String url) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        return LIZ(key);
    }
}
