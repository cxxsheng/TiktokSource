package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0IRR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0IRU a;

    public C0IRR(C0IRU c0iru) {
        this.a = c0iru;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONArray jSONArray = new JSONArray();
        C0IRU c0iru = this.a;
        synchronized (c0iru.LIZIZ) {
            int size = c0iru.LIZIZ.size();
            Iterator<C0IRT> it = c0iru.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            int i = 0;
            while (it.hasNext()) {
                C0IRT next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0IRT c0irt = next;
                if (c0irt.LIZJ != 3 || i == size - 1) {
                    jSONArray.put(c0irt.LIZLLL());
                }
                i++;
            }
        }
        this.a.LIZ.storeString("nearline_session_cache", jSONArray.toString());
    }
}
