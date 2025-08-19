package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.goldbooster.calendar.CalendarReminderManagerProxyNew;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0fos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1146030fos implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CalendarReminderManagerProxyNew a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ String c;
    public final /* synthetic */ InterfaceC1146120fp1 d;

    public RunnableC1146030fos(CalendarReminderManagerProxyNew calendarReminderManagerProxyNew, Activity activity, String str, InterfaceC1146120fp1 interfaceC1146120fp1) {
        this.a = calendarReminderManagerProxyNew;
        this.b = activity;
        this.c = str;
        this.d = interfaceC1146120fp1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        boolean zLIZIZ = ((InterfaceC1146050fou) this.a.LIZ.getValue()).LIZIZ(this.b.getApplicationContext(), this.c);
        CalendarReminderManagerProxyNew calendarReminderManagerProxyNew = this.a;
        if (zLIZIZ) {
            i = 1;
        } else {
            i = 2;
        }
        InterfaceC1146120fp1 interfaceC1146120fp1 = this.d;
        calendarReminderManagerProxyNew.getClass();
        CalendarReminderManagerProxyNew.LIZIZ(i, interfaceC1146120fp1);
    }
}
