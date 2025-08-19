package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.radar.SimRadar;

/* renamed from: X.1I0X, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I0X implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1I0V a;

    public C1I0X(C1I0V c1i0v) {
        this.a = c1i0v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1I0V c1i0v = this.a;
        if (!c1i0v.e && !c1i0v.d) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Thread(");
            sb.append(this.a.a.getName());
            sb.append("#{");
            sb.append(this.a.a.getThreadId());
            sb.append("}) startBlockTest.");
            SimRadar.keyScan(c1i0v, StringBuilderCache.release(sb), new Object[0]);
            final C1I0V c1i0v2 = this.a;
            c1i0v2.e = true;
            c1i0v2.h.post(new Runnable() { // from class: X.1I0Z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1i0v2.LIZ();
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Thread(");
        sb2.append(this.a.a.getName());
        sb2.append("#{");
        sb2.append(this.a.a.getThreadId());
        sb2.append("}) has startBlockTest before.");
        SimRadar.keyScan(c1i0v, StringBuilderCache.release(sb2), new Object[0]);
    }
}
