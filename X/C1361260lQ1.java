package X;

import androidx.lifecycle.ViewModel;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0lQ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361260lQ1 extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Set<String> a = new LinkedHashSet();
    public final Set<String> b = new LinkedHashSet();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.clear();
    }
}
