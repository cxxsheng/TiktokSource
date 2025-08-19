package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BL0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BL0 implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ LVTBannerViewHolderV2 a;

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

    public C1BL0(LVTBannerViewHolderV2 lVTBannerViewHolderV2) {
        this.a = lVTBannerViewHolderV2;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        LVTBannerViewHolderV2 lVTBannerViewHolderV2 = this.a;
        lVTBannerViewHolderV2.e.getLifecycle().removeObserver(lVTBannerViewHolderV2.n);
        lVTBannerViewHolderV2.i2().release();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C1689230tx0 c1689230tx0 = this.a.f;
        if (c1689230tx0 != null) {
            c1689230tx0.b.setValue(Boolean.FALSE);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C1689230tx0 c1689230tx0 = this.a.f;
        if (c1689230tx0 != null) {
            c1689230tx0.b.setValue(Boolean.TRUE);
        }
    }
}
