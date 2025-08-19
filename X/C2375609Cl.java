package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.09Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2375609Cl extends ViewModel {
    public final MutableLiveData<C0MAS<Aweme>> a = new MutableLiveData<>();
    public final MutableLiveData<C2203708dU<Aweme>> b = new MutableLiveData<>();

    public final Aweme Yk1() {
        C2203708dU<Aweme> value = this.b.getValue();
        if (value != null) {
            return value.LIZ;
        }
        return null;
    }
}
