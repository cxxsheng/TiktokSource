package X;

import android.util.SparseIntArray;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Lazy;

/* renamed from: X.0bfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986330bfI extends RecyclerView.RecycledViewPool implements InterfaceC985370bdk {
    public InterfaceC986310bfG LIZ;
    public final InterfaceC985790beQ LIZIZ;
    public final RecyclerView.RecycledViewPool LIZJ;
    public final SparseIntArray LIZLLL;
    public final SparseIntArray LJ;
    public boolean LJFF;
    public int LJI;

    public C986330bfI() {
        this(new RecyclerView.RecycledViewPool(), null, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final int size() {
        int size = this.LIZLLL.size();
        int iValueAt = 0;
        for (int i = 0; i < size; i++) {
            iValueAt += this.LIZLLL.valueAt(i);
        }
        return iValueAt;
    }

    @Override // X.InterfaceC985370bdk
    public final ArrayList<RecyclerView.ViewHolder> LJI() {
        ArrayList<RecyclerView.ViewHolder> arrayList = new ArrayList<>();
        for (int i = 0; i < this.LIZJ.mScrap.size(); i++) {
            arrayList.addAll(this.LIZJ.mScrap.valueAt(i).LIZ);
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void clear() throws IOException {
        int size = this.LIZLLL.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.LIZLLL.keyAt(i);
            RecyclerView.ViewHolder recycledView = this.LIZJ.getRecycledView(iKeyAt);
            while (recycledView != null) {
                destroyViewHolder(recycledView);
                recycledView = this.LIZJ.getRecycledView(iKeyAt);
            }
        }
        this.LIZLLL.clear();
        super.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // X.InterfaceC985370bdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ() {
        /*
            r9 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            android.util.SparseIntArray r0 = r9.LIZLLL
            int r8 = r0.size()
            r5 = 0
            r7 = 0
            r4 = 0
        Le:
            if (r7 >= r8) goto L4d
            android.util.SparseIntArray r0 = r9.LIZLLL
            int r3 = r0.keyAt(r7)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r9.getRecycledView(r3)
        L1a:
            if (r2 == 0) goto L4a
            boolean r0 = r2 instanceof X.AbstractC988070bi6
            if (r0 == 0) goto L31
            r1 = r2
            X.0bi6 r1 = (X.AbstractC988070bi6) r1
            boolean r0 = r1 instanceof X.C991940boL
            if (r0 == 0) goto L31
            int r4 = r4 + 1
            r1.release()
        L2c:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r9.getRecycledView(r3)
            goto L1a
        L31:
            boolean r0 = r2 instanceof X.AbstractC991550bni
            if (r0 == 0) goto L46
            r1 = r2
            X.0bni r1 = (X.AbstractC991550bni) r1
            com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView<? extends X.0boi> r0 = r1.d
            if (r0 == 0) goto L46
            boolean r0 = r0 instanceof com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView
            if (r0 == 0) goto L46
            int r4 = r4 + 1
            r1.release()
            goto L2c
        L46:
            r6.add(r2)
            goto L2c
        L4a:
            int r7 = r7 + 1
            goto Le
        L4d:
            int r0 = r6.size()
            if (r5 >= r0) goto L61
            java.lang.Object r0 = r6.get(r5)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r0
            if (r0 == 0) goto L5e
            r9.putRecycledView(r0)
        L5e:
            int r5 = r5 + 1
            goto L4d
        L61:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C986330bfI.LIZIZ():int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final int getRecycledViewCount(int i) {
        return this.LIZLLL.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final RecyclerView.ViewHolder getRecycledView(int i) {
        int i2;
        RecyclerView.ViewHolder recycledView = this.LIZJ.getRecycledView(i);
        if (recycledView != null && this.LIZLLL.indexOfKey(i) >= 0 && (i2 = this.LIZLLL.get(i)) > 0) {
            this.LIZLLL.put(i, i2 - 1);
        }
        return recycledView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void destroyViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r3) throws java.io.IOException {
        /*
            r2 = this;
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2RecyclerViewPoolReleaseOptExp.LIZ()
            if (r0 == 0) goto L17
            boolean r0 = r3 instanceof X.AbstractC988070bi6
            if (r0 == 0) goto L1e
            r1 = r3
            X.0bi6 r1 = (X.AbstractC988070bi6) r1
            r1.getClass()
            boolean r0 = r1 instanceof X.C991940boL
            if (r0 == 0) goto L1e
            r1.release()
        L17:
            android.view.View r1 = r3.itemView
            boolean r0 = r1 instanceof java.io.Closeable
            if (r0 == 0) goto L36
            goto L31
        L1e:
            boolean r0 = r3 instanceof X.AbstractC991550bni
            if (r0 == 0) goto L17
            r1 = r3
            X.0bni r1 = (X.AbstractC991550bni) r1
            com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView<? extends X.0boi> r0 = r1.d
            if (r0 == 0) goto L17
            boolean r0 = r0 instanceof com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView
            if (r0 == 0) goto L17
            r1.release()
            goto L17
        L31:
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Exception -> L36
            r1.close()     // Catch: java.lang.Exception -> L36
        L36:
            boolean r0 = r3 instanceof java.io.Closeable
            if (r0 == 0) goto L3f
            java.io.Closeable r3 = (java.io.Closeable) r3     // Catch: java.lang.Exception -> L3f
            r3.close()     // Catch: java.lang.Exception -> L3f
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C986330bfI.destroyViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0118  */
    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void putRecycledView(androidx.recyclerview.widget.RecyclerView.ViewHolder r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C986330bfI.putRecycledView(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void factorInBindTime(int i, long j) {
        if (this.LIZ != null && this.LJFF) {
            Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
            if (NearbyC2FeedPreRenderExp.LJIILIIL) {
                super.factorInBindTime(i, 0L);
                return;
            }
        }
        super.factorInBindTime(i, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void factorInCreateTime(int i, long j) {
        if (this.LIZ != null && this.LJFF) {
            Lazy lazy = NearbyC2FeedPreRenderExp.LIZ;
            if (NearbyC2FeedPreRenderExp.LJIILIIL) {
                super.factorInCreateTime(i, 0L);
                return;
            }
        }
        super.factorInCreateTime(i, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void setMaxRecycledViews(int i, int i2) throws IOException {
        RecyclerView.ViewHolder recycledView = this.LIZJ.getRecycledView(i);
        while (recycledView != null) {
            destroyViewHolder(recycledView);
            recycledView = this.LIZJ.getRecycledView(i);
        }
        this.LJ.put(i, i2);
        this.LIZLLL.put(i, 0);
        this.LIZJ.setMaxRecycledViews(i, i2);
    }

    public C986330bfI(RecyclerView.RecycledViewPool recycledViewPool, NearbyC2FeedPrerenderPoolManager nearbyC2FeedPrerenderPoolManager, InterfaceC985790beQ interfaceC985790beQ) {
        this.LIZLLL = new SparseIntArray();
        this.LJ = new SparseIntArray();
        this.LJFF = false;
        this.LJI = 20;
        this.LIZJ = recycledViewPool;
        this.LIZ = nearbyC2FeedPrerenderPoolManager;
        this.LIZIZ = interfaceC985790beQ;
    }
}
