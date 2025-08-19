package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0fx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151110fx4 implements XBridgeMethod.Callback {
    public final XBridgeMethod.Callback LIZ;

    public C1151110fx4(XBridgeMethod.Callback callback) {
        this.LIZ = callback;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
    public final void invoke(Map<String, Object> map) {
        String key;
        if (C1151120fx5.LIZ <= 3) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key: ");
                Object value = null;
                if (entry != null) {
                    key = entry.getKey();
                } else {
                    key = null;
                }
                sb.append(key);
                sb.append(" value : ");
                if (entry != null) {
                    value = entry.getValue();
                }
                sb.append(value);
                StringBuilderCache.release(sb);
            }
        }
        this.LIZ.invoke(map);
    }

    public final void LIZ(int i, JSONObject jSONObject, String str) {
        invoke(C1151070fx0.LIZIZ(i, str, jSONObject));
    }
}
