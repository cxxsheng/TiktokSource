package com.bytedance.android.live.browser;

import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.AbstractMap;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class ReadonlyJSONObjectMap extends AbstractMap<String, Object> {
    public final JSONObject a;
    public final Lazy b;

    @Override // kotlin.collections.AbstractMap
    public final int getSize() {
        return this.a.length();
    }

    @Override // kotlin.collections.AbstractMap
    public final Set<Map.Entry<String, Object>> getEntries() {
        return (Set) this.b.getValue();
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return super.containsKey(obj);
    }

    public ReadonlyJSONObjectMap(JSONObject delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 28));
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final Object get(Object obj) throws JSONException {
        if (!(obj instanceof String)) {
            return null;
        }
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj2 = this.a.get(key);
        if (obj2 == null) {
            return null;
        }
        return UtilsKt.LIZ(obj2);
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return super.getOrDefault(obj, obj2);
    }
}
