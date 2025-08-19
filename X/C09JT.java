package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: X.09JT, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09JT implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Runnable d;
    public final /* synthetic */ C09JW e;

    @Override // java.lang.Runnable
    public final void run() {
        final DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.09JV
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
        this.e.LIZJ.execute(new Runnable() { // from class: X.09JS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C09JT c09jt = this.b;
                C09JW c09jw = c09jt.e;
                if (c09jw.LJI == c09jt.c) {
                    List<T> list = c09jt.b;
                    DiffUtil.DiffResult diffResult = diffResultCalculateDiff;
                    Runnable runnable = c09jt.d;
                    Collection collection = c09jw.LJFF;
                    c09jw.LJ = list;
                    c09jw.LJFF = Collections.unmodifiableList(list);
                    diffResult.dispatchUpdatesTo(c09jw.LIZ);
                    c09jw.LIZ(collection, runnable);
                }
            }
        });
    }

    public C09JT(C09JW c09jw, List list, List list2, int i, Runnable runnable) {
        this.e = c09jw;
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = runnable;
    }
}
