package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* renamed from: X.16Uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20825516Uo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C16US a;
    public final /* synthetic */ C20825316Um b;

    public RunnableC20825516Uo(C16US c16us, C20825316Um c20825316Um) {
        this.a = c16us;
        this.b = c20825316Um;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16US c16us = this.a;
        if (c16us.LIZ) {
            C20825316Um c20825316Um = this.b;
            Pair<C20825916Us, LynxLoader> pair = c16us.LIZIZ;
            c20825316Um.getClass();
            boolean z = true;
            if (pair.getFirst().LIZIZ == LynxLoadDispatcher.LoadType.CACHE) {
                c20825316Um.d.LIZIZ(pair.getFirst(), pair.getSecond());
                if (!((ArrayList) c20825316Um.c.LIZLLL).isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cache task ");
                    sb.append(pair.getFirst().LIZJ);
                    sb.append(" complete,but has normal now");
                    StringBuilderCache.release(sb);
                    return;
                }
                if (!((ArrayList) c20825316Um.d.LIZ).isEmpty()) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cache task ");
                sb2.append(pair.getFirst().LIZJ);
                sb2.append(" complete,and all high tasks are done,just run waiting tasks");
                StringBuilderCache.release(sb2);
                if (c20825316Um.g.get() != 0) {
                    return;
                }
                Iterator it = ((ArrayList) c20825316Um.d.LIZJ).iterator();
                while (it.hasNext()) {
                    c20825316Um.LIZLLL(false, (C20825916Us) it.next());
                }
                ((ArrayList) c20825316Um.d.LIZJ).clear();
                return;
            }
            c20825316Um.c.LIZIZ(pair.getFirst(), pair.getSecond());
            C20825716Uq c20825716Uq = c20825316Um.c;
            if (!(!((ArrayList) c20825716Uq.LIZ).isEmpty()) && !(!((ArrayList) c20825716Uq.LIZIZ).isEmpty())) {
                z = false;
            }
            if (!z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("normal task ");
                sb3.append(pair.getFirst().LIZJ);
                sb3.append(" complete,and all high tasks are done,just run waiting tasks");
                StringBuilderCache.release(sb3);
                if (c20825316Um.g.get() != 0) {
                    return;
                }
                Iterator it2 = ((ArrayList) c20825316Um.c.LIZJ).iterator();
                while (it2.hasNext()) {
                    c20825316Um.LIZLLL(false, (C20825916Us) it2.next());
                }
                ((ArrayList) c20825316Um.c.LIZJ).clear();
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("normal task ");
            sb4.append(pair.getFirst().LIZJ);
            sb4.append(" complete,but has high task running");
            StringBuilderCache.release(sb4);
            return;
        }
        C20825316Um c20825316Um2 = this.b;
        Pair<C20825916Us, LynxLoader> pair2 = c16us.LIZIZ;
        c20825316Um2.getClass();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("normal task:");
        sb5.append(pair2.getFirst().LIZJ);
        sb5.append('(');
        sb5.append(pair2.getFirst().LIZIZ);
        sb5.append(") has complete now");
        StringBuilderCache.release(sb5);
        if (pair2.getFirst().LIZIZ == LynxLoadDispatcher.LoadType.NORMAL) {
            c20825316Um2.c.LIZIZ(pair2.getFirst(), pair2.getSecond());
        } else {
            c20825316Um2.d.LIZIZ(pair2.getFirst(), pair2.getSecond());
        }
    }
}
