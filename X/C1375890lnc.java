package X;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375890lnc {
    public static final HashMap<String, String> LIZ;

    static {
        HashMap<String, String> map = new HashMap<>();
        map.put("CompressResourceNode", "compress_cost");
        map.put("UploadResourceNode", "upload_source_cost");
        map.put("SyncRequestResultNode", "request_cost");
        map.put("AsyncRequestResultNode", "async_request_cost");
        map.put("PollResultNode", "poll_cost");
        map.put("CheckSecurityNode", "security_cost");
        map.put("DownloadResourceNode", "download_cost");
        map.put("LocalCompileNode", "blend_cost");
        map.put("RequestSplitNode", "split_request_total_cost");
        map.put("LoadGeckoResourceNode", "gecko_load_js_cost");
        LIZ = map;
    }

    public static HashMap LIZ(HashMap params) {
        HashMap<String, String> toReplacedKeys = LIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(toReplacedKeys, "toReplacedKeys");
        HashMap map = new HashMap();
        Set<Map.Entry> setEntrySet = params.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            String str = toReplacedKeys.get(entry.getKey());
            if (str != null && str.length() != 0) {
                map.put(str, entry.getValue());
            } else {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    public static void LIZIZ(HashMap params) {
        HashMap<String, String> toReplacedKeys = LIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(toReplacedKeys, "toReplacedKeys");
        HashMap map = new HashMap();
        Set<Map.Entry> setEntrySet = params.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            String str = toReplacedKeys.get(entry.getKey());
            if (str != null && str.length() != 0) {
                map.put(str, entry.getValue());
            }
        }
        params.putAll(map);
    }
}
