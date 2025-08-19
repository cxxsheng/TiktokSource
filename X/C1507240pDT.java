package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pDT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507240pDT {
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.mob.ev.br.sen22", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075 A[PHI: r3 r9
      0x0075: PHI (r3v5 java.lang.String) = (r3v9 java.lang.String), (r3v10 java.lang.String) binds: [B:31:0x0073, B:29:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r9v2 com.bytedance.android.btm.api.model.BtmItem) = (r9v3 com.bytedance.android.btm.api.model.BtmItem), (r9v4 com.bytedance.android.btm.api.model.BtmItem) binds: [B:31:0x0073, B:29:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:6:0x001d, B:9:0x0025, B:11:0x002d, B:13:0x0033, B:15:0x0039, B:16:0x003d, B:18:0x0043, B:20:0x0054, B:28:0x0067, B:30:0x006f, B:46:0x00a3, B:48:0x00ad, B:50:0x00b3, B:51:0x00b7, B:58:0x00cd, B:59:0x00d0, B:60:0x00d8, B:62:0x00de, B:33:0x0077, B:35:0x007d, B:37:0x0081, B:39:0x0087, B:42:0x0095, B:44:0x009b, B:45:0x009d, B:75:0x0125, B:76:0x0127, B:21:0x0059, B:63:0x00f2, B:67:0x00fb, B:69:0x0101, B:70:0x0109, B:72:0x010f, B:74:0x011b), top: B:103:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00de A[Catch: all -> 0x012b, LOOP:0: B:60:0x00d8->B:62:0x00de, LOOP_END, TryCatch #0 {all -> 0x012b, blocks: (B:6:0x001d, B:9:0x0025, B:11:0x002d, B:13:0x0033, B:15:0x0039, B:16:0x003d, B:18:0x0043, B:20:0x0054, B:28:0x0067, B:30:0x006f, B:46:0x00a3, B:48:0x00ad, B:50:0x00b3, B:51:0x00b7, B:58:0x00cd, B:59:0x00d0, B:60:0x00d8, B:62:0x00de, B:33:0x0077, B:35:0x007d, B:37:0x0081, B:39:0x0087, B:42:0x0095, B:44:0x009b, B:45:0x009d, B:75:0x0125, B:76:0x0127, B:21:0x0059, B:63:0x00f2, B:67:0x00fb, B:69:0x0101, B:70:0x0109, B:72:0x010f, B:74:0x011b), top: B:103:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2 A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:6:0x001d, B:9:0x0025, B:11:0x002d, B:13:0x0033, B:15:0x0039, B:16:0x003d, B:18:0x0043, B:20:0x0054, B:28:0x0067, B:30:0x006f, B:46:0x00a3, B:48:0x00ad, B:50:0x00b3, B:51:0x00b7, B:58:0x00cd, B:59:0x00d0, B:60:0x00d8, B:62:0x00de, B:33:0x0077, B:35:0x007d, B:37:0x0081, B:39:0x0087, B:42:0x0095, B:44:0x009b, B:45:0x009d, B:75:0x0125, B:76:0x0127, B:21:0x0059, B:63:0x00f2, B:67:0x00fb, B:69:0x0101, B:70:0x0109, B:72:0x010f, B:74:0x011b), top: B:103:0x001d }] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.InterfaceC1507200pDP r11, android.view.View r12, com.bytedance.ies.xbridge.model.context.XContextProviderFactory r13, boolean r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1507240pDT.LIZ(X.0pDP, android.view.View, com.bytedance.ies.xbridge.model.context.XContextProviderFactory, boolean):boolean");
    }
}
