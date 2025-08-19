package com.bytedance.android.livesdk.livecommerce.actionrecord.consumer;

import X.C1878960yt1;
import X.InterfaceC1878940ysz;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class SlardarConsumer implements InterfaceC1878940ysz {
    public final Map<String, String> LIZ;

    @Override // X.InterfaceC1878940ysz
    public final String LIZIZ() {
        return "slardar";
    }

    @Override // X.InterfaceC1878940ysz
    public final Set<EventType> LIZ() {
        return SetsKt__SetsJVMKt.setOf(EventType.RATE_FAILURE);
    }

    public SlardarConsumer(Map<String, String> map) {
        this.LIZ = map;
    }

    @Override // X.InterfaceC1878940ysz
    public final boolean LIZJ(C1878960yt1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SlardarConsumer$receive$1(this, event, null), 2, null);
        return true;
    }
}
