package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy;
import com.bytedance.ies.android.rifle.container.ILoadContainerStrategy;
import com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.uikit.base.AbsFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554620qRt extends AbstractC1554610qRs {
    @Override // X.AbstractC1554610qRs, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1554610qRs, X.InterfaceC1554760qS7
    public final void release() {
        IRifleContainerFragmentHandler iRifleContainerFragmentHandler;
        super.release();
        IRifleContainerHandler iRifleContainerHandler = this.f;
        if ((iRifleContainerHandler instanceof IRifleContainerFragmentHandler) && (iRifleContainerFragmentHandler = (IRifleContainerFragmentHandler) iRifleContainerHandler) != null) {
            iRifleContainerFragmentHandler.onHide();
        }
    }

    @Override // X.AbstractC1554610qRs, X.InterfaceC1554760qS7
    public final void show() {
        IRifleContainerFragmentHandler iRifleContainerFragmentHandler;
        super.show();
        IRifleContainerHandler iRifleContainerHandler = this.f;
        if ((iRifleContainerHandler instanceof IRifleContainerFragmentHandler) && (iRifleContainerFragmentHandler = (IRifleContainerFragmentHandler) iRifleContainerHandler) != null) {
            iRifleContainerFragmentHandler.onShow();
        }
    }

    @Override // X.AbstractC1554610qRs
    public final ILoadContainerStrategy LIZLLL(final Context context, final C1554630qRu config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new ContainerFragmentStrategy() { // from class: X.0qRv
            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Activity getContext() {
                Context context2 = context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                return (Activity) context2;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final void replaceFragment(AbsFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                AbstractC1554660qRx abstractC1554660qRx = config.LIZIZ;
                if (!(abstractC1554660qRx instanceof C1554770qS8)) {
                    abstractC1554660qRx = null;
                }
                boolean z = abstractC1554660qRx instanceof C1554770qS8;
            }
        };
    }
}
