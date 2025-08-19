package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.goldbooster.calendar.CalendarReminderManagerProxyNew;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0fot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1146040fot implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CalendarReminderManagerProxyNew a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ String c;
    public final /* synthetic */ InterfaceC1146120fp1 d;

    public RunnableC1146040fot(CalendarReminderManagerProxyNew calendarReminderManagerProxyNew, Activity activity, String str, InterfaceC1146120fp1 interfaceC1146120fp1) {
        this.a = calendarReminderManagerProxyNew;
        this.b = activity;
        this.c = str;
        this.d = interfaceC1146120fp1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((InterfaceC1146050fou) this.a.LIZ.getValue()).LIZLLL(this.b, this.c, new C1146100foz(this.a, this.d));
    }
}
