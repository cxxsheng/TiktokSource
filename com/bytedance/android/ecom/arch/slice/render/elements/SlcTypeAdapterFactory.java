package com.bytedance.android.ecom.arch.slice.render.elements;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcActionTypeAdapter;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

/* loaded from: classes53.dex */
public final class SlcTypeAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        if (type == null) {
            return null;
        }
        if (!ISlcElement.class.equals(type) && !SlcElement.class.equals(type)) {
            if (!IAction.class.equals(type) && !SlcCommonAction.class.equals(type)) {
                return null;
            }
            return new SlcActionTypeAdapter(gson);
        }
        return new SlcElementTypeAdapter(gson, gson.getDelegateAdapter(this, TypeToken.get(SlcElement.class)));
    }
}
