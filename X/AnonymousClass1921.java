package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1921, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1921<T> implements AnonymousClass1926, Observer<T> {
    public final Function1<Fragment, QLiveData<T>> a;
    public final Function1<T, InterfaceC374620Efh> b;
    public final int c;
    public final /* synthetic */ CoroutineAdFeedComponent d;

    @Override // X.AnonymousClass1926
    public final int LIZ() {
        return this.c;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        this.d.LJJLIIIJL(this.b.invoke(t2), false);
    }

    @Override // X.AnonymousClass1926
    public final void LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QLiveData<T> qLiveDataInvoke = this.a.invoke(fragment);
        if (qLiveDataInvoke != null) {
            qLiveDataInvoke.removeObserver(this);
        }
    }

    @Override // X.AnonymousClass1926
    public final void LIZJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QLiveData<T> qLiveDataInvoke = this.a.invoke(fragment);
        if (qLiveDataInvoke != null) {
            qLiveDataInvoke.observe(fragment, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass1921(CoroutineAdFeedComponent coroutineAdFeedComponent, Function1<? super Fragment, ? extends QLiveData<T>> liveDataProvider, Function1<? super T, ? extends InterfaceC374620Efh> adFeedComponentLifecycleCreator, int i) {
        Intrinsics.checkNotNullParameter(liveDataProvider, "liveDataProvider");
        Intrinsics.checkNotNullParameter(adFeedComponentLifecycleCreator, "adFeedComponentLifecycleCreator");
        this.d = coroutineAdFeedComponent;
        this.a = liveDataProvider;
        this.b = adFeedComponentLifecycleCreator;
        this.c = i;
    }
}
