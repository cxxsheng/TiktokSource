package X;

import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.ss.android.ugc.aweme.goldbooster.calendar.CalendarReminderManagerProxyNew;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146080fox implements ICalendarEventCallback {
    public final /* synthetic */ CalendarReminderManagerProxyNew LIZ;
    public final /* synthetic */ InterfaceC1146120fp1 LIZIZ;

    public C1146080fox(CalendarReminderManagerProxyNew calendarReminderManagerProxyNew, InterfaceC1146120fp1 interfaceC1146120fp1) {
        this.LIZ = calendarReminderManagerProxyNew;
        this.LIZIZ = interfaceC1146120fp1;
    }

    @Override // com.bytedance.timon.calendar.ICalendarEventCallback
    public final void onResult(boolean z, ResultCode errorCode, String msg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CalendarReminderManagerProxyNew calendarReminderManagerProxyNew = this.LIZ;
        InterfaceC1146120fp1 interfaceC1146120fp1 = this.LIZIZ;
        calendarReminderManagerProxyNew.getClass();
        CalendarReminderManagerProxyNew.LIZ(z, errorCode, interfaceC1146120fp1);
    }
}
