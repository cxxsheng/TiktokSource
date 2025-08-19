package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031170cpc {
    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, jSONObject2.get(next));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094 A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:23:0x007c, B:25:0x0080, B:27:0x0084, B:29:0x0088, B:31:0x008e, B:34:0x009b, B:35:0x009e, B:32:0x0094), top: B:63:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:23:0x007c, B:25:0x0080, B:27:0x0084, B:29:0x0088, B:31:0x008e, B:34:0x009b, B:35:0x009e, B:32:0x0094), top: B:63:0x007c }] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r10, org.json.JSONObject r11, org.json.JSONObject r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1031170cpc.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, org.json.JSONObject, org.json.JSONObject, java.lang.String):org.json.JSONObject");
    }
}
