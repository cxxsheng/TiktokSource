package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18CU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18CU {
    public static final ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> LIZ = new ConcurrentHashMap<>();
    public static final C18CY LIZIZ = new SSettingKey<C18CY>() { // from class: X.18CX
        {
            new C18CY();
            new C18CY();
        }
    }.getValue();

    public static void LIZ(EventType event, Object obj) {
        CopyOnWriteArraySet<C18CM> copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LIZIZ.LIZ() || (copyOnWriteArraySet = LIZ.get(event)) == null) {
            return;
        }
        Iterator<C18CM> it = copyOnWriteArraySet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                it.next().onEvent(event, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.ev.PerformanceEventKit", "tri", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
