package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;

/* renamed from: X.08hG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2227108hG extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final MutableLiveData<String> a = new MutableLiveData<>();
    public final MutableLiveData<Aweme> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<User> d = new MutableLiveData<>();
    public final MutableLiveData<C2227008hF> e = new MutableLiveData<>();
    public Disposable f;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void Yk1(User user) {
        this.d.setValue(user);
    }
}
