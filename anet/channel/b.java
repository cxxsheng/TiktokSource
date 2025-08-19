package anet.channel;

import anet.channel.entity.EventCb;
import anet.channel.util.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* loaded from: classes3.dex */
public class b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ anet.channel.entity.b b;
    public final /* synthetic */ Session c;

    @Override // java.lang.Runnable
    public void run() {
        try {
            Map<EventCb, Integer> map = this.c.b;
            if (map != null) {
                for (EventCb eventCb : map.keySet()) {
                    if (eventCb != null) {
                        int iIntValue = this.c.b.get(eventCb).intValue();
                        int i = this.a;
                        if ((iIntValue & i) != 0) {
                            try {
                                eventCb.onEvent(this.c, i, this.b);
                            } catch (Exception e) {
                                ALog.e("awcn.Session", e.toString(), this.c.o, new Object[0]);
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            ALog.e("awcn.Session", "handleCallbacks", this.c.o, e2, new Object[0]);
        }
    }

    public b(Session session, int i, anet.channel.entity.b bVar) {
        this.c = session;
        this.a = i;
        this.b = bVar;
    }
}
