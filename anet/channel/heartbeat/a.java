package anet.channel.heartbeat;

import anet.channel.Session;
import anet.channel.thread.ThreadPoolExecutorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class a implements IHeartbeat, Runnable {
    public CallbackRunnable _d_p;
    public Session a;
    public volatile boolean b;

    @Override // anet.channel.heartbeat.IHeartbeat
    public void reSchedule() {
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void stop() {
        this.b = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b) {
            return;
        }
        this.a.ping(true);
        ThreadPoolExecutorFactory.submitScheduledTask(this, 45L, TimeUnit.SECONDS);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void start(Session session) {
        if (session != null) {
            this.a = session;
            run();
            return;
        }
        throw new NullPointerException("session is null");
    }
}
