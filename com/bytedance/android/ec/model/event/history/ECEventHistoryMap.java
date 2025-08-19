package com.bytedance.android.ec.model.event.history;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class ECEventHistoryMap {
    public final Map<String, Set<String>> eventMap = new LinkedHashMap();

    public final void clearKey(List<String> keyList) {
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        Iterator<T> it = keyList.iterator();
        while (it.hasNext()) {
            this.eventMap.remove(it.next());
        }
    }

    public final void clear(List<String> list) {
        if (list != null) {
            Map<String, Set<String>> map = this.eventMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Set<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) key, false, 2, (Object) null)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return;
        }
        this.eventMap.clear();
    }

    public final boolean contains(String eventName, String id) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id, "id");
        Set<String> set = this.eventMap.get(eventName);
        if (set != null) {
            return set.contains(id);
        }
        return false;
    }

    public final boolean remove(String eventName, String id) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id, "id");
        Set<String> set = this.eventMap.get(eventName);
        if (set != null) {
            return set.remove(id);
        }
        return false;
    }

    public final void put(String eventName, String id) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id, "id");
        Set<String> set = this.eventMap.get(eventName);
        if (set != null) {
            set.add(id);
        } else {
            this.eventMap.put(eventName, SetsKt__SetsKt.mutableSetOf(id));
        }
    }

    public final void doActionIfNotContains(String eventName, String id, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!contains(eventName, id)) {
            action.invoke();
            put(eventName, id);
        }
    }

    public final void doActionIfNotContains(String eventName, String id, Runnable action) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!contains(eventName, id)) {
            action.run();
            put(eventName, id);
        }
    }
}
