package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467650oBc implements LifecycleObserver {
    public final C1467660oBd a;

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    private final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        LIZ(event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0oBd] */
    public C1467650oBc(final Context context, final ViewGroup viewGroup, final PreviewSourceParam previewSourceParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new AbstractC1467670oBe(context, viewGroup, previewSourceParam) { // from class: X.0oBd
            public final PreviewSourceParam n;

            @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final boolean LJ() {
                return false;
            }

            @Override // X.AbstractC1467670oBe, com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final void LJI() {
                InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
                super.LJI();
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null) {
                    interfaceC1162704ZyEl1.setValue(null);
                }
            }

            @Override // X.AbstractC1467670oBe, com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final void LJFF() {
                InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
                OpenPlatformMgInfoModel openPlatformMg;
                super.LJFF();
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null) {
                    PreviewSourceParam previewSourceParam2 = this.n;
                    if (previewSourceParam2 != null) {
                        openPlatformMg = previewSourceParam2.getOpenPlatformMg();
                    } else {
                        openPlatformMg = null;
                    }
                    interfaceC1162704ZyEl1.setValue(openPlatformMg);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, viewGroup, null);
                Intrinsics.checkNotNullParameter(context, "context");
                this.n = previewSourceParam;
            }
        };
    }
}
