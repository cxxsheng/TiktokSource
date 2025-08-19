package com.alibaba.gaiax.template.factory;

import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXDataBinding;
import com.alibaba.gaiax.template.GXIExpression;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXDataBindingFactory {
    public static final GXDataBindingFactory INSTANCE = new GXDataBindingFactory();

    public final GXDataBinding create(String str, Object data) {
        GXDataBinding gXDataBindingCreate;
        Intrinsics.checkNotNullParameter(data, "data");
        GXRegisterCenterApi.GXIExtensionDataBinding extensionDataBinding$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionDataBinding$GaiaX();
        if (extensionDataBinding$GaiaX != null && (gXDataBindingCreate = extensionDataBinding$GaiaX.create(str, data)) != null) {
            return gXDataBindingCreate;
        }
        return createDefaultDataBinding(str, data);
    }

    private final GXDataBinding createDefaultDataBinding(String str, Object obj) {
        LinkedHashMap linkedHashMap;
        GXIExpression gXIExpressionCreate;
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        String strOptString = jSONObject.optString("value", null);
        String strOptString2 = jSONObject.optString("placeholder", null);
        String strOptString3 = jSONObject.optString("accessibilityDesc", null);
        String strOptString4 = jSONObject.optString("accessibilityEnable", null);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extend");
        GXExpressionFactory gXExpressionFactory = GXExpressionFactory.INSTANCE;
        GXIExpression gXIExpressionCreate2 = gXExpressionFactory.create(str, strOptString);
        GXIExpression gXIExpressionCreate3 = gXExpressionFactory.create(str, strOptString2);
        GXIExpression gXIExpressionCreate4 = gXExpressionFactory.create(str, strOptString3);
        GXIExpression gXIExpressionCreate5 = gXExpressionFactory.create(str, strOptString4);
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "extend.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && jSONObjectOptJSONObject.opt(next) != null && (gXIExpressionCreate = GXExpressionFactory.INSTANCE.create(str, jSONObjectOptJSONObject.opt(next))) != null) {
                    linkedHashMap.put(next, gXIExpressionCreate);
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (gXIExpressionCreate2 == null && gXIExpressionCreate3 == null && gXIExpressionCreate4 == null && gXIExpressionCreate5 == null && linkedHashMap == null) {
            return null;
        }
        return new GXDataBinding(gXIExpressionCreate2, gXIExpressionCreate4, gXIExpressionCreate5, gXIExpressionCreate3, linkedHashMap);
    }
}
