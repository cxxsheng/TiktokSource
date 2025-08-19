package Y;

import X.C21283018An;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.TimonCalendarManager;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ACallableS26S1100000_43 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS26S1100000_43 aCallableS26S1100000_43) {
        ICalendarManager iCalendarManager = ((C21283018An) aCallableS26S1100000_43.l1).c;
        Intrinsics.checkNotNull(iCalendarManager);
        String str = aCallableS26S1100000_43.s0;
        Intrinsics.checkNotNull(str);
        return ((CalendarManager) iCalendarManager).LIZJ(str);
    }

    public static final Object call$2(ACallableS26S1100000_43 aCallableS26S1100000_43) {
        ICalendarManager iCalendarManager = (ICalendarManager) aCallableS26S1100000_43.l1;
        if (iCalendarManager != null) {
            return ((CalendarManager) iCalendarManager).LIZJ(aCallableS26S1100000_43.s0);
        }
        return null;
    }

    public static final Object call$3(ACallableS26S1100000_43 aCallableS26S1100000_43) {
        ICalendarManager iCalendarManager = (ICalendarManager) aCallableS26S1100000_43.l1;
        if (iCalendarManager != null) {
            return ((CalendarManager) iCalendarManager).LIZJ(aCallableS26S1100000_43.s0);
        }
        return null;
    }

    public static final Object call$1(ACallableS26S1100000_43 aCallableS26S1100000_43) {
        Object value = ((C21283018An) aCallableS26S1100000_43.l1).d.getValue();
        String eventId = aCallableS26S1100000_43.s0;
        Intrinsics.checkNotNull(eventId);
        value.getClass();
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        try {
            if (eventId.length() == 0) {
                return TuplesKt.to(ICalendarManager.ErrorCode.ArgumentError, null);
            }
            EventRecord eventByEventId = TimonCalendarManager.INSTANCE.readEventByEventId(eventId);
            if (eventByEventId != null) {
                ICalendarManager.ErrorCode errorCode = ICalendarManager.ErrorCode.Success;
                ICalendarManager.EventRecord eventRecord = new ICalendarManager.EventRecord();
                eventRecord.setEventId(eventByEventId.getEventId());
                long j = 1000;
                eventRecord.setStartTime(eventByEventId.getStartTime() / j);
                eventRecord.setEndTime(eventByEventId.getEndTime() / j);
                eventRecord.setTitle(eventByEventId.getTitle());
                eventRecord.setDescription(eventByEventId.getDescription());
                eventRecord.setAlarmMinutes(eventByEventId.getAlarmMinutes());
                return TuplesKt.to(errorCode, eventRecord);
            }
            return TuplesKt.to(ICalendarManager.ErrorCode.NotFound, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.liv151", "g", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to get calendar event, eventId=");
            sb.append(eventId);
            ALogger.throwable(5, "CalendarManager", StringBuilderCache.release(sb), th);
            return TuplesKt.to(ICalendarManager.ErrorCode.Unknown, null);
        }
    }

    public ACallableS26S1100000_43(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
