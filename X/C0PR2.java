package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PR2, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PR2 extends C0PR3 implements C0PR4 {
    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0PR4
    public final <T extends InterfaceC271140AdB> T getScopeServiceOrNullInMultiLinkRoom(Class<T> serviceType) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        if (!C668970Q5s.LJJJ()) {
            return (T) C0C8B.LIZIZ(serviceType);
        }
        MultiLinkRoomScope multiLinkRoomScope = this.b;
        if (multiLinkRoomScope == null) {
            return null;
        }
        ScopeManager scopeManager = ScopeManager.LIZ;
        Intrinsics.checkNotNull(multiLinkRoomScope);
        scopeManager.getClass();
        T t2 = (T) ScopeManager.LJFF(multiLinkRoomScope, serviceType);
        if (t2 == null) {
            InterfaceC271140AdB interfaceC271140AdB = this.c.get(serviceType);
            if (interfaceC271140AdB instanceof InterfaceC271140AdB) {
                t2 = (T) interfaceC271140AdB;
            } else {
                t2 = null;
            }
        }
        if (!this.c.containsKey(serviceType) && t2 != null) {
            this.c.put(serviceType, t2);
        }
        return t2;
    }
}
