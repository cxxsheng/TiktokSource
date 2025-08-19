package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.12sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC19937412sr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C19948512ue c;

    public RunnableC19937412sr(ArrayList arrayList, String str, C19948512ue c19948512ue) {
        this.a = arrayList;
        this.b = str;
        this.c = c19948512ue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            final InterfaceC19936012sd interfaceC19936012sd = (InterfaceC19936012sd) it.next();
            Runnable runnable = new Runnable() { // from class: X.12ss
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC19936012sd interfaceC19936012sd2 = interfaceC19936012sd;
                    RunnableC19937412sr runnableC19937412sr = this.a;
                    interfaceC19936012sd2.onSmartCommonEvent(runnableC19937412sr.b, runnableC19937412sr.c);
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify common listener:");
            sb.append(interfaceC19936012sd);
            sb.append(" event:");
            sb.append(this.b);
            C20012013Br.LIZ(runnable, StringBuilderCache.release(sb));
        }
    }
}
