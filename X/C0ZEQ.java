package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEQ extends AbstractRunnableC1494860otV {
    public CallbackRunnable _d_p;
    public final int c;
    public final RecyclerView.RecycledViewPool d;
    public final InterfaceC900690ZEy e;

    @Override // java.lang.Runnable
    public final void run() {
        C888840Yn9 c888840Yn9;
        boolean z;
        RecyclerView.ViewHolder viewHolderLJI;
        RecyclerView.RecycledViewPool recycledViewPool = this.d;
        if ((recycledViewPool instanceof C888820Yn7) && (c888840Yn9 = (C888840Yn9) recycledViewPool) != null) {
            int i = this.c;
            synchronized (c888840Yn9) {
                C888850YnA c888850YnALJII = c888840Yn9.LJII(i);
                z = true;
                if (c888850YnALJII.LIZIZ.size() >= c888850YnALJII.LIZ - 1) {
                    z = false;
                }
            }
            if (z && (viewHolderLJI = this.e.LJI(this.c)) != null) {
                c888840Yn9.putRecycledView(viewHolderLJI);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0ZEQ(int i, RecyclerView.RecycledViewPool recycledViewPool, InterfaceC900690ZEy vhProducer) {
        Intrinsics.checkNotNullParameter(recycledViewPool, "recycledViewPool");
        Intrinsics.checkNotNullParameter(vhProducer, "vhProducer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchVHPreloadTask#");
        sb.append(i);
        super(StringBuilderCache.release(sb), "VHPreloadGroup", 10);
        this.c = i;
        this.d = recycledViewPool;
        this.e = vhProducer;
    }
}
