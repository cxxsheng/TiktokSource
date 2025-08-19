package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0IRP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0IRQ a;

    public C0IRP(C0IRQ c0irq) {
        this.a = c0irq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONArray jSONArray = new JSONArray();
        C0IRQ c0irq = this.a;
        synchronized (c0irq.LIZIZ) {
            Iterator<C0IRN> it = c0irq.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0IRN next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0IRN c0irn = next;
                if (c0irn.LIZJ != 3) {
                    jSONArray.put(c0irn.LIZLLL());
                }
            }
        }
        jSONArray.put(this.a.LIZJ.LIZLLL());
        this.a.LIZ.storeString("nearline_daily_cache", jSONArray.toString());
    }
}
