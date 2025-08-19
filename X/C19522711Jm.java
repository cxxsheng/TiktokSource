package X;

import com.bytedance.caijing.sdk.infra.base.api.push.CJHostPushService;
import com.bytedance.caijing.sdk.infra.base.api.push.WsStatus;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19522711Jm implements CJHostPushService {
    public final ConcurrentHashMap<WeakReference<CJHostPushService.IWsStatusChangedListener>, WeakReference<WsStateListener>> a = new ConcurrentHashMap<>();

    @Override // com.bytedance.caijing.sdk.infra.base.api.push.CJHostPushService
    public final Boolean isConnected() {
        return Boolean.valueOf(WsServiceManager.INSTANCE.getWsChannelBridgeService().isWsConnected());
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.push.CJHostPushService
    public final void registerOnWsStatusChangedListener(final CJHostPushService.IWsStatusChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        WsStateListener wsStateListener = new WsStateListener() { // from class: X.11Gw
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
            public final void onReceiveConnectEvent(WsConnectState wsConnectState) {
                int i;
                Intrinsics.checkNotNullParameter(wsConnectState, "<unused var>");
                WsStatus wsStatus = new WsStatus();
                if (Intrinsics.areEqual(this.isConnected(), Boolean.TRUE)) {
                    i = 5;
                } else {
                    i = 1;
                }
                wsStatus.setStatus(i);
                listener.onWsStatusChanged(wsStatus);
            }
        };
        WsServiceManager.INSTANCE.getWsChannelBridgeService().registerConnectStateListener(wsStateListener);
        this.a.put(new WeakReference<>(listener), new WeakReference<>(wsStateListener));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.push.CJHostPushService
    public final void unregisterOnWsStatusChangedListener(CJHostPushService.IWsStatusChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Map.Entry<WeakReference<CJHostPushService.IWsStatusChangedListener>, WeakReference<WsStateListener>>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<WeakReference<CJHostPushService.IWsStatusChangedListener>, WeakReference<WsStateListener>> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry<WeakReference<CJHostPushService.IWsStatusChangedListener>, WeakReference<WsStateListener>> entry = next;
            CJHostPushService.IWsStatusChangedListener iWsStatusChangedListener = entry.getKey().get();
            if (iWsStatusChangedListener == null) {
                it.remove();
            } else if (Intrinsics.areEqual(iWsStatusChangedListener, listener)) {
                WsStateListener wsStateListener = entry.getValue().get();
                if (wsStateListener != null) {
                    WsServiceManager.INSTANCE.getWsChannelBridgeService().unRegisterConnectStateListener(wsStateListener);
                    return;
                }
                return;
            }
        }
    }
}
