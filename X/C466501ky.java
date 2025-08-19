package X;

import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C466501ky implements InterfaceC466601kz {
    public final ConcurrentHashMap<String, JsonElement> LIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC466601kz
    public final JsonObject LIZ(List<String> params) {
        JsonElement jsonTree;
        Intrinsics.checkNotNullParameter(params, "params");
        JsonObject jsonObject = new JsonObject();
        for (String key : params) {
            Intrinsics.checkNotNullParameter(key, "key");
            boolean z = C1486720ogN.LJ;
            if (!z || (jsonTree = this.LIZ.get(key)) == null) {
                Gson gson = C937190aO2.LIZ;
                Object objLIZLLL = C937180aO1.LIZLLL(key);
                if (objLIZLLL != null) {
                    if (objLIZLLL instanceof JSONObject) {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
                    } else if (objLIZLLL instanceof JSONArray) {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01kx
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
                    if (z && jsonTree != null) {
                        this.LIZ.put(key, jsonTree);
                    }
                } else {
                    jsonTree = null;
                }
            }
            jsonObject.add(key, jsonTree);
        }
        return jsonObject;
    }
}
