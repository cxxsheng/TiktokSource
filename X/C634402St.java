package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Single;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02St, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C634402St implements InterfaceC1643230sko, C07VH {
    public final Gson a = GsonHelper.get();
    public final ConcurrentHashMap<String, JsonElement> b = new ConcurrentHashMap<>();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643230sko
    public final Single<C634502Su> getClientSettingList(List<? extends InterfaceC21126317f8> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (InterfaceC21126317f8 interfaceC21126317f8 : params) {
            linkedHashMap.put(interfaceC21126317f8.getKey(), LIZ(interfaceC21126317f8.getType(), interfaceC21126317f8.getKey()));
        }
        Single<C634502Su> singleJust = Single.just(new Object(linkedHashMap) { // from class: X.02Su

            @SerializedName("setting_map")
            public final Map<String, C634602Sv> LIZ;

            {
                Intrinsics.checkNotNullParameter(linkedHashMap, "settingMap");
                this.LIZ = linkedHashMap;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    @Override // X.InterfaceC1643230sko
    public final Single<C634602Sv> getClientSettingAsync(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Single<C634602Sv> singleJust = Single.just(LIZ(i, key));
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.02Sv] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.02Sv] */
    public final C634602Sv LIZ(final int i, String str) {
        final JsonElement INSTANCE;
        final JsonElement jsonElement = this.b.get(str);
        if (jsonElement != null) {
            JsonNull INSTANCE2 = JsonNull.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(INSTANCE2, "INSTANCE");
            if (!Intrinsics.areEqual(jsonElement, INSTANCE2)) {
                return new Object(i, jsonElement) { // from class: X.02Sv

                    @SerializedName("type")
                    public final int LIZ;

                    @SerializedName("data")
                    public final Object LIZIZ;

                    {
                        Intrinsics.checkNotNullParameter(jsonElement, "data");
                        this.LIZ = i;
                        this.LIZIZ = jsonElement;
                    }
                };
            }
        }
        Gson gson = C937190aO2.LIZ;
        Object objLIZLLL = C937180aO1.LIZLLL(str);
        if (objLIZLLL != null) {
            if (!(objLIZLLL instanceof JSONObject) && !(objLIZLLL instanceof JSONArray)) {
                if (objLIZLLL instanceof Boolean) {
                    if (((Boolean) objLIZLLL).booleanValue()) {
                        INSTANCE = GsonProtectorUtils.toJsonTree(this.a, 1);
                    } else {
                        INSTANCE = GsonProtectorUtils.toJsonTree(this.a, 0);
                    }
                } else {
                    INSTANCE = GsonProtectorUtils.toJsonTree(this.a, objLIZLLL);
                }
            } else {
                INSTANCE = GsonProtectorUtils.parse(new JsonParser(), objLIZLLL.toString());
            }
            Intrinsics.checkNotNull(INSTANCE);
        } else {
            INSTANCE = JsonNull.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
        }
        this.b.put(str, INSTANCE);
        return new Object(i, INSTANCE) { // from class: X.02Sv

            @SerializedName("type")
            public final int LIZ;

            @SerializedName("data")
            public final Object LIZIZ;

            {
                Intrinsics.checkNotNullParameter(INSTANCE, "data");
                this.LIZ = i;
                this.LIZIZ = INSTANCE;
            }
        };
    }
}
