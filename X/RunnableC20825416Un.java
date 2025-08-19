package X;

import com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher;
import com.bytedance.locallife.pdp.container.view.lynx.LynxLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* renamed from: X.16Un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20825416Un implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C16UR a;
    public final /* synthetic */ C20825216Ul b;

    public RunnableC20825416Un(C16UR c16ur, C20825216Ul c20825216Ul) {
        this.a = c16ur;
        this.b = c20825216Ul;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16UR c16ur = this.a;
        if (c16ur.LIZ) {
            C20825216Ul c20825216Ul = this.b;
            Pair<C20825816Ur, LynxLoader> pair = c16ur.LIZIZ;
            c20825216Ul.getClass();
            boolean z = true;
            if (pair.getFirst().LIZIZ == LynxLoadDispatcher.LoadType.CACHE) {
                c20825216Ul.d.LIZIZ(pair.getFirst(), pair.getSecond());
                if (!((ArrayList) c20825216Ul.c.LIZLLL).isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cache task ");
                    sb.append(pair.getFirst().LIZJ);
                    sb.append(" complete,but has normal now");
                    StringBuilderCache.release(sb);
                    C20825216Ul.LJ();
                    return;
                }
                if (!((ArrayList) c20825216Ul.d.LIZ).isEmpty()) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cache task ");
                sb2.append(pair.getFirst().LIZJ);
                sb2.append(" complete,and all high tasks are done,just run waiting tasks");
                StringBuilderCache.release(sb2);
                C20825216Ul.LJ();
                if (c20825216Ul.g.get() != 0) {
                    return;
                }
                Iterator it = ((ArrayList) c20825216Ul.d.LIZJ).iterator();
                while (it.hasNext()) {
                    c20825216Ul.LIZLLL(false, (C20825816Ur) it.next());
                }
                ((ArrayList) c20825216Ul.d.LIZJ).clear();
                return;
            }
            c20825216Ul.c.LIZIZ(pair.getFirst(), pair.getSecond());
            C20825616Up c20825616Up = c20825216Ul.c;
            if (!(!((ArrayList) c20825616Up.LIZ).isEmpty()) && !(!((ArrayList) c20825616Up.LIZIZ).isEmpty())) {
                z = false;
            }
            if (!z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("normal task ");
                sb3.append(pair.getFirst().LIZJ);
                sb3.append(" complete,and all high tasks are done,just run waiting tasks");
                StringBuilderCache.release(sb3);
                C20825216Ul.LJ();
                if (c20825216Ul.g.get() != 0) {
                    return;
                }
                Iterator it2 = ((ArrayList) c20825216Ul.c.LIZJ).iterator();
                while (it2.hasNext()) {
                    c20825216Ul.LIZLLL(false, (C20825816Ur) it2.next());
                }
                ((ArrayList) c20825216Ul.c.LIZJ).clear();
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("normal task ");
            sb4.append(pair.getFirst().LIZJ);
            sb4.append(" complete,but has high task running");
            StringBuilderCache.release(sb4);
            C20825216Ul.LJ();
            return;
        }
        C20825216Ul c20825216Ul2 = this.b;
        Pair<C20825816Ur, LynxLoader> pair2 = c16ur.LIZIZ;
        c20825216Ul2.getClass();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("normal task:");
        sb5.append(pair2.getFirst().LIZJ);
        sb5.append('(');
        sb5.append(pair2.getFirst().LIZIZ);
        sb5.append(") has complete now");
        StringBuilderCache.release(sb5);
        C20825216Ul.LJ();
        if (pair2.getFirst().LIZIZ == LynxLoadDispatcher.LoadType.NORMAL) {
            c20825216Ul2.c.LIZIZ(pair2.getFirst(), pair2.getSecond());
        } else {
            c20825216Ul2.d.LIZIZ(pair2.getFirst(), pair2.getSecond());
        }
    }
}
