package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pDN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507180pDN {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZIZ(Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            try {
                Object value = entry.getValue();
                if (value instanceof Long) {
                    jSONObject.put(str, ((Number) value).longValue());
                } else if (value instanceof Float) {
                    jSONObject.put(str, ((Number) value).floatValue());
                } else if (value instanceof Integer) {
                    jSONObject.put(str, ((Number) value).intValue());
                } else if (value instanceof Double) {
                    jSONObject.put(str, ((Number) value).doubleValue());
                } else if (value instanceof String) {
                    jSONObject.put(str, value);
                } else if (value instanceof Boolean) {
                    jSONObject.put(str, ((Boolean) value).booleanValue());
                } else if (value instanceof JSONObject) {
                    jSONObject.put(str, value);
                } else if (value instanceof JSONArray) {
                    jSONObject.put(str, value);
                } else if (value instanceof Map) {
                    jSONObject.put(str, LIZIZ((Map) value));
                } else if (value instanceof List) {
                    ConvertUtils.INSTANCE.getClass();
                    jSONObject.put(str, ConvertUtils.LIZIZ(0, (List) value));
                } else if (value == null) {
                    jSONObject.put(str, JSONObject.NULL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.br.com.ut.sen22", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZ(e);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:6:0x001a, B:9:0x0022, B:11:0x002a, B:14:0x0031, B:16:0x0037, B:18:0x004d, B:20:0x0053, B:21:0x0057, B:23:0x0065, B:24:0x0068, B:25:0x0070, B:27:0x0076, B:41:0x00c0, B:42:0x00c2, B:29:0x008d, B:33:0x0096, B:35:0x009c, B:36:0x00a4, B:38:0x00aa, B:40:0x00b6), top: B:67:0x001a }] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.InterfaceC1507200pDP r8, android.view.View r9, com.bytedance.ies.xbridge.model.context.XContextProviderFactory r10, boolean r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1507180pDN.LIZ(X.0pDP, android.view.View, com.bytedance.ies.xbridge.model.context.XContextProviderFactory, boolean):boolean");
    }
}
