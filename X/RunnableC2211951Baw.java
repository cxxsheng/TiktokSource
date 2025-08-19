package X;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.api.ICastSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.source.PlayerController;

/* renamed from: X.1Baw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class RunnableC2211951Baw implements Runnable {
    public CallbackRunnable _d_p;
    public long a;
    public int b;
    public final /* synthetic */ PlayerController c;

    @Override // java.lang.Runnable
    public final void run() {
        ICastSource iCastSource;
        synchronized (this.c.LJIIIIZZ) {
            for (String str : this.c.LJIIIIZZ.keySet()) {
                if (TextUtils.equals(this.c.LJIILIIL.LIZJ, str) && (iCastSource = this.c.LJIIIIZZ.get(str)) != null) {
                    CastLogger castLogger = this.c.LJIILJJIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" seekTo progress:");
                    sb.append(this.a);
                    sb.append(", tag:");
                    sb.append(this.b);
                    castLogger.d("PlayerController", StringBuilderCache.release(sb));
                    iCastSource.seekTo(this.a, this.b);
                    sendEmptyMessage(1);
                    return;
                }
            }
            sendEmptyMessage(1);
        }
    }

    public RunnableC2211951Baw(PlayerController playerController, long j, int i) {
        this.c = playerController;
        this.a = j;
        this.b = i;
    }
}
