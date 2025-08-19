package X;

import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0rKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588710rKs<K, V> extends ViewModel {
    public final Map<K, V> a = new LinkedHashMap();
    public boolean b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.b = true;
        ((LinkedHashMap) this.a).clear();
    }

    public final void Yk1(K k, V v) {
        if (this.b || this.a.containsKey(k)) {
            return;
        }
        this.a.put(k, v);
    }
}
