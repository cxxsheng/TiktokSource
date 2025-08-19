package com.bytedance.android.live.livelink;

import X.C0Q6W;
import X.C639920Owd;
import X.C640030Owo;
import X.C640670Oxq;
import X.InterfaceC299080Bh9;
import X.InterfaceC313400CAd;
import X.InterfaceC630700Ohl;
import android.content.Context;
import com.bytedance.android.live.livelink.api.ILiveLinkService;
import com.bytedance.android.live.livelink.guestlink.GuestLinkService;
import com.bytedance.android.live.livelink.multilink.MultiLinkService;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class LiveLinkService implements ILiveLinkService {
    public static final C640030Owo Companion = new Object() { // from class: X.0Owo
    };

    public LiveLinkService() {
        ServiceManager.registerService(ILiveLinkService.class, this);
        ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).injectProtoDecoders(new LinkedHashMap());
    }

    @Override // com.bytedance.android.live.livelink.api.ILiveLinkService
    public InterfaceC630700Ohl createInteractEngine(LiveCore liveCore) {
        if (liveCore == null) {
            return null;
        }
        C639920Owd c639920Owd = new C639920Owd(liveCore);
        ReadOnlyProperty readOnlyProperty = C0Q6W.LJJJJJL;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        c639920Owd.LJIIIZ = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[45])).booleanValue();
        c639920Owd.LJIIJ = ((Boolean) C0Q6W.LJJJJZ.getValue(null, kPropertyArr[49])).booleanValue();
        return new C640670Oxq(c639920Owd.LIZ(), c639920Owd);
    }

    @Override // com.bytedance.android.live.livelink.api.ILiveLinkService
    public InterfaceC299080Bh9 createGuestLinkService(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GuestLinkService(context, z);
    }

    @Override // com.bytedance.android.live.livelink.api.ILiveLinkService
    public InterfaceC313400CAd createMultiLinkService(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MultiLinkService(context, z);
    }
}
