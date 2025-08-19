package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.ArrayList;

/* renamed from: X.0Zcz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908020Zcz<T> extends MutableLiveData<T> {
    public final ArrayList<T> a = new ArrayList<>();

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        super.setValue(t2);
        this.a.add(t2);
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner lifecycleOwner, final Observer<? super T> observer) {
        super.observe(lifecycleOwner, new Observer<T>() { // from class: X.0Zd0
            public boolean a;

            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                if (!this.a && !this.c.a.isEmpty()) {
                    for (int i = 0; i < this.c.a.size(); i++) {
                        observer.onChanged(this.c.a.get(i));
                    }
                } else {
                    observer.onChanged(t2);
                }
                this.a = true;
            }
        });
    }
}
