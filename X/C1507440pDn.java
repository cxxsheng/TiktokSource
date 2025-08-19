package X;

import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507440pDn implements XDynamic {
    public final Object LIZ;

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final void recycle() {
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final boolean isNull() {
        if (this.LIZ == null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final XReadableArray asArray() throws Exception {
        Object obj = this.LIZ;
        if (obj instanceof JSONArray) {
            return new C1507430pDm((JSONArray) obj);
        }
        throw new Exception("Dynamic is not JSONArray");
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final boolean asBoolean() throws Exception {
        Object obj = this.LIZ;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        throw new Exception("Dynamic is not Boolean");
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final int asInt() throws Exception {
        Object obj = this.LIZ;
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        throw new Exception("Dynamic is not Int");
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final XReadableMap asMap() throws Exception {
        Object obj = this.LIZ;
        if (obj instanceof JSONObject) {
            return new C1507420pDl((JSONObject) obj);
        }
        throw new Exception("Dynamic is not JSONObject");
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final String asString() throws Exception {
        Object obj = this.LIZ;
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new Exception("Dynamic is not String");
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final double asDouble() throws Exception {
        Object obj = this.LIZ;
        if (obj instanceof Double) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof Float) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof Long) {
            return ((Number) obj).longValue();
        }
        throw new Exception("Dynamic is not Double");
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final XReadableType getType() {
        Object obj = this.LIZ;
        if (obj instanceof JSONArray) {
            return XReadableType.Array;
        }
        if (obj instanceof Boolean) {
            return XReadableType.Boolean;
        }
        if (obj instanceof JSONObject) {
            return XReadableType.Map;
        }
        if (obj instanceof Integer) {
            return XReadableType.Int;
        }
        if (obj instanceof Number) {
            return XReadableType.Number;
        }
        if (obj instanceof String) {
            return XReadableType.String;
        }
        return XReadableType.Null;
    }

    public C1507440pDn(Object obj) {
        this.LIZ = obj;
    }
}
