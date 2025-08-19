package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642550P2c implements InterfaceC642540P2b {
    public final ConcurrentHashMap<EventCategory, CopyOnWriteArrayList<C642560P2d>> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C642560P2d> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZLLL() {
        this.LIZIZ.clear();
        this.LIZ.clear();
    }

    @Override // X.InterfaceC642540P2b
    public final void LIZIZ(String subscriptionId) {
        CopyOnWriteArrayList<C642560P2d> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        C642560P2d c642560P2dRemove = this.LIZIZ.remove(subscriptionId);
        if (c642560P2dRemove != null && (copyOnWriteArrayList = this.LIZ.get(c642560P2dRemove.LIZIZ)) != null) {
            copyOnWriteArrayList.remove(c642560P2dRemove);
        }
    }

    @Override // X.InterfaceC642540P2b
    public final void LIZJ(C0P2L event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CopyOnWriteArrayList<C642560P2d> copyOnWriteArrayList = this.LIZ.get(event.LIZ);
        if (copyOnWriteArrayList == null) {
            return;
        }
        Iterator<C642560P2d> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C642560P2d next = it.next();
            C0P5A c0p5a = next.LIZJ;
            if (c0p5a == null || Intrinsics.areEqual(c0p5a.LIZ, event.LIZIZ.LIZ)) {
                try {
                    next.LIZLLL.invoke(event);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.ev.eve15", "pub", "java/lang/Exception", ProfileManager.VERSION);
                    C0P9S.LIZIZ("EventManager", "publish event " + event + " error " + e + " \n stackTrace " + ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                }
            }
        }
    }

    @Override // X.InterfaceC642540P2b
    public final String LIZ(EventCategory eventCategory, C0P5A c0p5a, Function1<? super C0P2L, Unit> onEvent) {
        CopyOnWriteArrayList<C642560P2d> copyOnWriteArrayListPutIfAbsent;
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        C642560P2d c642560P2d = new C642560P2d(string, eventCategory, c0p5a, onEvent);
        ConcurrentHashMap<EventCategory, CopyOnWriteArrayList<C642560P2d>> concurrentHashMap = this.LIZ;
        CopyOnWriteArrayList<C642560P2d> copyOnWriteArrayList = concurrentHashMap.get(eventCategory);
        if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = concurrentHashMap.putIfAbsent(eventCategory, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
            copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
        }
        copyOnWriteArrayList.add(c642560P2d);
        this.LIZIZ.put(string, c642560P2d);
        return string;
    }
}
