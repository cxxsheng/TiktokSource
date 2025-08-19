package X;

import androidx.core.util.Pair;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.als.LiveValue;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.0Rer, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C705340Rer<T> implements LiveValue<T> {
    public MutableLiveData<T> LIZ;
    public final Set<C08VT<T>> LIZIZ = new HashSet();
    public final List<Pair<C08VT<T>, LifecycleOwner>> LIZJ = new ArrayList();

    public T LIZLLL() {
        MutableLiveData<T> mutableLiveData = this.LIZ;
        if (mutableLiveData != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    public final void LIZJ() {
        MutableLiveData<T> mutableLiveData = this.LIZ;
        if (mutableLiveData != null) {
            if (mutableLiveData.getValue() != null) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    this.LIZ.removeObserver((Observer) ((Pair) it.next()).first);
                }
                this.LIZ = new MutableLiveData<>();
                Iterator it2 = ((ArrayList) this.LIZJ).iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    S s = pair.second;
                    if (s != 0) {
                        this.LIZ.observe((LifecycleOwner) s, (Observer) pair.first);
                    } else {
                        this.LIZ.observeForever((Observer) pair.first);
                    }
                }
                return;
            }
            return;
        }
        this.LIZ = new MutableLiveData<>();
    }

    @Override // com.bytedance.als.LiveValue
    public void LIZ(C08VT<T> c08vt) {
        MutableLiveData<T> mutableLiveData;
        if (c08vt != null && (mutableLiveData = this.LIZ) != null) {
            mutableLiveData.removeObserver(c08vt);
            LIZIZ(c08vt);
        }
    }

    public final void LIZIZ(C08VT<T> c08vt) {
        ((HashSet) this.LIZIZ).remove(c08vt);
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (((Pair) it.next()).first == c08vt) {
                it.remove();
                break;
            }
        }
        MutableLiveData<T> mutableLiveData = this.LIZ;
        if (mutableLiveData != null && !mutableLiveData.hasObservers()) {
            this.LIZ = null;
        }
    }

    public void LJ(C08VT<T> c08vt) {
        if (!((HashSet) this.LIZIZ).contains(c08vt)) {
            ((HashSet) this.LIZIZ).add(c08vt);
            LIZJ();
            ((ArrayList) this.LIZJ).add(Pair.create(c08vt, null));
            this.LIZ.observeForever(c08vt);
            return;
        }
        throw new IllegalArgumentException("Can't add the same observer twice");
    }

    @Override // com.bytedance.als.LiveValue
    public void observe(LifecycleOwner lifecycleOwner, final C08VT<T> c08vt) {
        if (lifecycleOwner != null && c08vt != null && lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            if (!((HashSet) this.LIZIZ).contains(c08vt)) {
                ((HashSet) this.LIZIZ).add(c08vt);
                LIZJ();
                ((ArrayList) this.LIZJ).add(Pair.create(c08vt, lifecycleOwner));
                this.LIZ.observe(lifecycleOwner, c08vt);
                lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Res
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public void onDestroy() {
                        this.b.LIZIZ(c08vt);
                    }
                });
                return;
            }
            throw new IllegalArgumentException("Can't add the same observer twice");
        }
    }
}
