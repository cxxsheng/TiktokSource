package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0BUX, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BUX extends C0BUW {
    @Override // X.C0BUW, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
    }

    @Override // X.C0BUW
    public final void Ig() {
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPerfManagerExternal().release();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPerfManagerExternal().onBackground();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPerfManagerExternal().onForeground();
    }
}
