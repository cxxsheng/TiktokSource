package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285281EQh {
    public final ConcatAdapter LIZ;
    public final List<C2285291EQi> LIZIZ;
    public final List<WeakReference<RecyclerView>> LIZJ;
    public final IdentityHashMap<RecyclerView.ViewHolder, C2285291EQi> LIZLLL;
    public final InterfaceC2285361EQp LJ;
    public final ConcatAdapter.Config.StableIdMode LJFF;
    public final InterfaceC2285351EQo LJI;
    public final C2285331EQm LJII;

    public final int LIZIZ(C2285291EQi c2285291EQi) {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        int i = 0;
        while (it.hasNext()) {
            C2285291EQi c2285291EQi2 = (C2285291EQi) it.next();
            if (Intrinsics.areEqual(c2285291EQi2, c2285291EQi)) {
                break;
            }
            i += c2285291EQi2.LIZJ;
        }
        return i;
    }

    public final int LJ(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        int size = ((ArrayList) this.LIZIZ).size();
        for (int i = 0; i < size; i++) {
            if (((C2285291EQi) ((ArrayList) this.LIZIZ).get(i)).LIZ == adapter) {
                return i;
            }
        }
        return -1;
    }

    public final C20300914Ou LIZJ(int i) {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        int i2 = i;
        while (it.hasNext()) {
            C2285291EQi c2285291EQi = (C2285291EQi) it.next();
            int i3 = c2285291EQi.LIZJ;
            if (i3 > i2) {
                return new C20300914Ou(c2285291EQi, i2);
            }
            i2 -= i3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot find wrapper for ");
        sb.append(i);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final C2285291EQi LIZLLL(RecyclerView.ViewHolder viewHolder) {
        C2285291EQi c2285291EQi = this.LIZLLL.get(viewHolder);
        if (c2285291EQi != null) {
            return c2285291EQi;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot find wrapper for ");
        sb.append(viewHolder);
        sb.append(", seems like it is not bound by this adapter: ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1EQm] */
    public C2285281EQh(ConcatAdapter concatAdapter, ConcatAdapter.Config config) {
        InterfaceC2285351EQo c2285381EQr;
        Intrinsics.checkNotNullParameter(concatAdapter, "concatAdapter");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = concatAdapter;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        this.LIZLLL = new IdentityHashMap<>();
        config.getClass();
        this.LJ = new C2285301EQj();
        ConcatAdapter.Config.StableIdMode stableIdMode = config.LIZ;
        this.LJFF = stableIdMode;
        if (stableIdMode == ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS) {
            c2285381EQr = new InterfaceC2285351EQo() { // from class: X.1EQt
                public final C2285431EQw LIZ = new InterfaceC2285421EQv() { // from class: X.1EQw
                    @Override // X.InterfaceC2285421EQv
                    public final long LIZ(long j) {
                        return -1L;
                    }
                };

                @Override // X.InterfaceC2285351EQo
                public final InterfaceC2285421EQv LIZ() {
                    return this.LIZ;
                }
            };
        } else if (stableIdMode == ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS) {
            c2285381EQr = new C2285381EQr();
        } else if (stableIdMode == ConcatAdapter.Config.StableIdMode.SHARED_STABLE_IDS) {
            c2285381EQr = new InterfaceC2285351EQo() { // from class: X.1EQu
                public final C2285441EQx LIZ = new InterfaceC2285421EQv() { // from class: X.1EQx
                    @Override // X.InterfaceC2285421EQv
                    public final long LIZ(long j) {
                        return j;
                    }
                };

                @Override // X.InterfaceC2285351EQo
                public final InterfaceC2285421EQv LIZ() {
                    return this.LIZ;
                }
            };
        } else {
            throw new IllegalArgumentException("unknown stable id mode");
        }
        this.LJI = c2285381EQr;
        this.LJII = new InterfaceC2285341EQn() { // from class: X.1EQm
            @Override // X.InterfaceC2285341EQn
            public final void LIZIZ(C2285291EQi wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                this.LIZ.LIZ.notifyDataSetChanged();
            }

            @Override // X.InterfaceC2285341EQn
            public final void LIZ(C2285291EQi nestedAdapterWrapper, int i, int i2) {
                Intrinsics.checkNotNullParameter(nestedAdapterWrapper, "nestedAdapterWrapper");
                this.LIZ.LIZ.notifyItemRangeRemoved(i + this.LIZ.LIZIZ(nestedAdapterWrapper), i2);
            }

            @Override // X.InterfaceC2285341EQn
            public final void LIZJ(C2285291EQi nestedAdapterWrapper, int i, int i2) {
                Intrinsics.checkNotNullParameter(nestedAdapterWrapper, "nestedAdapterWrapper");
                int iLIZIZ = this.LIZ.LIZIZ(nestedAdapterWrapper);
                this.LIZ.LIZ.notifyItemMoved(i + iLIZIZ, i2 + iLIZIZ);
            }

            @Override // X.InterfaceC2285341EQn
            public final void LJ(C2285291EQi nestedAdapterWrapper, int i, int i2) {
                Intrinsics.checkNotNullParameter(nestedAdapterWrapper, "nestedAdapterWrapper");
                this.LIZ.LIZ.notifyItemRangeInserted(i + this.LIZ.LIZIZ(nestedAdapterWrapper), i2);
            }

            @Override // X.InterfaceC2285341EQn
            public final void LIZLLL(C2285291EQi nestedAdapterWrapper, int i, int i2, Object obj) {
                Intrinsics.checkNotNullParameter(nestedAdapterWrapper, "nestedAdapterWrapper");
                this.LIZ.LIZ.notifyItemRangeChanged(i + this.LIZ.LIZIZ(nestedAdapterWrapper), i2, obj);
            }
        };
    }

    public final boolean LIZ(int i, RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (i >= 0 && i <= ((ArrayList) this.LIZIZ).size()) {
            if (this.LJFF == ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS) {
                adapter.hasStableIds();
            }
            int iLJ = LJ(adapter);
            if (iLJ != -1 && ((ArrayList) this.LIZIZ).get(iLJ) != null) {
                return false;
            }
            C2285291EQi c2285291EQi = new C2285291EQi(adapter, this.LJII, this.LJ, this.LJI);
            ((ArrayList) this.LIZIZ).add(i, c2285291EQi);
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                RecyclerView recyclerView = (RecyclerView) ((Reference) it.next()).get();
                if (recyclerView != null) {
                    adapter.onAttachedToRecyclerView(recyclerView);
                }
            }
            if (c2285291EQi.LIZJ > 0) {
                this.LIZ.notifyItemRangeInserted(LIZIZ(c2285291EQi), c2285291EQi.LIZJ);
            }
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index must be between 0 and ");
        sb.append(((ArrayList) this.LIZIZ).size());
        sb.append(". Given: ");
        sb.append(i);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }
}
