package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01l2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C466901l2 {
    public static final JsonElement LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Gson gson = GsonHelper.get();
        Gson gson2 = C937190aO2.LIZ;
        Object objLIZLLL = C937180aO1.LIZLLL(key);
        if (objLIZLLL != null) {
            if (objLIZLLL instanceof JSONObject) {
                return GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
            }
            if (objLIZLLL instanceof JSONArray) {
                return GsonProtectorUtils.toJsonTree(gson, GsonProtectorUtils.fromJson(gson, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01l3
                }.getType()));
            }
            if (objLIZLLL instanceof Boolean) {
                if (((Boolean) objLIZLLL).booleanValue()) {
                    return GsonProtectorUtils.toJsonTree(gson, 1);
                }
                return GsonProtectorUtils.toJsonTree(gson, 0);
            }
            return GsonProtectorUtils.toJsonTree(gson, objLIZLLL);
        }
        return null;
    }

    public static final List<Pair<String, JsonElement>> LIZIZ(List<String> keys) {
        JsonElement jsonTree;
        Intrinsics.checkNotNullParameter(keys, "keys");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : keys) {
            Gson gson = C937190aO2.LIZ;
            Object objLIZLLL = C937180aO1.LIZLLL(str);
            Gson gson2 = GsonHelper.get();
            if (objLIZLLL != null) {
                if (objLIZLLL instanceof JSONObject) {
                    jsonTree = GsonProtectorUtils.toJsonTree(gson2, GsonProtectorUtils.fromJson(gson2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
                } else if (objLIZLLL instanceof JSONArray) {
                    jsonTree = GsonProtectorUtils.toJsonTree(gson2, GsonProtectorUtils.fromJson(gson2, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<? extends Object>>() { // from class: X.01l4
                    }.getType()));
                } else if (objLIZLLL instanceof Boolean) {
                    if (((Boolean) objLIZLLL).booleanValue()) {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson2, 1);
                    } else {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson2, 0);
                    }
                } else {
                    jsonTree = GsonProtectorUtils.toJsonTree(gson2, objLIZLLL);
                }
                if (jsonTree != null) {
                    arrayList.add(new Pair(str, jsonTree));
                }
            }
            arrayList2.add(str);
        }
        return arrayList;
    }
}
