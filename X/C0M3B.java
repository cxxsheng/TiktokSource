package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M3B, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M3B implements InterfaceC546320LNz, Observer, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final DetailFeedContext b;
    public IDetailFeedListener c;
    public LifecycleOwner d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC546320LNz
    public final void onExit() {
        IDetailFeedListener iDetailFeedListener = this.c;
        if (iDetailFeedListener != null) {
            iDetailFeedListener.onExit();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.d;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.c = null;
        this.d = null;
    }

    @Override // X.InterfaceC546320LNz
    public final void LJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IDetailFeedListener iDetailFeedListener = this.c;
        if (iDetailFeedListener != null) {
            iDetailFeedListener.LJIIJ(aweme);
        }
    }

    @Override // X.InterfaceC546320LNz
    public final void LJLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IDetailFeedListener iDetailFeedListener = this.c;
        if (iDetailFeedListener != null) {
            iDetailFeedListener.LJLIIL(aweme);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        DetailDataEvent event = (DetailDataEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        IDetailFeedListener iDetailFeedListener = this.c;
        if (iDetailFeedListener != null) {
            iDetailFeedListener.O1(event);
        }
    }

    public C0M3B(FragmentActivity detailActivity, DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailActivity, "detailActivity");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailActivity;
        this.b = detailFeedContext;
    }
}
