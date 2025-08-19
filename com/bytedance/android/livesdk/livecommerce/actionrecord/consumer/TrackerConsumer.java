package com.bytedance.android.livesdk.livecommerce.actionrecord.consumer;

import X.InterfaceC1878940ysz;
import com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes32.dex */
public final class TrackerConsumer implements InterfaceC1878940ysz {
    public final Map<String, String> LIZ;

    @Override // X.InterfaceC1878940ysz
    public final String LIZIZ() {
        return "tracker";
    }

    @Override // X.InterfaceC1878940ysz
    public final Set<EventType> LIZ() {
        return SetsKt__SetsKt.setOf((Object[]) new EventType[]{EventType.RATE_START, EventType.RATE_SUCCESS, EventType.RATE_FAILURE, EventType.RATE_SINGLE});
    }

    public TrackerConsumer(Map<String, String> map) {
        this.LIZ = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    @Override // X.InterfaceC1878940ysz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C1878960yt1 r18) {
        /*
            r17 = this;
            java.lang.String r0 = "event"
            r5 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE     // Catch: java.lang.Exception -> L1a
            java.lang.String r0 = r0.getServerDeviceId()     // Catch: java.lang.Exception -> L1a
            if (r0 == 0) goto L26
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)     // Catch: java.lang.Exception -> L1a
            if (r0 == 0) goto L26
            long r11 = r0.longValue()     // Catch: java.lang.Exception -> L1a
            goto L28
        L1a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.liv.act5.con37.tra63"
            java.lang.String r0 = "istra7r"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L26:
            r11 = 0
        L28:
            r3 = 10000(0x2710, double:4.9407E-320)
            long r11 = r11 % r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r5.LIZJ
            r1.append(r0)
            r0 = 95
            r1.append(r0)
            java.lang.String r0 = r5.LIZLLL
            r1.append(r0)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType r0 = r5.LIZIZ
            java.lang.String r7 = r0.toString()
            java.util.Map r1 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.getArsTrackerSampling()
            java.lang.String r0 = "default_sampling_rate"
            java.lang.Object r6 = r1.get(r0)
            boolean r0 = r6 instanceof java.lang.Double
            r13 = 0
            if (r0 == 0) goto Lcf
            java.lang.Double r6 = (java.lang.Double) r6
        L59:
            java.lang.String r0 = "events"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto Lc8
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto Lc8
            java.util.Iterator r10 = r1.iterator()
        L6b:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r1 = r10.next()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r0 = "module_action"
            java.lang.Object r9 = r1.get(r0)
            boolean r0 = r9 instanceof java.lang.String
            if (r0 != 0) goto L82
            r9 = r13
        L82:
            java.lang.String r0 = "event_type"
            java.lang.Object r2 = r1.get(r0)
            boolean r0 = r2 instanceof java.lang.String
            if (r0 != 0) goto L8d
            r2 = r13
        L8d:
            java.lang.String r0 = "sampling_rate"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Double
            if (r0 == 0) goto Lc6
            java.lang.Double r1 = (java.lang.Double) r1
        L99:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r8)
            if (r0 == 0) goto L6b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
            if (r0 == 0) goto L6b
            if (r1 == 0) goto Lac
            double r0 = r1.doubleValue()
        Lab:
            long r3 = (long) r0
        Lac:
            int r2 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            r1 = 1
            r0 = 0
            if (r2 >= 0) goto Ld1
            kotlinx.coroutines.GlobalScope r11 = kotlinx.coroutines.GlobalScope.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.android.livesdk.livecommerce.actionrecord.consumer.TrackerConsumer$receive$1 r14 = new com.bytedance.android.livesdk.livecommerce.actionrecord.consumer.TrackerConsumer$receive$1
            r0 = r17
            r14.<init>(r0, r5, r13)
            r15 = 2
            r16 = r13
            kotlinx.coroutines.BuildersKt.launch$default(r11, r12, r13, r14, r15, r16)
            return r1
        Lc6:
            r1 = r13
            goto L99
        Lc8:
            if (r6 == 0) goto Lac
            double r0 = r6.doubleValue()
            goto Lab
        Lcf:
            r6 = r13
            goto L59
        Ld1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.actionrecord.consumer.TrackerConsumer.LIZJ(X.0yt1):boolean");
    }
}
