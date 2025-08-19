package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1FQH, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQH implements CountDownTimer.CountDownTimerListener, WeakHandler.IHandler {
    public static final String g = C1FQF.h;
    public static final long h;
    public static final long i;
    public static final long j;
    public long b;
    public CountDownTimer c;
    public final WeakHandler d;
    public List<InterfaceC2310791FQk> e;
    public final long a = i;
    public final C1FQL f = new C1FQL(this);

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        LIZ();
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        h = timeUnit.toMillis(5L);
        i = timeUnit.toMillis(10L);
        j = timeUnit.toMillis(1L);
    }

    public C1FQH() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "MonitorAcrossDayService_<init>_mHandler");
        this.d = weakHandler;
    }

    public final void LIZ() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime() * 1000;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(serverTime);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        long time = calendar.getTime().getTime();
        String str = g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("todayEndTimeStamp:");
        sb.append(time);
        ALog.d(str, StringBuilderCache.release(sb));
        long j2 = (time - serverTime) - h;
        WeakHandler weakHandler = this.d;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(123), j2);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message.what == 123) {
            this.f.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j2) {
        List<InterfaceC2310791FQk> list;
        long j3 = this.b;
        if (j3 == 0) {
            this.b = SpecActUtilImpl.LIZIZ().getServerTime() * 1000;
            return;
        }
        boolean zIsYesterday = DateUtils.isYesterday(j3);
        this.b = SpecActUtilImpl.LIZIZ().getServerTime() * 1000;
        if (!zIsYesterday || (list = this.e) == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((InterfaceC2310791FQk) it.next()).LIZ();
        }
    }
}
