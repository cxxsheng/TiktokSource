package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;

/* renamed from: X.09Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2377209Db extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public boolean d;
    public boolean e;
    public final QArchLiveData<Boolean> a = new QArchLiveData<>();
    public final QArchLiveData<Boolean> b = new QArchLiveData<>();
    public final QArchLiveData<Boolean> c = new QArchLiveData<>();
    public final QArchLiveData<String> f = new QArchLiveData<>("");

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.d = false;
        this.e = false;
    }
}
