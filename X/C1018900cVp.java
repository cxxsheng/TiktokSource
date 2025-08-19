package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0cVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018900cVp {
    public static final JsonObject LIZ(Map<String, ? extends Object> map, Function1<? super Map<String, Object>, Unit> function1) {
        if (map != null) {
            Gson gson = HostServiceUtilsKt.LJJLI().getGson();
            Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
            if (function1 != null) {
                function1.invoke(mutableMap);
            }
            return GsonProtectorUtils.toJsonTree(gson, mutableMap).getAsJsonObject();
        }
        return null;
    }
}
