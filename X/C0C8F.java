package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C8F, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0C8F extends MiddlewareRoomWidget implements InterfaceC16029069g, C0C8C {
    public MultiLinkRoomScope _multiLinkRoomScope;
    public String _source;
    public final ConcurrentHashMap<Class<? extends InterfaceC271140AdB>, InterfaceC271140AdB> multiLinkRoomScopeServiceMap = new ConcurrentHashMap<>();

    public abstract int getScene();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public MultiLinkRoomScope getMultiLinkRoomScope() {
        return this._multiLinkRoomScope;
    }

    public String getSource() {
        return this._source;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC16029069g
    public void setMultiLinkRoomScope(MultiLinkRoomScope multiLinkRoomScope) {
        this._multiLinkRoomScope = multiLinkRoomScope;
    }

    public final void setSource(String str) {
        this._source = str;
    }

    public <T extends InterfaceC271140AdB> T getScopeServiceOrNullInMultiLinkRoom(Class<T> serviceType) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        MultiLinkRoomScope multiLinkRoomScope = this._multiLinkRoomScope;
        if (multiLinkRoomScope == null) {
            return null;
        }
        ScopeManager scopeManager = ScopeManager.LIZ;
        Intrinsics.checkNotNull(multiLinkRoomScope);
        scopeManager.getClass();
        T t2 = (T) ScopeManager.LJFF(multiLinkRoomScope, serviceType);
        if (t2 == null) {
            InterfaceC271140AdB interfaceC271140AdB = this.multiLinkRoomScopeServiceMap.get(serviceType);
            if (interfaceC271140AdB instanceof InterfaceC271140AdB) {
                t2 = (T) interfaceC271140AdB;
            } else {
                t2 = null;
            }
        }
        if (!this.multiLinkRoomScopeServiceMap.containsKey(serviceType) && t2 != null) {
            this.multiLinkRoomScopeServiceMap.put(serviceType, t2);
        }
        return t2;
    }

    public <T extends InterfaceC271140AdB> T getScopeServiceInMultiLinkRoom(Class<T> serviceType) throws Exception {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        MultiLinkRoomScope multiLinkRoomScope = this._multiLinkRoomScope;
        if (multiLinkRoomScope != null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            Intrinsics.checkNotNull(multiLinkRoomScope);
            scopeManager.getClass();
            T t2 = (T) ScopeManager.LJFF(multiLinkRoomScope, serviceType);
            if (t2 == null) {
                InterfaceC271140AdB interfaceC271140AdB = this.multiLinkRoomScopeServiceMap.get(serviceType);
                if (!(interfaceC271140AdB instanceof InterfaceC271140AdB) || (t2 = (T) interfaceC271140AdB) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("service can not be null, serviceType = ");
                    sb.append(serviceType);
                    throw new Exception(StringBuilderCache.release(sb));
                }
            }
            if (!this.multiLinkRoomScopeServiceMap.containsKey(serviceType)) {
                this.multiLinkRoomScopeServiceMap.put(serviceType, t2);
            }
            return t2;
        }
        throw new Exception("_multiLinkRoomScope can not be null");
    }
}
