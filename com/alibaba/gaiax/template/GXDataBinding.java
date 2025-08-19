package com.alibaba.gaiax.template;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class GXDataBinding {
    public final GXIExpression accessibilityDesc;
    public final GXIExpression accessibilityEnable;
    public final Map<String, GXIExpression> extend;
    public final GXIExpression placeholder;
    public GXIExpression value;

    public final GXIExpression getAccessibilityDesc() {
        return this.accessibilityDesc;
    }

    public final GXIExpression getAccessibilityEnable() {
        return this.accessibilityEnable;
    }

    public final Map<String, GXIExpression> getExtend() {
        return this.extend;
    }

    public final GXIExpression getPlaceholder() {
        return this.placeholder;
    }

    public final GXIExpression getValue() {
        return this.value;
    }

    public GXDataBinding() {
        this(null, null, null, null, null);
    }

    public final void setValue(GXIExpression gXIExpression) {
        this.value = gXIExpression;
    }

    public JSONObject getExtend(Object obj) throws JSONException {
        Map<String, GXIExpression> map = this.extend;
        JSONObject jSONObject = null;
        if (map != null) {
            for (Map.Entry<String, GXIExpression> entry : map.entrySet()) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.put(entry.getKey(), entry.getValue().value(obj));
            }
        }
        return jSONObject;
    }

    public JSONObject getData(JSONObject templateData) throws JSONException {
        JSONObject jSONObject;
        Object objValue;
        Object objValue2;
        Object objValue3;
        Object objValue4;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        GXIExpression gXIExpression = this.value;
        if (gXIExpression != null && (objValue4 = gXIExpression.value(templateData)) != null) {
            jSONObject = new JSONObject();
            jSONObject.put("value", objValue4);
        } else {
            jSONObject = null;
        }
        GXIExpression gXIExpression2 = this.placeholder;
        if (gXIExpression2 != null && (objValue3 = gXIExpression2.value(templateData)) != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("placeholder", objValue3);
        }
        GXIExpression gXIExpression3 = this.accessibilityDesc;
        if (gXIExpression3 != null && (objValue2 = gXIExpression3.value(templateData)) != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("accessibilityDesc", objValue2);
        }
        GXIExpression gXIExpression4 = this.accessibilityEnable;
        if (gXIExpression4 != null && (objValue = gXIExpression4.value(templateData)) != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("accessibilityEnable", objValue);
        }
        return jSONObject;
    }

    public GXDataBinding(GXIExpression gXIExpression, GXIExpression gXIExpression2, GXIExpression gXIExpression3, GXIExpression gXIExpression4, Map<String, GXIExpression> map) {
        this.value = gXIExpression;
        this.accessibilityDesc = gXIExpression2;
        this.accessibilityEnable = gXIExpression3;
        this.placeholder = gXIExpression4;
        this.extend = map;
    }
}
