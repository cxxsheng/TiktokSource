package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z7L implements Runnable {
    public CallbackRunnable _d_p;
    public final CachalotContext a;
    public final String b;
    public final String c;
    public final RecyclerView.RecycledViewPool d;
    public final C0Z7M e;
    public final String f;

    @Override // java.lang.Runnable
    public final void run() {
        C888840Yn9 c888840Yn9;
        boolean z;
        RecyclerView.RecycledViewPool recycledViewPool = this.d;
        if ((recycledViewPool instanceof C888840Yn9) && (c888840Yn9 = (C888840Yn9) recycledViewPool) != null) {
            C0Z7M c0z7m = this.e;
            if (c0z7m == null) {
                CachalotALog.LIZJ(this.f, "VHProducer is null", null);
                return;
            }
            int iLJJIIJ = c0z7m.LJJIIJ(this.a, this.b, this.c);
            synchronized (c888840Yn9) {
                C888850YnA c888850YnALJII = c888840Yn9.LJII(iLJJIIJ);
                if (c888850YnALJII.LIZIZ.size() < c888850YnALJII.LIZ - 1) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                this.a.LJIIIZ = true;
                RecyclerView.ViewHolder viewHolderLJI = this.e.LJI(iLJJIIJ);
                this.a.LJIIIZ = false;
                if (viewHolderLJI != null) {
                    String str = this.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("viewHolder produced, cardType: ");
                    sb.append(this.c);
                    sb.append(", viewType: ");
                    sb.append(iLJJIIJ);
                    CachalotALog.LJ(str, StringBuilderCache.release(sb));
                    c888840Yn9.putRecycledView(viewHolderLJI);
                    return;
                }
                return;
            }
            String str2 = this.f;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not needPreloadHolder, cardType: ");
            sb2.append(this.c);
            sb2.append(", viewType: ");
            sb2.append(iLJJIIJ);
            CachalotALog.LJ(str2, StringBuilderCache.release(sb2));
            return;
        }
        CachalotALog.LIZJ(this.f, "not FeedRecycledViewPool", null);
    }

    public C0Z7L(CachalotContext cachalotContext, String renderType, String cardType, RecyclerView.RecycledViewPool recycledViewPool, C0Z7M c0z7m) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.a = cachalotContext;
        this.b = renderType;
        this.c = cardType;
        this.d = recycledViewPool;
        this.e = c0z7m;
        this.f = "FeedVHPreloadRunnable";
    }
}
