package X;

import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.android.livesdk.performance.gc.opt.blocker.GcBlockScene;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.memory.gcblocker.GcBlocker;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18CS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18CS implements C18CZ {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C18CR LIZ = C18CW.LIZ.getValue();
    public final C18CO LIZIZ = new C18CO();
    public final C18CL LIZJ = new C18CM() { // from class: X.18CL
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.C18CM
        public <T> void onEvent(EventType<T> event, T t2) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (Intrinsics.areEqual(event, C18CG.LIZLLL)) {
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) t2).booleanValue()) {
                    this.LIZ.LIZIZ.LIZ(GcBlockScene.SCROLL);
                    return;
                } else {
                    this.LIZ.LIZIZ.LIZIZ(GcBlockScene.SCROLL);
                    return;
                }
            }
            if (Intrinsics.areEqual(event, C18CH.LIZLLL)) {
                C18CS c18cs = this.LIZ;
                c18cs.LIZIZ.requestBlockGc(c18cs.LIZ.LJII());
                return;
            }
            if (Intrinsics.areEqual(event, C18CJ.LIZLLL)) {
                C18CS c18cs2 = this.LIZ;
                c18cs2.LIZIZ.requestBlockGc(c18cs2.LIZ.LJII());
                return;
            }
            if (Intrinsics.areEqual(event, C18CI.LIZLLL)) {
                C18CS c18cs3 = this.LIZ;
                c18cs3.LIZIZ.requestBlockGc(c18cs3.LIZ.LJII());
            } else if (Intrinsics.areEqual(event, C18CF.LIZLLL)) {
                C18CS c18cs4 = this.LIZ;
                c18cs4.LIZIZ.requestBlockGc(c18cs4.LIZ.LJII());
            } else {
                if (!Intrinsics.areEqual(event, C18CK.LIZLLL)) {
                    return;
                }
                C18CS c18cs5 = this.LIZ;
                c18cs5.LIZIZ.requestBlockGc(c18cs5.LIZ.LJII());
            }
        }
    };

    @Override // X.C18CZ
    public final void stop() {
        ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
        C18CL subscriber = this.LIZJ;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        EventType[] eventTypeArr = (EventType[]) EventType.LIZIZ.getValue().toArray(new EventType[0]);
        EventType[] events = (EventType[]) Arrays.copyOf(eventTypeArr, eventTypeArr.length);
        Intrinsics.checkNotNullParameter(events, "events");
        for (EventType eventType : events) {
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap2 = C18CU.LIZ;
            CopyOnWriteArraySet<C18CM> copyOnWriteArraySet = concurrentHashMap2.get(eventType);
            if (copyOnWriteArraySet != null) {
                copyOnWriteArraySet.remove(subscriber);
            }
            CopyOnWriteArraySet<C18CM> copyOnWriteArraySet2 = concurrentHashMap2.get(eventType);
            if (copyOnWriteArraySet2 != null && copyOnWriteArraySet2.isEmpty()) {
                concurrentHashMap2.remove(eventType);
            }
        }
    }

    @Override // X.C18CZ
    public final void start() {
        CopyOnWriteArraySet<C18CM> copyOnWriteArraySetPutIfAbsent;
        ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
        C18CL subscriber = this.LIZJ;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        EventType[] eventTypeArr = (EventType[]) EventType.LIZIZ.getValue().toArray(new EventType[0]);
        EventType<?>[] events = (EventType[]) Arrays.copyOf(eventTypeArr, eventTypeArr.length);
        Intrinsics.checkNotNullParameter(events, "events");
        for (EventType<?> eventType : events) {
            ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap2 = C18CU.LIZ;
            CopyOnWriteArraySet<C18CM> copyOnWriteArraySet = concurrentHashMap2.get(eventType);
            if (copyOnWriteArraySet == null && (copyOnWriteArraySetPutIfAbsent = concurrentHashMap2.putIfAbsent(eventType, (copyOnWriteArraySet = new CopyOnWriteArraySet<>()))) != null) {
                copyOnWriteArraySet = copyOnWriteArraySetPutIfAbsent;
            }
            copyOnWriteArraySet.add(subscriber);
        }
        if (this.LIZ.LIZ()) {
            if (this.LIZ.LJ() > 0) {
                JatoXL.setMaxHeapLimit(this.LIZ.LJ());
            } else if (this.LIZ.LJFF() > 0.0d && this.LIZ.LJFF() < 1.0d) {
                JatoXL.setMaxHeapLimit((int) (Runtime.getRuntime().maxMemory() * this.LIZ.LJFF()));
            }
            if (this.LIZ.LJI()) {
                GcBlocker.setHeapSizeLimit(Long.MAX_VALUE);
            }
        }
    }
}
