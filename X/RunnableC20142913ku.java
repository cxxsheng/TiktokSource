package X;

import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.toutiao.proxyserver.Preloader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.13ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20142913ku implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Preloader a;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a.LIZ) {
            int size = this.a.LIZ.size();
            for (int i = 0; i < size; i++) {
                SparseArray<Map<String, C20143913l4>> sparseArray = this.a.LIZ;
                Map<String, C20143913l4> map = sparseArray.get(sparseArray.keyAt(i));
                if (map != null) {
                    arrayList.addAll(map.values());
                    map.clear();
                }
            }
            this.a.LIZIZ.clear();
        }
        Preloader preloader = this.a;
        preloader.getClass();
        C20146313lS.LJIIIIZZ(new RunnableC20143313ky(preloader));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C20143913l4 c20143913l4 = (C20143913l4) it.next();
            c20143913l4.LJIIIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreloadTask: ");
            sb.append(c20143913l4);
            sb.append(", canceled!!!");
            C13VE.LJFF("TAG_PROXY_Preloader", StringBuilderCache.release(sb), null);
        }
    }

    public RunnableC20142913ku(Preloader preloader) {
        this.a = preloader;
    }
}
