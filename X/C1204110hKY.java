package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;

/* renamed from: X.0hKY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204110hKY extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public boolean b;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Float> c = new MutableLiveData<>(Float.valueOf(1.0f));
    public final NextLiveData<Boolean> d = new NextLiveData<>(Boolean.FALSE);
    public final NextLiveData<Float> e = new NextLiveData<>(Float.valueOf(0.0f));

    public final boolean Yk1() {
        Boolean value = this.a.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }
}
