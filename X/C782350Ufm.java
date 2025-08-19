package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Ufm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782350Ufm extends ViewModel {
    public final MutableLiveData<Boolean> a = new MutableLiveData<>(Boolean.TRUE);
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Float> c = new MutableLiveData<>(Float.valueOf(1.0f));
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final Map<String, MutableLiveData<Integer>> e = new LinkedHashMap();
}
