package cn.ever.cloud.network_impl;

import cn.ever.cloud.network.entity.NUploadChunkRequest;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DataConverterKt {
    public static final Map<String, String> toQueryMap(NUploadChunkRequest toQueryMap) {
        Intrinsics.checkNotNullParameter(toQueryMap, "$this$toQueryMap");
        HashMap map = new HashMap();
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(new Gson(), toQueryMap);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "Gson().toJsonTree(this)");
        for (Map.Entry<String, JsonElement> entry : jsonTree.getAsJsonObject().entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "it.key");
            JsonElement value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "it.value");
            String asString = value.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "it.value.asString");
            map.put(key, asString);
        }
        return map;
    }
}
