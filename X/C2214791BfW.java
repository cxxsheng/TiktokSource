package X;

import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214791BfW {
    public Map<Class<?>, Set<Object>> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(IHunterLifecycle.class, new LinkedHashSet()));
    public C599002Fd LIZIZ;

    public final void LIZIZ() {
        this.LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(IHunterLifecycle.class, new LinkedHashSet()), TuplesKt.to(IHunterAbility.class, new LinkedHashSet()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Class cls, Object lifecycle) {
        Set<Object> set;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (cls == null) {
            cls = lifecycle.getClass();
        }
        Iterator<T> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                ((Set) entry.getValue()).add(lifecycle);
            }
        }
        if (this.LIZ.get(cls) == null) {
            this.LIZ.put(cls, SetsKt__SetsKt.mutableSetOf(lifecycle));
            Iterator<T> it2 = this.LIZ.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                if (cls.isAssignableFrom((Class) entry2.getKey()) && (set = this.LIZ.get(cls)) != null) {
                    set.addAll((Collection) entry2.getValue());
                }
            }
        }
    }
}
