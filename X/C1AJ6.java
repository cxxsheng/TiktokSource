package X;

import Y.ARunnableS95S0300000_46;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1AJ6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AJ6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PagedList a;
    public final /* synthetic */ PagedList b;
    public final /* synthetic */ int c;
    public final /* synthetic */ PagedList d;
    public final /* synthetic */ Runnable e;
    public final /* synthetic */ C1AJ0 f;

    @Override // java.lang.Runnable
    public final void run() {
        final C1AJO<T> c1ajo = this.a.e;
        final C1AJO<T> c1ajo2 = this.b.e;
        final DiffUtil.ItemCallback diffCallback = this.f.LIZIZ.getDiffCallback();
        final int iLIZLLL = c1ajo.LIZLLL();
        int iLIZLLL2 = c1ajo2.LIZLLL();
        final int size = (c1ajo.size() - iLIZLLL) - c1ajo.LJ();
        final int size2 = (c1ajo2.size() - iLIZLLL2) - c1ajo2.LJ();
        final DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0y2B
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return size2;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return size;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                Object obj = c1ajo.get(i + iLIZLLL);
                C1AJO c1ajo3 = c1ajo2;
                Object obj2 = c1ajo3.get(i2 + c1ajo3.a);
                if (obj != null && obj2 != null) {
                    return diffCallback.getChangePayload(obj, obj2);
                }
                return null;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Object obj = c1ajo.get(i + iLIZLLL);
                C1AJO c1ajo3 = c1ajo2;
                Object obj2 = c1ajo3.get(i2 + c1ajo3.a);
                if (obj == obj2) {
                    return true;
                }
                if (obj != null && obj2 != null) {
                    return diffCallback.areContentsTheSame(obj, obj2);
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object obj = c1ajo.get(i + iLIZLLL);
                C1AJO c1ajo3 = c1ajo2;
                Object obj2 = c1ajo3.get(i2 + c1ajo3.a);
                if (obj == obj2) {
                    return true;
                }
                if (obj != null && obj2 != null) {
                    return diffCallback.areItemsTheSame(obj, obj2);
                }
                return false;
            }
        }, true);
        this.f.LIZJ.execute(new Runnable() { // from class: X.1AJ5
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 240
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1AJ5.run():void");
            }
        });
    }

    public C1AJ6(C1AJ0 c1aj0, PagedList pagedList, PagedList pagedList2, int i, PagedList pagedList3, ARunnableS95S0300000_46 aRunnableS95S0300000_46) {
        this.f = c1aj0;
        this.a = pagedList;
        this.b = pagedList2;
        this.c = i;
        this.d = pagedList3;
        this.e = aRunnableS95S0300000_46;
    }
}
