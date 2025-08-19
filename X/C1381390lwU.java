package X;

import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.ViewModel;

/* renamed from: X.0lwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381390lwU extends ViewModel {
    public final RenamedArrayMap a = new RenamedArrayMap();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }
}
