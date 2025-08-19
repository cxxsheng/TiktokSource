package com.bytedance.android.live;

import X.InterfaceC1418990mv8;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class MsgWindowProxyService extends MiddlewareMsgWindowProxyService {
    @Override // com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy.IMsgWindowProxyService
    public InterfaceC1418990mv8 getExternalBrowserService() {
        return new InterfaceC1418990mv8() { // from class: X.0mv6
            @Override // X.InterfaceC1418990mv8
            public final void enqueueEvent(String eventName, JSONObject params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
                if (iExternalBrowserService != null) {
                    iExternalBrowserService.enqueueEvent(eventName, params);
                }
            }
        };
    }
}
