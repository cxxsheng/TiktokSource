package X;

import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ies.xbridge.platform.web.Utils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507430pDm implements XReadableArray {
    public final JSONArray LIZ;

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final int size() {
        return this.LIZ.length();
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final List<Object> toList() {
        Utils utils = Utils.INSTANCE;
        JSONArray jSONArray = this.LIZ;
        utils.getClass();
        return Utils.LIZ(jSONArray);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final boolean getBoolean(int i) {
        return this.LIZ.optBoolean(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final double getDouble(int i) {
        return this.LIZ.optDouble(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final int getInt(int i) {
        return this.LIZ.optInt(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final boolean isNull(int i) {
        return this.LIZ.isNull(i);
    }

    public C1507430pDm(JSONArray origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final XDynamic get(int i) {
        return new C1507440pDn(this.LIZ.opt(i));
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final XReadableArray getArray(int i) {
        JSONArray jSONArrayOptJSONArray = this.LIZ.optJSONArray(i);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        return new C1507430pDm(jSONArrayOptJSONArray);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final XReadableMap getMap(int i) {
        JSONObject jSONObjectOptJSONObject = this.LIZ.optJSONObject(i);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return new C1507420pDl(jSONObjectOptJSONObject);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final String getString(int i) {
        String strOptString = this.LIZ.optString(i);
        Intrinsics.checkNotNullExpressionValue(strOptString, "origin.optString(index)");
        return strOptString;
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final XReadableType getType(int i) {
        Object objOpt = this.LIZ.opt(i);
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
