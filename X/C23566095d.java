package X;

import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.095d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23566095d extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Map<String, AbstractC399120Fe7> a = new LinkedHashMap();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((LinkedHashMap) this.a).clear();
    }
}
