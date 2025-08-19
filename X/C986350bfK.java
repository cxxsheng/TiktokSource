package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2RecyclerViewPoolReleaseOptExp;
import java.util.ArrayList;

/* renamed from: X.0bfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986350bfK extends RecyclerView.RecycledViewPool implements InterfaceC985370bdk {
    @Override // X.InterfaceC985370bdk
    public final ArrayList<RecyclerView.ViewHolder> LJI() {
        ArrayList<RecyclerView.ViewHolder> arrayList = new ArrayList<>();
        for (int i = 0; i < this.mScrap.size(); i++) {
            arrayList.addAll(this.mScrap.valueAt(i).LIZ);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    @Override // X.InterfaceC985370bdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ() {
        /*
            r9 = this;
            android.util.SparseArray<X.0bfO> r0 = r9.mScrap
            int r7 = r0.size()
            r6 = 0
            r8 = 0
        L8:
            if (r6 >= r7) goto L74
            android.util.SparseArray<X.0bfO> r0 = r9.mScrap
            int r1 = r0.keyAt(r6)
            android.util.SparseArray<X.0bfO> r0 = r9.mScrap
            java.lang.Object r1 = r0.get(r1)
            X.0bfO r1 = (X.C986390bfO) r1
            if (r1 == 0) goto L6f
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r1.LIZ
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6f
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r5 = r1.LIZ
            int r0 = r5.size()
            int r4 = r0 + (-1)
            r3 = 0
        L2b:
            if (r4 < 0) goto L70
            java.lang.Object r0 = r5.get(r4)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r0
            boolean r0 = r0.isAttachedToTransitionOverlay()
            if (r0 != 0) goto L55
            java.lang.Object r2 = r5.get(r4)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r2
            boolean r0 = r2 instanceof X.AbstractC988070bi6
            if (r0 == 0) goto L58
            r1 = r2
            X.0bi6 r1 = (X.AbstractC988070bi6) r1
            r1.getClass()
            boolean r0 = r1 instanceof X.C991940boL
            if (r0 == 0) goto L58
            int r3 = r3 + 1
            r1.release()
            r5.remove(r4)
        L55:
            int r4 = r4 + (-1)
            goto L2b
        L58:
            boolean r0 = r2 instanceof X.AbstractC991550bni
            if (r0 == 0) goto L55
            X.0bni r2 = (X.AbstractC991550bni) r2
            com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView<? extends X.0boi> r0 = r2.d
            if (r0 == 0) goto L55
            boolean r0 = r0 instanceof com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView
            if (r0 == 0) goto L55
            int r3 = r3 + 1
            r2.release()
            r5.remove(r4)
            goto L55
        L6f:
            r3 = 0
        L70:
            int r8 = r8 + r3
            int r6 = r6 + 1
            goto L8
        L74:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C986350bfK.LIZIZ():int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void putRecycledView(RecyclerView.ViewHolder viewHolder) {
        if (NearbyC2RecyclerViewPoolReleaseOptExp.LIZ()) {
            int itemViewType = viewHolder.getItemViewType();
            if (this.mScrap.get(itemViewType).LIZIZ <= getRecycledViewCount(itemViewType)) {
                if (viewHolder instanceof AbstractC988070bi6) {
                    AbstractC988070bi6 abstractC988070bi6 = (AbstractC988070bi6) viewHolder;
                    if (abstractC988070bi6 instanceof C991940boL) {
                        abstractC988070bi6.release();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        super.putRecycledView(viewHolder);
    }
}
