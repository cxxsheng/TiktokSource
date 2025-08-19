package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaAutoPlayManagerReal;

/* renamed from: X.0hkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220100hkL extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final SearchMediaAutoPlayManagerReal a = new SearchMediaAutoPlayManagerReal();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.LIZ().clear();
    }
}
