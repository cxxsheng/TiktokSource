package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.interest.quick.tab.InterestPageTabPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269051Dkq implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ InterestPageTabPresenter a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public C2269051Dkq(InterestPageTabPresenter interestPageTabPresenter) {
        this.a = interestPageTabPresenter;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2268951Dkg c2268951DkgT = this.a.T();
        if (c2268951DkgT != null) {
            c2268951DkgT.onDestroy();
        }
        owner.getLifecycle().removeObserver(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2268951Dkg c2268951DkgT = this.a.T();
        if (c2268951DkgT != null) {
            c2268951DkgT.onPause();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2268951Dkg c2268951DkgT = this.a.T();
        if (c2268951DkgT != null) {
            c2268951DkgT.onResume();
        }
    }
}
