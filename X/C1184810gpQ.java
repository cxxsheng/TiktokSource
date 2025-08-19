package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184810gpQ<T> extends QLiveData<T> {
    public final QArchLiveData<T> LIZ = new QArchLiveData<>();
    public volatile Object LIZIZ = QLiveData.Companion.getNOT_SET();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final T getValue() {
        T t2 = (T) this.LIZIZ;
        if (t2 == QLiveData.Companion.getNOT_SET()) {
            return null;
        }
        return t2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void setValue(T t2) {
        this.LIZIZ = t2;
        this.LIZ.setValue(t2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void observeForever(Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observeForever(observer);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void removeObserver(Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.removeObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void removeObservers(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ.removeObservers(owner);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void postValue(final T t2) {
        if (Intrinsics.areEqual(QLiveData.Companion.getMainThread(), ThreadMethodProxy.currentThread())) {
            this.LIZIZ = t2;
            this.LIZ.setValue(t2);
        } else {
            UtilityKotlinExtentionsKt.LIZIZ.post(new Runnable(this) { // from class: X.0gpR
                public CallbackRunnable _d_p;
                public final /* synthetic */ C1184810gpQ<T> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ = t2;
                    this.a.LIZ.setValue(t2);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void observe(LifecycleOwner owner, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observe(owner, observer);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void observe(LifecycleOwner owner, Observer<T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observe(owner, observer, z);
    }
}
