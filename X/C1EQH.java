package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EQH, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQH implements C1EQK, InterfaceC2180291AEm {
    public final C1EQG LIZ;
    public final HashMap<Integer, C1EQI> LIZIZ;
    public final IdentityHashMap<RecyclerView.ViewHolder, C1EQI> LIZJ;
    public final ArrayList<C1EQI> LIZLLL;
    public final ArrayList<WeakReference<RecyclerView>> LJ;

    @Override // X.C1EQK
    public final void LJFF(C1EQI wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        notifyDataSetChanged();
    }

    @Override // X.InterfaceC2180291AEm
    public final int LJ(int i) {
        Iterator<C1EQI> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            int i2 = it.next().LIZJ;
            if (i2 <= i) {
                i -= i2;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final int LJI(C1EQI c1eqi) {
        C1EQI next;
        Iterator<C1EQI> it = this.LIZLLL.iterator();
        int i = 0;
        while (it.hasNext() && (next = it.next()) != c1eqi) {
            i += next.LIZJ;
        }
        return i;
    }

    public final C1EQI LJII(int i) {
        Iterator<C1EQI> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            C1EQI next = it.next();
            int i2 = next.LIZJ;
            if (i2 <= i) {
                i -= i2;
            } else {
                return next;
            }
        }
        return null;
    }

    public C1EQH(C1EQG mergeAdapter) {
        Intrinsics.checkNotNullParameter(mergeAdapter, "mergeAdapter");
        this.LIZ = mergeAdapter;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new IdentityHashMap<>();
        this.LIZLLL = new ArrayList<>();
        this.LJ = new ArrayList<>();
    }

    public final C1EQI LJIIIIZZ(RecyclerView.ViewHolder viewHolder) {
        C1EQI c1eqi = this.LIZJ.get(viewHolder);
        if (c1eqi != null) {
            return c1eqi;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot find wrapper for ");
        sb.append(viewHolder);
        sb.append(", seems like it is not bound by this adapter: ");
        sb.append(this);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // X.C1EQK
    public final void LIZJ(C1EQI nestedAdapterWrapper, int i, int i2) {
        Intrinsics.checkNotNullParameter(nestedAdapterWrapper, "nestedAdapterWrapper");
        notifyItemRangeInserted(i + LJI(nestedAdapterWrapper), i2);
    }

    @Override // X.C1EQK
    public final void LIZLLL(C1EQI nestedAdapterWrapper, int i, int i2) {
        Intrinsics.checkNotNullParameter(nestedAdapterWrapper, "nestedAdapterWrapper");
        notifyItemRangeRemoved(i + LJI(nestedAdapterWrapper), i2);
    }

    @Override // X.C1EQK
    public final void LIZ(C1EQI nestedAdapterWrapper, int i, int i2) {
        Intrinsics.checkNotNullParameter(nestedAdapterWrapper, "nestedAdapterWrapper");
        int iLJI = LJI(nestedAdapterWrapper);
        notifyItemMoved(i + iLJI, i2 + iLJI);
    }

    @Override // X.C1EQK
    public final void LIZIZ(C1EQI nestedAdapterWrapper, int i, int i2, Object obj) {
        Intrinsics.checkNotNullParameter(nestedAdapterWrapper, "nestedAdapterWrapper");
        notifyItemRangeChanged(i + LJI(nestedAdapterWrapper), i2, obj);
    }
}
