package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;

/* renamed from: X.05Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1355705Ce extends QViewModel {
    public final MutableLiveData<Float> a;
    public final MutableLiveData b;
    public final MutableLiveData<Integer> c;
    public final MutableLiveData d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData f;

    public C1355705Ce() {
        MutableLiveData<Float> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.c = mutableLiveData2;
        this.d = mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3 = new MutableLiveData<>();
        this.e = mutableLiveData3;
        this.f = mutableLiveData3;
    }

    public final void Yk1(int i) {
        Integer value;
        Integer value2;
        if (i != 1 || (((value = this.e.getValue()) != null && value.intValue() == 0) || ((value2 = this.e.getValue()) != null && value2.intValue() == 1))) {
            this.e.setValue(Integer.valueOf(i));
        }
    }
}
