package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286060B2z extends ViewModel {
    public final NextLiveData<Long> a = new NextLiveData<>();
    public final NextLiveData<Long> b = new NextLiveData<>();
    public final NextLiveData<C285910B2k> c = new NextLiveData<>();
    public final NextLiveData<Long> d = new NextLiveData<>();
    public final NextLiveData<Long> e = new NextLiveData<>();
    public final NextLiveData<Boolean> f = new NextLiveData<>();
    public final NextLiveData<C286030B2w> g = new NextLiveData<>();
    public boolean h;
    public boolean i;
    public boolean j;

    public final void Yk1(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a.removeObservers(owner);
        this.b.removeObservers(owner);
        this.c.removeObservers(owner);
        this.d.removeObservers(owner);
        this.e.removeObservers(owner);
        this.f.removeObservers(owner);
        this.g.removeObservers(owner);
    }
}
