package X;

import com.bytedance.android.live.revenue.platform.network.api.dsl.ContentType;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ski, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643170ski extends AbstractC1649920svb {
    public final Map<String, String> LJ = new LinkedHashMap();
    public final Map<String, List<String>> LJFF = new LinkedHashMap();
    public JsonObject LJI;

    public C1643170ski() {
        ContentType contentType = ContentType.APPLICATION_JSON;
    }

    public static void LIZJ(C1643170ski c1643170ski, Object body) {
        JsonObject jsonObject;
        ContentType contentType = ContentType.APPLICATION_JSON;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        int i = C774010UHs.LIZ[contentType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalArgumentException("please use field instead");
        }
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(Json.getGson(), body);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
        if ((jsonTree instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree) != null) {
            c1643170ski.LJI = jsonObject;
            return;
        }
        throw new IllegalArgumentException("invalid body, please use object instead");
    }
}
