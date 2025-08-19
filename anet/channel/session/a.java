package anet.channel.session;

import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.StrategyCenter;
import anet.channel.util.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TnetSpdySession a;

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.v) {
            TnetSpdySession tnetSpdySession = this.a;
            ALog.e("awcn.TnetSpdySession", "send msg time out!", tnetSpdySession.o, "pingUnRcv:", Boolean.valueOf(tnetSpdySession.v));
            try {
                this.a.a(2048, (anet.channel.entity.b) null);
                ConnEvent connEvent = new ConnEvent();
                connEvent.isSuccess = false;
                connEvent.isAccs = this.a.E;
                StrategyCenter.getInstance().notifyConnEvent(this.a.d, this.a.k, connEvent);
                this.a.close(true);
            } catch (Exception unused) {
            }
        }
    }

    public a(TnetSpdySession tnetSpdySession) {
        this.a = tnetSpdySession;
    }
}
