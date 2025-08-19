package X;

import androidx.lifecycle.ViewModel;
import java.util.HashSet;

/* renamed from: X.10ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19438810ud extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final HashSet<String> a = new HashSet<>();
    public final HashSet<String> b = new HashSet<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
        this.b.clear();
    }
}
