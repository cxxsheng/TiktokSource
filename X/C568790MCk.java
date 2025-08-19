package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568790MCk<T> {
    public final Map<String, C568780MCj<T>> LIZ = new LinkedHashMap();
    public final T LIZIZ;

    public C568790MCk(T t2) {
        this.LIZIZ = t2;
    }

    public final C568780MCj<T> LIZJ(String str) {
        LIZ(str);
        return (C568780MCj) ((LinkedHashMap) this.LIZ).get(str);
    }

    public final void LIZ(String str) {
        if (!this.LIZ.containsKey(str)) {
            this.LIZ.put(str, new C568780MCj<>());
        }
    }

    public final void LIZLLL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((LiveData) ((Map.Entry) it.next()).getValue()).removeObservers(owner);
        }
        ((LinkedHashMap) this.LIZ).clear();
    }

    public final void LIZIZ(Object obj, String str) {
        LIZ(str);
        LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZ).get(str);
        if (liveData != null) {
            liveData.setValue(obj);
        }
    }

    public final void LJ(String str, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZ).get(str);
        if (liveData != null) {
            liveData.removeObserver(observer);
        }
    }

    public final void LJFF(LifecycleOwner owner, String str) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZ).get(str);
        if (liveData != null) {
            liveData.removeObservers(owner);
        }
    }
}
