package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.Pair;

/* renamed from: X.0Jly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505910Jly extends ViewModel {
    public MutableLiveData<Object> a;
    public MutableLiveData<Pair<FilterBean, String>> b;
    public MutableLiveData<FilterBean> c;
    public MutableLiveData<Boolean> d;

    public final MutableLiveData<Pair<FilterBean, String>> Yk1() {
        if (this.b == null) {
            this.b = new MutableLiveData<>();
        }
        return this.b;
    }

    public static void Zk1(AppCompatActivity appCompatActivity, FilterBean filterBean) {
        ((C505910Jly) ViewModelProviders.of(appCompatActivity).get(C505910Jly.class)).Yk1().setValue(new Pair<>(filterBean, null));
    }
}
