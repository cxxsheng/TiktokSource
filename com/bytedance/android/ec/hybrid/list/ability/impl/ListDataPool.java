package com.bytedance.android.ec.hybrid.list.ability.impl;

import com.bytedance.android.ec.hybrid.list.ability.IListDataAbility;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ListDataPool implements IListDataAbility {
    public final Lazy a = LazyKt__LazyJVMKt.lazy((ListDataPool$dataPool$2) new Function0<Map<String, Object>>() { // from class: com.bytedance.android.ec.hybrid.list.ability.impl.ListDataPool$dataPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, Object> invoke() {
            return new LinkedHashMap();
        }
    });

    @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
    public final void release() {
        ((Map) this.a.getValue()).clear();
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IListDataAbility
    public final Object getData(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Map) this.a.getValue()).get(key);
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.IListDataAbility
    public final void setData(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((Map) this.a.getValue()).put(key, obj);
    }
}
