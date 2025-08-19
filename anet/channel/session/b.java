package anet.channel.session;

import anet.channel.IAuth;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.util.ALog;

/* loaded from: classes3.dex */
public class b implements IAuth.AuthCallback {
    public final /* synthetic */ TnetSpdySession a;

    @Override // anet.channel.IAuth.AuthCallback
    public void onAuthSuccess() {
        this.a.b(4, null);
        this.a.w = System.currentTimeMillis();
        TnetSpdySession tnetSpdySession = this.a;
        IHeartbeat iHeartbeat = tnetSpdySession.A;
        if (iHeartbeat != null) {
            iHeartbeat.start(tnetSpdySession);
        }
        ALog.d("awcn.TnetSpdySession", "spdyOnStreamResponse", this.a.o, new Object[0]);
    }

    public b(TnetSpdySession tnetSpdySession) {
        this.a = tnetSpdySession;
    }

    @Override // anet.channel.IAuth.AuthCallback
    public void onAuthFail(int i, String str) {
        this.a.b(5, null);
        this.a.close();
    }
}
