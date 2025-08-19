package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC650920PYh<T extends AbsKWidgetViewModel> implements C0PX8<T>, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onUnLoad();
        }
    }

    @Override // X.C0PX8
    public ViewModelProvider.Factory getViewModelFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return ((AbstractC650900PYf) this).LJIIIIZZ();
    }

    @Override // X.C0PX8
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onUnLoad() {
        getViewModelStore().clear();
        ALogger.i("AbsLifeCycleKWidget", "onUnLoad");
    }

    public AbstractC650920PYh(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = owner;
        owner.getLifecycle().addObserver(this);
    }

    public final void LIZIZ(MutableLiveData mutableLiveData, final Function1 cb) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(cb, "cb");
        mutableLiveData.observe(this.a, new Observer() { // from class: X.01WT
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                cb.invoke(obj);
            }
        });
    }
}
