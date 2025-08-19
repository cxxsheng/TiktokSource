package com.bytedance.android.gamecp_business_impl.service;

import X.C1297560jlH;
import X.C1EWE;
import android.app.Application;
import com.bytedance.android.gamecp.host_api.service.IHostStateService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes35.dex */
public final class HostStateServiceImpl implements IHostStateService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(68));
    public int b = -1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(165));

    @Override // com.bytedance.android.gamecp.host_api.service.IHostStateService
    public final synchronized void unregisterNetworkStateListener(IHostStateService.OnNetworkStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((Set) this.a.getValue()).remove(listener);
        if (((Set) this.a.getValue()).isEmpty()) {
            C1EWE.LIZIZ(4, "HostStateServiceImpl", "EventBusWrapper unregister");
            EventBusWrapper.unregister(this);
        }
    }

    @Subscribe
    public final synchronized void onNetStateChangeEvent(C1297560jlH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.b;
        this.b = event.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network changed: ");
        sb.append(i);
        sb.append(" -> ");
        sb.append(this.b);
        C1EWE.LIZIZ(4, "HostStateServiceImpl", StringBuilderCache.release(sb));
        Iterator it = ((Set) this.a.getValue()).iterator();
        while (it.hasNext()) {
            ((IHostStateService.OnNetworkStateListener) it.next()).onNetworkStateChanged(i, this.b);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostStateService
    public final synchronized void registerNetworkStateListener(IHostStateService.OnNetworkStateListener listener) {
        int i;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((Set) this.a.getValue()).isEmpty()) {
            if (NetworkUtils.LJFF((Application) this.c.getValue())) {
                i = 2;
            } else if (NetworkUtils.LIZLLL((Application) this.c.getValue())) {
                i = 1;
            } else {
                i = 0;
            }
            this.b = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EventBusWrapper register, current networkType: ");
            sb.append(this.b);
            C1EWE.LIZIZ(4, "HostStateServiceImpl", StringBuilderCache.release(sb));
            EventBusWrapper.register(this);
        }
        ((Set) this.a.getValue()).add(listener);
    }
}
