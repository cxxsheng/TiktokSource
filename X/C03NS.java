package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.03NS, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03NS extends C03NQ {
    public static final C03NS d = new C03NS();
    public final String b = "playlet";
    public long c;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return "entertainment_last_drag_progress_time";
    }

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return "click_progress_bar";
    }

    @Override // X.C03NQ
    public final String LJIIJJI() {
        return this.b;
    }

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return new C8149030e();
    }

    public C03NS() {
        Object objLIZ = C414990G8w.LIZ("entertainment_last_drag_progress_time");
        if (objLIZ != null && (objLIZ instanceof Long)) {
            this.c = ((Number) objLIZ).longValue();
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03NT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C03NS c03ns = this.a;
                    c03ns.a.LIZ(Long.valueOf(c03ns.c));
                }
            });
        }
    }

    @Override // X.C03NQ
    public final void LJIIL(long j, JSONObject jSONObject) {
        this.c = j;
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03NU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C03NS c03ns = this.a;
                c03ns.a.LIZ(Long.valueOf(c03ns.c));
            }
        });
        Keva keva = C414990G8w.LIZ;
        C414990G8w.LIZIZ(Long.valueOf(this.c), this.b, "entertainment_last_drag_progress_time");
    }
}
