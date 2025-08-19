package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661690tEa<T> {
    public final T LIZ;
    public final Map<String, QArchLiveData<T>> LIZIZ = new LinkedHashMap();

    public C1661690tEa(T t2) {
        this.LIZ = t2;
    }

    public final QArchLiveData<T> LIZJ(String str) {
        LIZ(str);
        return (QArchLiveData) ((LinkedHashMap) this.LIZIZ).get(str);
    }

    public final void LIZ(String str) {
        if (!this.LIZIZ.containsKey(str)) {
            this.LIZIZ.put(str, new QArchLiveData<>());
        }
    }

    public final void LIZLLL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((LiveData) ((Map.Entry) it.next()).getValue()).removeObservers(owner);
        }
        ((LinkedHashMap) this.LIZIZ).clear();
    }

    public final void LIZIZ(Object obj, String str) {
        LIZ(str);
        LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZIZ).get(str);
        if (liveData != null) {
            liveData.setValue(obj);
        }
    }

    public final void LJ(LifecycleOwner owner, String str) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZIZ).get(str);
        if (liveData != null) {
            liveData.removeObservers(owner);
        }
    }
}
