package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554670qRy extends AbstractC1554610qRs {
    @Override // X.AbstractC1554610qRs, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1554610qRs
    public final ILoadContainerStrategy LIZLLL(Context context, C1554630qRu config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        AbstractC1554660qRx abstractC1554660qRx = config.LIZIZ;
        Intrinsics.checkNotNull(abstractC1554660qRx, "null cannot be cast to non-null type com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseRifleContainerType.View");
        final C1554780qS9 c1554780qS9 = (C1554780qS9) abstractC1554660qRx;
        return new ContainerViewStrategy() { // from class: X.0qS0
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup getContainerView() {
                c1554780qS9.getClass();
                throw null;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup.LayoutParams getLayoutParams() {
                c1554780qS9.getClass();
                throw null;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final boolean needAutoReleaseWhenDetached() {
                c1554780qS9.getClass();
                throw null;
            }
        };
    }
}
