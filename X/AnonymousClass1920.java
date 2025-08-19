package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.ad.base.component.async.CoroutineAdFeedComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1920, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1920<T> implements AnonymousClass1926, Observer<T> {
    public final Function1<Fragment, LiveData<T>> a;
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
        LiveData<T> liveDataInvoke = this.a.invoke(fragment);
        if (liveDataInvoke != null) {
            liveDataInvoke.removeObserver(this);
        }
    }

    @Override // X.AnonymousClass1926
    public final void LIZJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LiveData<T> liveDataInvoke = this.a.invoke(fragment);
        if (liveDataInvoke != null) {
            liveDataInvoke.observe(fragment, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass1920(CoroutineAdFeedComponent coroutineAdFeedComponent, Function1<? super Fragment, ? extends LiveData<T>> liveDataProvider, Function1<? super T, ? extends InterfaceC374620Efh> adFeedComponentLifecycleCreator, int i) {
        Intrinsics.checkNotNullParameter(liveDataProvider, "liveDataProvider");
        Intrinsics.checkNotNullParameter(adFeedComponentLifecycleCreator, "adFeedComponentLifecycleCreator");
        this.d = coroutineAdFeedComponent;
        this.a = liveDataProvider;
        this.b = adFeedComponentLifecycleCreator;
        this.c = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnonymousClass1920(CoroutineAdFeedComponent coroutineAdFeedComponent, Function1 function1, Function1 function12, int i, int i2) {
        function12 = (i2 & 2) != 0 ? AFLambdaS403S0000000_44.get$arr$(31) : function12;
        if ((i2 & 4) != 0) {
            coroutineAdFeedComponent.getClass();
            i = 0;
        }
        this(coroutineAdFeedComponent, function1, function12, i);
    }
}
