package anet.channel.request;

import anet.channel.util.ALog;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySession;

/* loaded from: classes3.dex */
public class a implements Cancelable {
    public static final a NULL = new a(null, 0, null);
    public final int a;
    public final SpdySession b;
    public final String c;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        int i;
        try {
            if (this.b != null && (i = this.a) != 0) {
                ALog.i("awcn.TnetCancelable", "cancel tnet request", this.c, "streamId", Integer.valueOf(i));
                this.b.streamReset(this.a, 5);
            }
        } catch (SpdyErrorException e) {
            ALog.e("awcn.TnetCancelable", "request cancel failed.", this.c, e, "errorCode", Integer.valueOf(e.SpdyErrorGetCode()));
        }
    }

    public a(SpdySession spdySession, int i, String str) {
        this.b = spdySession;
        this.a = i;
        this.c = str;
    }
}
