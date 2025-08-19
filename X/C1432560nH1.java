package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nH1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432560nH1<T, R> {
    public final Map<T, MutableLiveData<R>> LIZ = new LinkedHashMap();

    public final R LIZ(T t2) {
        LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZ).get(t2);
        if (liveData != null) {
            return (R) liveData.getValue();
        }
        return null;
    }

    public final void LIZJ(T t2, R r) {
        LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZ).get(t2);
        if (liveData != null) {
            liveData.setValue(r);
        }
    }

    public final void LIZIZ(T t2, LifecycleOwner lifecycleOwner, Observer<R> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.LIZ.containsKey(t2)) {
            this.LIZ.put(t2, new MutableLiveData<>());
        }
        LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZ).get(t2);
        if (liveData != null) {
            liveData.observe(lifecycleOwner, observer);
        }
    }
}
