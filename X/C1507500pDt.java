package X;

import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507500pDt implements XReadableMap {
    public final JSONObject LIZ;

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final Map<String, Object> toMap() {
        return C600102Fo.LIZIZ(this.LIZ);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XKeyIterator keyIterator() {
        final Iterator<String> itKeys = this.LIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        return new XKeyIterator(itKeys) { // from class: X.0cOI
            public final Iterator<String> LIZ;

            @Override // com.bytedance.ies.xbridge.XKeyIterator
            public final boolean hasNextKey() {
                return this.LIZ.hasNext();
            }

            @Override // com.bytedance.ies.xbridge.XKeyIterator
            public final String nextKey() {
                return this.LIZ.next();
            }

            {
                Intrinsics.checkNotNullParameter(itKeys, "origin");
                this.LIZ = itKeys;
            }
        };
    }

    public C1507500pDt(JSONObject origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean getBoolean(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.optBoolean(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final double getDouble(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.optDouble(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final int getInt(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.optInt(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean hasKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.has(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean isNull(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.isNull(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XDynamic get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C1507490pDs(this.LIZ.opt(name));
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableArray getArray(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        JSONArray jSONArrayOptJSONArray = this.LIZ.optJSONArray(name);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        return new C1507510pDu(jSONArrayOptJSONArray);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableMap getMap(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject jSONObjectOptJSONObject = this.LIZ.optJSONObject(name);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return new C1507500pDt(jSONObjectOptJSONObject);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final String getString(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strOptString = this.LIZ.optString(name);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableType getType(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objOpt = this.LIZ.opt(name);
        if (objOpt instanceof JSONArray) {
            return XReadableType.Array;
        }
        if (objOpt instanceof Boolean) {
            return XReadableType.Boolean;
        }
        if (objOpt instanceof JSONObject) {
            return XReadableType.Map;
        }
        if (objOpt instanceof Integer) {
            return XReadableType.Int;
        }
        if (objOpt instanceof Number) {
            return XReadableType.Number;
        }
        if (objOpt instanceof String) {
            return XReadableType.String;
        }
        return XReadableType.Null;
    }
}
