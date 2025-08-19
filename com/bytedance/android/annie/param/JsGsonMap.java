package com.bytedance.android.annie.param;

import X.C02Z8;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class JsGsonMap extends GsonMap {
    public final JsonObject c;
    public final Lazy d;

    @Override // com.bytedance.android.annie.param.GsonMap
    public final Set<Map.Entry<String, Object>> LIZLLL() {
        return (Set) this.d.getValue();
    }

    @Override // com.bytedance.android.annie.param.GsonMap
    public final Collection<Object> LJ() {
        Set<Map.Entry<String, JsonElement>> setEntrySet = this.c.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "delegate.entrySet()");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "it.value");
            linkedHashSet.add(UtilsKt.LJ((JsonElement) value));
        }
        return linkedHashSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsGsonMap(JsonObject delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.c = delegate;
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashSet<Map.Entry<? extends String, ? extends Object>>>() { // from class: com.bytedance.android.annie.param.JsGsonMap$entries$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LinkedHashSet<Map.Entry<? extends String, ? extends Object>> invoke() {
                Set<Map.Entry<String, JsonElement>> setEntrySet = this.this$0.c.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "delegate.entrySet()");
                LinkedHashSet<Map.Entry<? extends String, ? extends Object>> linkedHashSet = new LinkedHashSet<>();
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(new C02Z8((Map.Entry) it.next()));
                }
                return linkedHashSet;
            }
        });
    }

    @Override // com.bytedance.android.annie.param.GsonMap
    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElement = this.c.get(key);
        if (jsonElement != null) {
            return UtilsKt.LJ(jsonElement);
        }
        return null;
    }
}
