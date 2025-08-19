package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09LB, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09LB extends ViewModel {
    public final QLiveData<Boolean> a;
    public final QLiveData<Boolean> b;
    public final QLiveData<Boolean> c;
    public final QLiveData<Boolean> d;
    public final QLiveData<Boolean> e;

    public C09LB() {
        QLiveData<Boolean> qLiveData = new QLiveData<>();
        this.a = qLiveData;
        this.b = qLiveData;
        this.c = new QLiveData<>();
        this.d = new QLiveData<>();
        this.e = new QLiveData<>();
    }

    public final void Yk1(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (Intrinsics.areEqual(this.c.getValue(), Boolean.FALSE)) {
            return;
        }
        this.c.observe(owner, observer);
    }
}
