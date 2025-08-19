package X;

import android.os.Handler;
import android.util.Log;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.utils.AVLog;

/* renamed from: X.0OxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C640450OxU implements InterfaceC316300CLh {
    public final /* synthetic */ C641090OyW a;

    public C640450OxU(C641090OyW c641090OyW) {
        this.a = c641090OyW;
    }

    @Override // X.InterfaceC316300CLh
    public final void LJJLJLI(final Client client, final int i, final long j, final Object... objArr) {
        Handler handlerLIZJ = C640690Oxs.LIZJ();
        if (handlerLIZJ != null && ThreadMethodProxy.getLooperThread(handlerLIZJ.getLooper()) != ThreadMethodProxy.currentThread()) {
            handlerLIZJ.post(new Runnable() { // from class: X.0OxV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.e.LJJLJLI(client, i, j, objArr);
                }
            });
            return;
        }
        InterfaceC316300CLh interfaceC316300CLh = this.a.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(client, i, j, objArr);
        }
    }

    @Override // X.InterfaceC316300CLh
    public final void LJJZ(final Client client, final int i, final long j, final Exception exc) {
        Handler handlerLIZJ = C640690Oxs.LIZJ();
        if (handlerLIZJ != null && ThreadMethodProxy.getLooperThread(handlerLIZJ.getLooper()) != ThreadMethodProxy.currentThread()) {
            handlerLIZJ.post(new Runnable() { // from class: X.0OxW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.e.LJJZ(client, i, j, exc);
                }
            });
            return;
        }
        AVLog.debugTrace(Integer.valueOf(i), Long.valueOf(j), exc.toString());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code2: ");
        sb.append(j);
        sb.append(". Message: ");
        sb.append(exc.getMessage());
        sb.append(". Stack: ");
        sb.append(Log.getStackTraceString(exc));
        String strRelease = StringBuilderCache.release(sb);
        C640610Oxk c640610Oxk = this.a.LJII;
        if (c640610Oxk != null) {
            c640610Oxk.LJIIIIZZ((int) j, strRelease);
        }
        InterfaceC316300CLh interfaceC316300CLh = this.a.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJZ(client, i, j, exc);
        }
    }
}
