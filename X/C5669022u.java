package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.022u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5669022u extends ViewModel {
    public final MutableLiveData<List<User>> a = new MutableLiveData<>();
    public final List<User> b = new ArrayList();
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.c.dispose();
    }
}
