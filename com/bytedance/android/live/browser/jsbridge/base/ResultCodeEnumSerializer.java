package com.bytedance.android.live.browser.jsbridge.base;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes25.dex */
public final class ResultCodeEnumSerializer implements JsonSerializer<IResultCode> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(IResultCode iResultCode, Type type, JsonSerializationContext jsonSerializationContext) {
        Integer numValueOf;
        IResultCode iResultCode2 = iResultCode;
        if (iResultCode2 != null) {
            numValueOf = Integer.valueOf(iResultCode2.getCode());
        } else {
            numValueOf = null;
        }
        return new JsonPrimitive((Number) numValueOf);
    }
}
