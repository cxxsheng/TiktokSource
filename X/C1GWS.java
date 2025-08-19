package X;

import com.bytedance.android.monitorV2.event.EventInfo;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.listener.IBusinessEventListener;
import com.bytedance.android.monitorV2.listener.IHybridEventListener;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.ReportDataUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GWS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GWS implements IHybridEventListener {
    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventCreated(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getState().LIZ = HybridEvent.EventPhase.EVENT_CREATE;
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList = C1GWM.LIZ;
        Iterator<IHybridEventListener> it = C1GWM.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEventCreated(event);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventCreated", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList2 = C1GWM.LIZ;
        Iterator<IBusinessEventListener> it2 = C1GWM.LIZIZ.iterator();
        while (it2.hasNext()) {
            IBusinessEventListener next = it2.next();
            try {
                String eventType = event.getEventType();
                HybridEvent.State state = event.getState();
                String string = event.getEventId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "event.eventId.toString()");
                next.onEventCreated(new EventInfo(eventType, state, string, ReportDataUtils.INSTANCE.eventToJsonObj(event)));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventCreated", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventSampled(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getState().LIZ = HybridEvent.EventPhase.SAMPLE_THROW;
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList = C1GWM.LIZ;
        Iterator<IHybridEventListener> it = C1GWM.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEventSampled(event);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventSampled", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList2 = C1GWM.LIZ;
        Iterator<IBusinessEventListener> it2 = C1GWM.LIZIZ.iterator();
        while (it2.hasNext()) {
            IBusinessEventListener next = it2.next();
            try {
                String eventType = event.getEventType();
                HybridEvent.State state = event.getState();
                String string = event.getEventId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "event.eventId.toString()");
                next.onEventSampled(new EventInfo(eventType, state, string, ReportDataUtils.INSTANCE.eventToJsonObj(event)));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventSampled", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventTerminated(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getState().LIZ = HybridEvent.EventPhase.EVENT_TERMINATED;
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList = C1GWM.LIZ;
        Iterator<IHybridEventListener> it = C1GWM.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEventTerminated(event);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventTerminated", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList2 = C1GWM.LIZ;
        Iterator<IBusinessEventListener> it2 = C1GWM.LIZIZ.iterator();
        while (it2.hasNext()) {
            IBusinessEventListener next = it2.next();
            try {
                String eventType = event.getEventType();
                HybridEvent.State state = event.getState();
                String string = event.getEventId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "event.eventId.toString()");
                next.onEventTerminated(new EventInfo(eventType, state, string, ReportDataUtils.INSTANCE.eventToJsonObj(event)));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventTerminated", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventUpdated(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getState().LIZ = HybridEvent.EventPhase.EVENT_UPDATED;
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList = C1GWM.LIZ;
        Iterator<IHybridEventListener> it = C1GWM.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEventUpdated(event);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventUpdated", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList2 = C1GWM.LIZ;
        Iterator<IBusinessEventListener> it2 = C1GWM.LIZIZ.iterator();
        while (it2.hasNext()) {
            IBusinessEventListener next = it2.next();
            try {
                String eventType = event.getEventType();
                HybridEvent.State state = event.getState();
                String string = event.getEventId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "event.eventId.toString()");
                next.onEventUpdated(new EventInfo(eventType, state, string, ReportDataUtils.INSTANCE.eventToJsonObj(event)));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventUpdated", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.monitorV2.listener.IHybridEventListener
    public void onEventUploaded(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getState().LIZ = HybridEvent.EventPhase.EVENT_UPLOAD;
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList = C1GWM.LIZ;
        Iterator<IHybridEventListener> it = C1GWM.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEventUploaded(event);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventUploaded", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
        CopyOnWriteArrayList<IHybridEventListener> copyOnWriteArrayList2 = C1GWM.LIZ;
        Iterator<IBusinessEventListener> it2 = C1GWM.LIZIZ.iterator();
        while (it2.hasNext()) {
            IBusinessEventListener next = it2.next();
            try {
                String eventType = event.getEventType();
                HybridEvent.State state = event.getState();
                String string = event.getEventId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "event.eventId.toString()");
                next.onEventUploaded(new EventInfo(eventType, state, string, ReportDataUtils.INSTANCE.eventToJsonObj(event)));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.mon1.che.EventChecker$createEventListener$1", "onEventUploaded", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
