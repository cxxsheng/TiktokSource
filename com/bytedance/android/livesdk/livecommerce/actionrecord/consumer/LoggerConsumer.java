package com.bytedance.android.livesdk.livecommerce.actionrecord.consumer;

import X.C1878960yt1;
import X.InterfaceC1878940ysz;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class LoggerConsumer implements InterfaceC1878940ysz {
    public final Map<String, String> LIZ;

    @Override // X.InterfaceC1878940ysz
    public final String LIZIZ() {
        return "logger";
    }

    @Override // X.InterfaceC1878940ysz
    public final Set<EventType> LIZ() {
        return SetsKt__SetsKt.setOf((Object[]) new EventType[]{EventType.RATE_START, EventType.RATE_SUCCESS, EventType.RATE_FAILURE, EventType.RATE_SINGLE});
    }

    public LoggerConsumer(Map<String, String> map) {
        this.LIZ = map;
    }

    @Override // X.InterfaceC1878940ysz
    public final boolean LIZJ(C1878960yt1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LoggerConsumer$receive$1(this, event, null), 2, null);
        return true;
    }
}
