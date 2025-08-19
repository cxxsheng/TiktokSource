package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672140tVR<T> extends MutableLiveData<T> {
    public int a = -1;

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        this.a++;
        super.postValue(t2);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.a++;
        super.setValue(t2);
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, final Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        final int i = this.a;
        super.observe(owner, new Observer<T>(this, observer, i) { // from class: X.0tVS
            public final C1672140tVR<T> a;
            public final Observer<? super T> b;
            public int c;

            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                int i2 = this.a.a;
                if (i2 > this.c) {
                    this.c = i2;
                    this.b.onChanged(t2);
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "liveData");
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a = this;
                this.b = observer;
                this.c = i;
            }
        });
    }
}
