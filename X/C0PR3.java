package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0PR3, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0PR3 extends MiddlewareRoomWidget implements ViewModelStoreOwner, InterfaceC16029069g {
    public MultiLinkRoomScope b;
    public final ViewModelStore a = new ViewModelStore();
    public final ConcurrentHashMap<Class<? extends InterfaceC271140AdB>, InterfaceC271140AdB> c = new ConcurrentHashMap<>();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ViewModelStore Ig() {
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return Ig();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        this.a.clear();
        super.onDestroy();
    }

    @Override // X.InterfaceC16029069g
    public final void setMultiLinkRoomScope(MultiLinkRoomScope multiLinkRoomScope) {
        this.b = multiLinkRoomScope;
    }
}
