package X;

import androidx.lifecycle.ViewModel;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.08IW, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08IW extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Set<String> a = new LinkedHashSet();
    public final Set<String> b = new LinkedHashSet();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
        this.b.clear();
    }
}
