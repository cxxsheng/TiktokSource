package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1370, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1370 implements InterfaceC199996136x {
    public final Map<String, CopyOnWriteArraySet<C137J>> LIZ;
    public final AnonymousClass1379 LIZIZ;
    public final C0ITX LIZJ;

    public AnonymousClass1370(C0ITX scheduler) {
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        this.LIZJ = scheduler;
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = new AnonymousClass1379(this);
    }

    public final void LIZIZ(final C19958512wG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "event.type");
        final CopyOnWriteArraySet<C137J> copyOnWriteArraySet = (CopyOnWriteArraySet) ((LinkedHashMap) this.LIZ).get(str);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.LIZ.put(str, copyOnWriteArraySet);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishEvent: type=");
        sb.append(event.LIZIZ);
        sb.append(", observers.size=");
        sb.append(copyOnWriteArraySet.size());
        StringBuilderCache.release(sb);
        C0ITX.LIZ(this.LIZJ, new Runnable() { // from class: X.1378
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ((C137J) it.next()).onEvent(event);
                }
            }
        });
    }

    @Override // X.InterfaceC199996136x
    public final void LIZ(String eventType, C137J observer) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(observer, "observer");
        CopyOnWriteArraySet<C137J> copyOnWriteArraySet = (CopyOnWriteArraySet) ((LinkedHashMap) this.LIZ).get(eventType);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.LIZ.put(eventType, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(observer);
    }
}
