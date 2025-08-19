package X;

import Y.AObjectS130S0300000_26;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;

/* renamed from: X.0hYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213010hYu implements Observer<CheckStatus>, ByteXGenericLifecycleObserver {
    public final /* synthetic */ Observer<CheckStatus> a;
    public final /* synthetic */ C1213020hYv b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b.LIZ = null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.a.onChanged(obj);
    }

    public C1213010hYu(LifecycleOwner lifecycleOwner, AObjectS130S0300000_26 aObjectS130S0300000_26, C1213020hYv c1213020hYv) {
        this.a = aObjectS130S0300000_26;
        this.b = c1213020hYv;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
