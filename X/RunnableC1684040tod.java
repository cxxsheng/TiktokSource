package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.cover.OCoverViewPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0tod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1684040tod implements Runnable {
    public CallbackRunnable _d_p;
    public final long a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ OCoverViewPresenter d;

    @Override // java.lang.Runnable
    public final void run() {
        String strId;
        if (this.b && this.c) {
            this.b = false;
            this.d.U("tryShowCoverAfterDelay");
            return;
        }
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.d.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInDelayShowTime=");
        sb.append(this.b);
        sb.append(", isCoverShow=");
        sb.append(this.c);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1684060tof interfaceC1684060tof = this.d.i;
        if (interfaceC1684060tof != null) {
            strId = interfaceC1684060tof.id();
        } else {
            strId = null;
        }
        DPlayerLogger.LJIIIIZZ(dClientConfig, "OCoverViewPresenter", "tryShowCoverAfterDelay", strRelease, strId, 32);
    }

    public RunnableC1684040tod(OCoverViewPresenter oCoverViewPresenter) {
        this.d = oCoverViewPresenter;
        this.a = oCoverViewPresenter.d.LJII;
    }
}
