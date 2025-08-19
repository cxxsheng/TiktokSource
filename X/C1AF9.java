package X;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AF9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AF9 extends GridLayoutManager.SpanSizeLookup {
    public final int LIZ;
    public final C1AE8<?> LIZIZ;
    public final InterfaceC2180411AEy<?> LIZJ;
    public final RecyclerView LIZLLL;
    public final GridLayoutManager.SpanSizeLookup LJ;
    public final Set<Integer> LJFF;
    public final Set<Integer> LJI;
    public final Map<Integer, Integer> LJII;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        RecyclerView.Adapter adapter;
        if (this.LJI.contains(Integer.valueOf(i))) {
            return this.LIZ;
        }
        if (this.LJII.containsKey(Integer.valueOf(i))) {
            Object obj = ((LinkedHashMap) this.LJII).get(Integer.valueOf(i));
            Intrinsics.checkNotNull(obj);
            return ((Number) obj).intValue();
        }
        RecyclerView recyclerView = this.LIZLLL;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && this.LJFF.contains(Integer.valueOf(adapter.getItemViewType(i)))) {
            return this.LIZ;
        }
        int size = this.LIZJ.size();
        if (i == 0) {
            if (size > 0) {
                this.LIZIZ.getClass();
                return 1;
            }
            if (size != 0 || this.LIZIZ.LJFF == null) {
                return 1;
            }
            return this.LIZ;
        }
        if (this.LIZIZ.LJI == null || i != size) {
            return 1;
        }
        return this.LIZ;
    }

    public C1AF9(int i, C1AE8<?> uiConfig, InterfaceC2180411AEy<?> cache, RecyclerView recyclerView, GridLayoutManager.SpanSizeLookup origin) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = i;
        this.LIZIZ = uiConfig;
        this.LIZJ = cache;
        this.LIZLLL = recyclerView;
        this.LJ = origin;
        this.LJFF = new LinkedHashSet();
        this.LJI = new LinkedHashSet();
        this.LJII = new LinkedHashMap();
        setSpanIndexCacheEnabled(true);
    }
}
