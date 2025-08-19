package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.C2FeedVisibleStateManager;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2SessionComponent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990450blw implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ NearbyC2SessionComponent a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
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

    public C990450blw(NearbyC2SessionComponent nearbyC2SessionComponent) {
        this.a = nearbyC2SessionComponent;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C972830bJW<C2FeedVisibleStateManager> c972830bJW = C2FeedVisibleStateManager.LIZJ;
        C2FeedVisibleStateManager c2FeedVisibleStateManagerLIZ = C989060bjh.LIZ(this.a.a.getPageType());
        if (c2FeedVisibleStateManagerLIZ != null) {
            c2FeedVisibleStateManagerLIZ.LIZIZ = true;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!this.a.c.isHidden()) {
            NearbyC2SessionComponent nearbyC2SessionComponent = this.a;
            if (nearbyC2SessionComponent.f) {
                nearbyC2SessionComponent.LJIIZILJ(Boolean.FALSE, "hide", LiveAudienceAvatarConfig.DEFAULT);
            }
        }
        Intrinsics.checkNotNullParameter(owner, "owner");
        C972830bJW<C2FeedVisibleStateManager> c972830bJW = C2FeedVisibleStateManager.LIZJ;
        C2FeedVisibleStateManager c2FeedVisibleStateManagerLIZ = C989060bjh.LIZ(this.a.a.getPageType());
        if (c2FeedVisibleStateManagerLIZ != null) {
            c2FeedVisibleStateManagerLIZ.LIZIZ = false;
        }
    }
}
