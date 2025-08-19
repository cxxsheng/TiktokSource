package X;

import android.widget.PopupWindow;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0KGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518800KGd extends ViewModel {
    public final MutableLiveData<List<User>> a = new MutableLiveData<>();
    public final List<User> b = new ArrayList();
    public final CompositeDisposable c = new CompositeDisposable();
    public Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> d;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.c.dispose();
    }
}
