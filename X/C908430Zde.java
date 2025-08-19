package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908430Zde<T> extends C908420Zdd<T> implements Observer<T> {
    public final LiveData<T> b;

    @Override // androidx.lifecycle.LiveData
    public final int getVersion() {
        return this.b.getVersion();
    }

    @Override // androidx.lifecycle.LiveData
    public final void onActive() {
        this.b.observeForever(this);
    }

    @Override // androidx.lifecycle.LiveData
    public final void onInactive() {
        this.b.removeObserver(this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        setValue(t2);
    }

    public C908430Zde(LiveData<T> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.b = source;
    }
}
