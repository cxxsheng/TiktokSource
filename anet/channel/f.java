package anet.channel;

import anet.channel.SessionRequest;
import anet.channel.entity.EventCb;
import anet.channel.util.ALog;

/* loaded from: classes3.dex */
public class f implements EventCb {
    public final /* synthetic */ SessionRequest.IConnCb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ SessionRequest c;

    public f(SessionRequest sessionRequest, SessionRequest.IConnCb iConnCb, long j) {
        this.c = sessionRequest;
        this.a = iConnCb;
        this.b = j;
    }

    @Override // anet.channel.entity.EventCb
    public void onEvent(Session session, int i, anet.channel.entity.b bVar) {
        int i2;
        String str;
        if (session == null) {
            return;
        }
        if (bVar == null) {
            i2 = 0;
            str = "";
        } else {
            i2 = bVar.b;
            str = bVar.c;
        }
        if (i != 2) {
            if (i != 256) {
                if (i == 512) {
                    ALog.d("awcn.SessionRequest", null, session.o, "Session", session, "EventType", Integer.valueOf(i), "Event", bVar);
                    this.c.a(session, 0, (String) null);
                    this.a.onSuccess(session, this.b);
                    return;
                }
                return;
            }
            ALog.d("awcn.SessionRequest", null, session.o, "Session", session, "EventType", Integer.valueOf(i), "Event", bVar);
            this.a.onFailed(session, this.b, i, i2);
            return;
        }
        ALog.d("awcn.SessionRequest", null, session.o, "Session", session, "EventType", Integer.valueOf(i), "Event", bVar);
        this.c.a(session, i2, str);
        if (this.c.g.c(this.c, session)) {
            this.a.onDisConnect(session, this.b, i);
        } else {
            this.a.onFailed(session, this.b, i, i2);
        }
    }
}
