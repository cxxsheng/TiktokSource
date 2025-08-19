package anet.channel;

import anet.channel.SessionRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class i implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Session a;
    public final /* synthetic */ SessionRequest.a b;

    @Override // java.lang.Runnable
    public void run() {
        try {
            SessionRequest.a aVar = this.b;
            SessionRequest.this.a(aVar.c, this.a.getConnType().getType(), anet.channel.util.c.a(SessionRequest.this.f.a), (SessionGetCallback) null, 0L);
        } catch (Exception unused) {
        }
    }

    public i(SessionRequest.a aVar, Session session) {
        this.b = aVar;
        this.a = session;
    }
}
