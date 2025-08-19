package X;

import com.bytedance.android.horizon.adapter.HorizonBreakUpPagerAdapter;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0tIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1663980tIH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HorizonBreakUpPagerAdapter.Entry a;

    public RunnableC1663980tIH(HorizonBreakUpPagerAdapter.Entry entry) {
        this.a = entry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HorizonBreakUpPagerAdapter.Entry entry = this.a;
        if (entry.LIZ == null) {
            entry.LIZ = entry.LIZIZ();
            Runnable runnable = new Runnable() { // from class: X.0tII
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HorizonBreakUpPagerAdapter.Entry entry2 = this.a.a;
                    HorizonPagerAdapter.Holder holder = entry2.LIZ;
                    if (holder != null) {
                        entry2.LIZ(holder);
                    }
                    HorizonBreakUpPagerAdapter.Entry entry3 = this.a.a;
                    LinkedList<Runnable> linkedList = entry3.LIZJ.f5536m;
                    TypeIntrinsics.asMutableCollection(linkedList).remove(entry3.LIZIZ);
                    this.a.a.LIZIZ = null;
                }
            };
            HorizonBreakUpPagerAdapter.Entry entry2 = this.a;
            LinkedList<Runnable> linkedList = entry2.LIZJ.f5536m;
            TypeIntrinsics.asMutableCollection(linkedList).remove(entry2.LIZIZ);
            HorizonBreakUpPagerAdapter.Entry entry3 = this.a;
            entry3.LIZIZ = runnable;
            entry3.LIZJ(runnable);
        }
    }
}
