package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;

/* renamed from: X.06Ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1655106Ti extends ViewModel {
    public final MutableLiveData<Integer> a;
    public final MutableLiveData b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<HotSearchItem> d;

    public C1655106Ti() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
    }

    public final void Yk1(int i) {
        Integer value = this.a.getValue();
        if (value == null || value.intValue() != i) {
            this.a.setValue(Integer.valueOf(i));
        }
    }
}
