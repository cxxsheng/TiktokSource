package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0HdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C449610HdM implements Observer {
    public final /* synthetic */ C448290HbE a;
    public final /* synthetic */ RunnableC449640HdP b;

    public C449610HdM(RunnableC449640HdP runnableC449640HdP, C448290HbE c448290HbE) {
        this.b = runnableC449640HdP;
        this.a = c448290HbE;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onAppStatusUpdate]isInBackGround:");
        sb.append(zBooleanValue);
        C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb));
        if (!zBooleanValue) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b.a.mLastMonitorNotificationFromOthersAppTimeStamp;
            if (jCurrentTimeMillis < this.a.LJIILJJIL) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onAppStatusUpdate]not monitorNotificationFromOthersApp because frequency control,monitorInterval:");
                sb2.append(jCurrentTimeMillis);
                sb2.append(" minMonitorInterval:");
                sb2.append(this.a.LJIILJJIL);
                C0HZA.LIZIZ("PushMonitorShowService", StringBuilderCache.release(sb2));
                return;
            }
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HdT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.a.monitorNotificationFromOthersApp();
                }
            });
        }
    }
}
