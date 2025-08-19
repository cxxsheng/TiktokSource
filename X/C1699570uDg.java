package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0uDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699570uDg extends ViewModel {
    public C556810Lls a;
    public final NextLiveData<Aweme> b = new NextLiveData<>();
    public final MutableLiveData<Aweme> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C556810Lls c556810Lls = this.a;
        if (c556810Lls != null) {
            c556810Lls.onCleared();
        }
    }
}
