package X;

import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C539701wm extends ViewModel {
    public final Map<String, Set<Object>> a = new LinkedHashMap();

    public final boolean Yk1(Object item, String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(item, "item");
        Set<Object> linkedHashSet = (Set) ((LinkedHashMap) this.a).get(group);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            this.a.put(group, linkedHashSet);
        }
        if (linkedHashSet.contains(item)) {
            return true;
        }
        linkedHashSet.add(item);
        return false;
    }
}
