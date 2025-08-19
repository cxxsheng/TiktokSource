package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import okio.ForwardingTimeout;
import okio.Source;
import okio.Timeout;

/* renamed from: X.1A7V, reason: invalid class name */
/* loaded from: classes41.dex */
public abstract class C1A7V implements Source {
    public final ForwardingTimeout a;
    public boolean b;
    public final /* synthetic */ C1A7F c;

    @Override // okio.Source
    public final Timeout timeout() {
        return this.a;
    }

    public final void LIZIZ() throws IOException {
        C1A7F c1a7f = this.c;
        if (c1a7f.LJ == 6) {
            return;
        }
        c1a7f.LJ = 6;
        C1A76 c1a76 = c1a7f.LIZ;
        if (c1a76 != null) {
            c1a76.LIZIZ(true, false, false);
            C1A7F c1a7f2 = this.c;
            c1a7f2.LIZ.LJ(c1a7f2);
        }
    }

    public final void LIZ() throws IOException {
        if (this.c.LJ == 5) {
            ForwardingTimeout forwardingTimeout = this.a;
            Timeout timeoutDelegate = forwardingTimeout.delegate();
            forwardingTimeout.setDelegate(Timeout.NONE);
            timeoutDelegate.clearDeadline();
            timeoutDelegate.clearTimeout();
            C1A7F c1a7f = this.c;
            c1a7f.LJ = 6;
            C1A76 c1a76 = c1a7f.LIZ;
            if (c1a76 != null) {
                c1a76.LJ(c1a7f);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state: ");
        sb.append(this.c.LJ);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public C1A7V(C1A7F c1a7f) {
        this.c = c1a7f;
        this.a = new ForwardingTimeout(c1a7f.LIZIZ.timeout());
    }
}
