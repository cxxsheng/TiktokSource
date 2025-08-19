package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0ZbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907060ZbR<T> extends MutableLiveData<T> {
    public final Map<Observer<? super T>, C907070ZbS<T>> a = new LinkedHashMap();
    public final MutableLiveData<WeakReference<T>> b = new C907040ZbP<WeakReference<Object>>(this) { // from class: X.0ZbQ
        public final /* synthetic */ C907060ZbR<Object> c;

        {
            this.c = this;
        }

        @Override // X.C907040ZbP, androidx.lifecycle.LiveData
        public final void removeObserver(Observer<? super WeakReference<Object>> observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            super.removeObserver(observer);
            if (observer instanceof C907080ZbT) {
                Object obj = ((C907080ZbT) observer).b;
                if (obj instanceof C907070ZbS) {
                    Map<Observer<? super Object>, C907070ZbS<Object>> map = this.c.a;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.event.WeakMutableLiveData.ConvertObserver<*>");
                    TypeIntrinsics.asMutableMap(map).remove(((C907070ZbS) obj).a);
                    return;
                }
            }
            C0ZZ2.LIZJ("WeakMutableLiveData", "PlayerNextLive.removeObserver failed: ");
        }
    };

    @Override // androidx.lifecycle.LiveData
    public final boolean hasActiveObservers() {
        C0ZZ2.LIZJ("WeakMutableLiveData", "hasActiveObservers");
        return this.b.hasActiveObservers();
    }

    @Override // androidx.lifecycle.LiveData
    public final boolean hasObservers() {
        C0ZZ2.LIZJ("WeakMutableLiveData", "hasObservers");
        return this.b.hasObservers();
    }

    @Override // androidx.lifecycle.LiveData
    public final T getValue() {
        C0ZZ2.LIZJ("WeakMutableLiveData", "getValue");
        WeakReference<T> value = this.b.getValue();
        if (value != null) {
            return value.get();
        }
        return null;
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObservers(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C0ZZ2.LIZJ("WeakMutableLiveData", "removeObservers");
        this.b.removeObservers(owner);
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeForever: ");
        sb.append(observer);
        C0ZZ2.LIZJ("WeakMutableLiveData", StringBuilderCache.release(sb));
        if (this.a.containsKey(observer)) {
            return;
        }
        C907070ZbS<T> c907070ZbS = new C907070ZbS<>(observer);
        this.a.put(observer, c907070ZbS);
        this.b.observeForever(c907070ZbS);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postValue: ");
        sb.append(t2);
        C0ZZ2.LIZJ("WeakMutableLiveData", StringBuilderCache.release(sb));
        if (t2 == null) {
            this.b.postValue(null);
        } else {
            this.b.postValue(new WeakReference<>(t2));
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeObserver: ");
        sb.append(observer);
        C0ZZ2.LIZJ("WeakMutableLiveData", StringBuilderCache.release(sb));
        C907070ZbS<T> c907070ZbSRemove = this.a.remove(observer);
        if (c907070ZbSRemove != null) {
            this.b.removeObserver(c907070ZbSRemove);
        }
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setValue: ");
        sb.append(t2);
        C0ZZ2.LIZJ("WeakMutableLiveData", StringBuilderCache.release(sb));
        if (t2 == null) {
            this.b.setValue(null);
        } else {
            this.b.setValue(new WeakReference<>(t2));
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe: ");
        sb.append(observer);
        C0ZZ2.LIZJ("WeakMutableLiveData", StringBuilderCache.release(sb));
        if (owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || this.a.containsKey(observer)) {
            return;
        }
        C907070ZbS<T> c907070ZbS = new C907070ZbS<>(observer);
        this.a.put(observer, c907070ZbS);
        this.b.observe(owner, c907070ZbS);
    }
}
