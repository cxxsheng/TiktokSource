package X;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1ENY, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1ENY extends Observable<RecyclerView.AdapterDataObserver> {
    public final boolean LIZ() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void LIZIZ() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onChanged();
        }
    }

    public final void LIZJ(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i, i2, 1);
        }
    }

    public final void LJ(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i, i2);
        }
    }

    public final void LJFF(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i, i2);
        }
    }

    public final void LIZLLL(int i, int i2, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i, i2, obj);
        }
    }
}
