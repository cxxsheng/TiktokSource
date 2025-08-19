package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.Call;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.1A7N, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7N extends AbstractRunnableC20343914cE {
    public CallbackRunnable _d_p;
    public final boolean b;
    public final /* synthetic */ Call c;

    @Override // X.AbstractRunnableC20343914cE
    public final void LIZ() {
        boolean z = false;
        try {
            try {
                this.c.getResponseWithInterceptorChain(this.b);
                if (this.c.canceled) {
                    z = true;
                    new IOException("Canceled");
                    throw null;
                }
                throw null;
            } catch (IOException e) {
                if (z) {
                    Logger logger = C1A7B.LIZ;
                    Level level = Level.INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Callback failure for ");
                    sb.append(this.c.toLoggableString());
                    logger.log(level, StringBuilderCache.release(sb), (Throwable) e);
                    this.c.client.getDispatcher().LIZJ(this);
                    return;
                }
                throw null;
            }
        } catch (Throwable th) {
            C1A7J dispatcher = this.c.client.getDispatcher();
            synchronized (dispatcher) {
                if (((ArrayDeque) dispatcher.LIZJ).remove(this)) {
                    dispatcher.LJFF();
                    throw th;
                }
                throw new AssertionError("AsyncCall wasn't running!");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1A7N(Call call, boolean z) {
        super("OkHttp %s", call.originalRequest.urlString());
        this.c = call;
        this.b = z;
    }
}
