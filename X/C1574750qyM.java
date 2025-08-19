package X;

import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574750qyM {
    public final HashMap<Class<? extends Object>, HashSet<Object>> LIZ = new HashMap<>();
    public final HashMap<Object, HashSet<Class<? extends Object>>> LIZIZ = new HashMap<>();

    public final <T> void LIZIZ(AbstractC1574710qyI<T> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Class<?> cls = event.getClass();
        if (this.LIZ.containsKey(cls)) {
            HashSet<Object> hashSet = this.LIZ.get(cls);
            if (hashSet != null) {
                Iterator<Object> it = hashSet.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!(next instanceof AbstractC1574740qyL)) {
                        next = null;
                    }
                    AbstractC1574740qyL abstractC1574740qyL = (AbstractC1574740qyL) next;
                    if (abstractC1574740qyL != null) {
                        abstractC1574740qyL.onEvent(event);
                    }
                }
                return;
            }
            return;
        }
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event:");
        sb.append(event.getClass());
        sb.append(" has no observer,ignore postEvent");
        LokiLogger.LIZ("LokiBus", StringBuilderCache.release(sb));
    }

    public final <T> void LIZ(Class<? extends AbstractC1574710qyI<T>> eventClass, AbstractC1574740qyL<T> observer) {
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.LIZ.containsKey(eventClass)) {
            HashSet<Object> hashSet = this.LIZ.get(eventClass);
            if (hashSet != null) {
                hashSet.add(observer);
            }
        } else {
            this.LIZ.put(eventClass, SetsKt__SetsKt.hashSetOf(observer));
        }
        if (this.LIZIZ.containsKey(observer)) {
            HashSet<Class<? extends Object>> hashSet2 = this.LIZIZ.get(observer);
            if (hashSet2 != null) {
                hashSet2.add(eventClass);
                return;
            }
            return;
        }
        this.LIZIZ.put(observer, SetsKt__SetsKt.hashSetOf(eventClass));
    }
}
