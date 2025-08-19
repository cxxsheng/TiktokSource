package X;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.09JW, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09JW<T> {
    public static final C09JU LJII = new C09JU();
    public final ListUpdateCallback LIZ;
    public final AsyncDifferConfig<T> LIZIZ;
    public final C09JU LIZJ;
    public final List<C09JX<T>> LIZLLL;
    public List<T> LJ;
    public List<T> LJFF;
    public int LJI;

    public C09JW() {
        throw null;
    }

    public final void LIZ(List<T> list, Runnable runnable) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C09JX) it.next()).LIZ(list, this.LJFF);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public C09JW(RecyclerView.Adapter adapter, DiffUtil.ItemCallback<T> itemCallback) {
        AdapterListUpdateCallback adapterListUpdateCallback = new AdapterListUpdateCallback(adapter);
        AsyncDifferConfig<T> asyncDifferConfigBuild = new AsyncDifferConfig.Builder(itemCallback).build();
        this.LIZLLL = new CopyOnWriteArrayList();
        this.LJFF = Collections.emptyList();
        this.LIZ = adapterListUpdateCallback;
        this.LIZIZ = asyncDifferConfigBuild;
        this.LIZJ = LJII;
    }
}
