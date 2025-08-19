package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.026S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C026S extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Map<String, MutableLiveData<Boolean>> a = new LinkedHashMap();

    public final MutableLiveData<Boolean> Yk1(String str) {
        MutableLiveData<Boolean> mutableLiveData = (MutableLiveData) ((LinkedHashMap) this.a).get(str);
        if (mutableLiveData == null) {
            MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
            this.a.put(str, mutableLiveData2);
            return mutableLiveData2;
        }
        return mutableLiveData;
    }
}
