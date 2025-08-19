package X;

import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0XMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class RunnableC851680XMl implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Runnable d;
    public final /* synthetic */ AsyncListDiffer e;

    @Override // java.lang.Runnable
    public final void run() {
        final DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0XMm
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.a.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.a.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Object obj = this.a.a.get(i);
                Object obj2 = this.a.b.get(i2);
                if (obj != null) {
                    if (obj2 != null) {
                        return this.a.e.LIZIZ.getDiffCallback().areContentsTheSame(obj, obj2);
                    }
                } else if (obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object obj = this.a.a.get(i);
                Object obj2 = this.a.b.get(i2);
                if (obj != null) {
                    if (obj2 != null) {
                        return this.a.e.LIZIZ.getDiffCallback().areItemsTheSame(obj, obj2);
                    }
                    return false;
                }
                if (obj2 == null) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                Object obj = this.a.a.get(i);
                Object obj2 = this.a.b.get(i2);
                if (obj != null && obj2 != null) {
                    return this.a.e.LIZIZ.getDiffCallback().getChangePayload(obj, obj2);
                }
                throw new AssertionError();
            }
        });
        this.e.LIZJ.execute(new Runnable() { // from class: X.0XMk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC851680XMl runnableC851680XMl = this.b;
                AsyncListDiffer asyncListDiffer = runnableC851680XMl.e;
                if (asyncListDiffer.LJFF == runnableC851680XMl.c) {
                    asyncListDiffer.LIZ(runnableC851680XMl.b, diffResultCalculateDiff, runnableC851680XMl.d);
                }
            }
        });
    }

    public RunnableC851680XMl(AsyncListDiffer asyncListDiffer, List list, List list2, int i, Runnable runnable) {
        this.e = asyncListDiffer;
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = runnable;
    }
}
