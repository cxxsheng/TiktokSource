package com.bytedance.android.live.broadcast.api;

import X.InterfaceC1448000nfv;
import X.InterfaceC1448010nfw;
import android.content.Context;
import android.os.Bundle;

/* loaded from: classes25.dex */
public interface IBroadcastServiceForSaas {

    /* renamed from: com.bytedance.android.live.broadcast.api.IBroadcastServiceForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$createPreviewContainerFragment(IBroadcastServiceForSaas iBroadcastServiceForSaas, Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv) {
        }

        public static void $default$createStartLiveFragment(IBroadcastServiceForSaas iBroadcastServiceForSaas, Context context, InterfaceC1448010nfw interfaceC1448010nfw) {
        }
    }

    void createPreviewContainerFragment(Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv);

    void createStartLiveFragment(Context context, InterfaceC1448010nfw interfaceC1448010nfw);
}
