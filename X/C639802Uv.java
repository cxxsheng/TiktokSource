package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02Uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C639802Uv {
    public static final void LIZ(XBridgeMethod.Callback callback, int i, String msg, JSONObject data) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", Integer.valueOf(i));
        linkedHashMap.put("msg", msg);
        if (i == 1) {
            linkedHashMap.put("data", data);
        } else {
            linkedHashMap.put("data", C01ZO.LIZIZ(data));
        }
        callback.invoke(linkedHashMap);
    }
}
