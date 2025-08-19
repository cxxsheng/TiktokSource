package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0IRV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0IRX a;

    public C0IRV(C0IRX c0irx) {
        this.a = c0irx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONArray jSONArray = new JSONArray();
        C0IRX c0irx = this.a;
        synchronized (c0irx.LIZIZ) {
            Iterator<C470670IRa> it = c0irx.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C470670IRa next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C470670IRa c470670IRa = next;
                if (c470670IRa.LIZJ != 3) {
                    jSONArray.put(c470670IRa.LIZLLL());
                }
            }
        }
        this.a.LIZ.storeString("nearline_line_cache", jSONArray.toString());
    }
}
