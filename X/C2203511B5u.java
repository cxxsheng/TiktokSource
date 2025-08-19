package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ml.video.channel.component.AutoRefreshComponent;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.CancelReason;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203511B5u implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ AutoRefreshComponent a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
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

    public C2203511B5u(AutoRefreshComponent autoRefreshComponent) {
        this.a = autoRefreshComponent;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        AutoRefreshComponent autoRefreshComponent = this.a;
        if (autoRefreshComponent.h && autoRefreshComponent.Bz(false)) {
            C1B5V.LIZ(CancelReason.AUTO_REFRESH);
            C2203401B5j.LJIIL(6, "auto", null, false);
            AutoRefreshComponent autoRefreshComponent2 = this.a;
            C1B5B.LIZIZ(autoRefreshComponent2.LJIIIIZZ(), new ALambdaS930S0100000_46(autoRefreshComponent2, 574));
            this.a.h = false;
        }
    }
}
