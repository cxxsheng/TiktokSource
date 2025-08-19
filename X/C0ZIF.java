package X;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZIF, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZIF extends C0ZIT {
    public final C0Z65 d;
    public final Set<InterfaceC1177850geC> e;
    public final Set<InterfaceC901630ZIo> f;

    @Override // X.InterfaceC1177480gdb
    public final AppBarLayout Pa() {
        return null;
    }

    @Override // X.InterfaceC1177480gdb
    public final int Zf() {
        return 0;
    }

    @Override // X.InterfaceC1177480gdb
    public final void rW0(RecyclerView recyclerView, AppBarLayout appBarLayout) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
    }

    @Override // X.InterfaceC1177480gdb
    public final DoubleBallSwipeRefreshLayout refreshLayout() {
        return null;
    }

    @Override // X.InterfaceC1177480gdb
    public final boolean z20() {
        return false;
    }

    @Override // X.InterfaceC1177480gdb
    public final int A10() {
        return this.d.H();
    }

    @Override // X.C0ZIT, X.InterfaceC1177480gdb
    public final int ge() {
        return this.d.ge();
    }

    @Override // X.InterfaceC1177480gdb
    public final void reset() {
        this.d.e0();
    }

    @Override // X.InterfaceC1177480gdb
    public final void release() {
        this.e.clear();
        reset();
    }

    @Override // X.InterfaceC1177480gdb
    public final void Va() {
        float fH = this.d.H();
        Iterator<InterfaceC1177850geC> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LIZ(fH);
        }
        Iterator<InterfaceC901630ZIo> it2 = this.f.iterator();
        while (it2.hasNext()) {
            it2.next().Mq(-fH);
        }
    }

    @Override // X.InterfaceC1177480gdb
    public final void Ye(InterfaceC901630ZIo scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        this.f.remove(scrollListener);
    }

    @Override // X.InterfaceC1177480gdb
    public final void ng(InterfaceC901630ZIo scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        this.f.add(scrollListener);
    }

    @Override // X.InterfaceC1177480gdb
    public final void x6(InterfaceC1177850geC scrollViewHolder) {
        Intrinsics.checkNotNullParameter(scrollViewHolder, "scrollViewHolder");
        this.e.contains(scrollViewHolder);
        this.e.add(scrollViewHolder);
    }

    public C0ZIF(C0Z65 feedContainerCore) {
        Intrinsics.checkNotNullParameter(feedContainerCore, "feedContainerCore");
        this.d = feedContainerCore;
        this.e = new LinkedHashSet();
        this.f = new LinkedHashSet();
    }

    @Override // X.InterfaceC1177480gdb
    public final void Gg(Set<InterfaceC1177850geC> mScrollViews) {
        Intrinsics.checkNotNullParameter(mScrollViews, "mScrollViews");
        Iterator<InterfaceC1177850geC> it = mScrollViews.iterator();
        while (it.hasNext()) {
            this.e.remove(it.next());
        }
    }

    @Override // X.InterfaceC1177480gdb
    public final int oh(int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            return this.d.c0(i, i2);
        }
        return 0;
    }
}
