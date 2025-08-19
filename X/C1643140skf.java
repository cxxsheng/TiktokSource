package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0skf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643140skf {
    public static final C1643130ske LIZLLL = new InterfaceC21095917aE<C1643140skf>() { // from class: X.0ske
        @Override // X.InterfaceC21095917aE
        public final boolean LIZ() {
            return true;
        }

        @Override // X.InterfaceC21095917aE
        public final boolean LIZIZ(KClass<?> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(C1643140skf.class));
        }

        @Override // X.InterfaceC21095917aE
        public final JsonObject LIZJ(Object obj, C21095717aC context) {
            C1643140skf obj2 = (C1643140skf) obj;
            Intrinsics.checkNotNullParameter(obj2, "obj");
            Intrinsics.checkNotNullParameter(context, "context");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("status_code", Integer.valueOf(obj2.LIZJ()));
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(Json.getGson(), obj2.LIZIZ());
            Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
            jsonObject.add("header", jsonTree);
            C1643120skd c1643120skdLIZ = obj2.LIZ();
            if (c1643120skdLIZ != null) {
                jsonObject.add("body", context.LIZIZ(c1643120skdLIZ));
            }
            return jsonObject;
        }

        @Override // X.InterfaceC21095917aE
        public final Object LIZLLL(KClass type, JsonObject jsonObject, C21095717aC context) {
            JsonObject asJsonObject;
            C1643120skd c1643120skd;
            JsonObject asJsonObject2;
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Intrinsics.checkNotNullParameter(context, "context");
            C1643140skf c1643140skf = new C1643140skf();
            JsonElement jsonElement = jsonObject.get("zd");
            if (jsonElement != null) {
                c1643140skf.LJFF(jsonElement.getAsInt());
            }
            JsonElement jsonElement2 = jsonObject.get("headers");
            if (jsonElement2 != null && (asJsonObject2 = jsonElement2.getAsJsonObject()) != null) {
                Set<String> setKeySet = asJsonObject2.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                for (String str : setKeySet) {
                    Map<String, String> mapLIZIZ = c1643140skf.LIZIZ();
                    JsonElement jsonElement3 = asJsonObject2.get(str);
                    Intrinsics.checkNotNull(jsonElement3);
                    mapLIZIZ.put(str, jsonElement3.getAsString());
                }
            }
            JsonElement jsonElement4 = jsonObject.get("body");
            if (jsonElement4 != null && (asJsonObject = jsonElement4.getAsJsonObject()) != null && (c1643120skd = (C1643120skd) context.LIZ(asJsonObject, Reflection.getOrCreateKotlinClass(C1643120skd.class))) != null) {
                c1643140skf.LIZLLL(c1643120skd);
            }
            return c1643140skf;
        }

        @Override // X.InterfaceC21095917aE
        public final void LJ(C1643250skq c1643250skq, Object obj, C21095717aC context) {
            C1643140skf obj2 = (C1643140skf) obj;
            Intrinsics.checkNotNullParameter(c1643250skq, "<this>");
            Intrinsics.checkNotNullParameter(obj2, "obj");
            Intrinsics.checkNotNullParameter(context, "context");
            c1643250skq.LIZJ(obj2.LIZJ(), 1);
            for (Map.Entry<String, String> entry : obj2.LIZIZ().entrySet()) {
                C1643250skq c1643250skq2 = new C1643250skq(c1643250skq.LIZ);
                c1643250skq2.LIZLLL(1, entry.getKey());
                c1643250skq2.LIZLLL(2, entry.getValue());
                C21251717zM c21251717zMLIZ = c1643250skq2.LIZ(2);
                if (!c1643250skq.LIZ || c21251717zMLIZ.LIZLLL()) {
                    ((ArrayList) c1643250skq.LIZIZ).add(c21251717zMLIZ);
                }
            }
            C1643120skd c1643120skdLIZ = obj2.LIZ();
            if (c1643120skdLIZ != null) {
                context.LIZJ(c1643250skq, c1643120skdLIZ);
            }
        }
    };

    @SerializedName("status_code")
    public int LIZ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("headers")
    public Map<String, String> LIZIZ = new LinkedHashMap();

    @SerializedName("body")
    public C1643120skd LIZJ;

    public final C1643120skd LIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(C1643120skd c1643120skd) {
        this.LIZJ = c1643120skd;
    }

    public final void LJFF(int i) {
        this.LIZ = i;
    }

    public final void LJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZIZ = map;
    }
}
