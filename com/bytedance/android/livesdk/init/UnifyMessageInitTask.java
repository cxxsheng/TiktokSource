package com.bytedance.android.livesdk.init;

import X.C0AG6;
import X.C1620750sAY;
import X.C1621530sBo;
import X.C1DGV;
import X.C1DIQ;
import X.C1DJ2;
import X.C2257231DGk;
import X.C2257241DGl;
import X.C2453309ce;
import X.C2524109o4;
import X.C938820aQf;
import X.InterfaceC938860aQj;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.config.message.LiveByteLinkConfig;
import com.bytedance.retrofit2.Retrofit;
import com.ss.ugc.live.sdk.message.compress.ZstdDepend;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.utils.Supplier;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

@Task(businessInfo = "WTO_UnifyMessageInitTask", value = MotionEventCompat.AXIS_LTRIGGER)
/* loaded from: classes44.dex */
public final class UnifyMessageInitTask extends AbsTask {
    private final void injectMessagePlatform() {
        C1620750sAY c1620750sAY = new C1620750sAY(false);
        Retrofit retrofit = MessagePlatform.LIZ;
        ((CopyOnWriteArrayList) MessagePlatform.LIZJ).add(c1620750sAY);
        ((CopyOnWriteArrayList) MessagePlatform.LIZLLL).add(new C1621530sBo());
        ((CopyOnWriteArrayList) MessagePlatform.LJ).add(new InterfaceC938860aQj() { // from class: X.0aQh
            /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
            @Override // X.InterfaceC938860aQj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.String r8, byte[] r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "method"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "payload"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.util.Map<java.lang.String, java.lang.Class<?>> r0 = X.C938850aQi.LIZ
                    java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
                    java.lang.Object r1 = r0.get(r8)
                    java.lang.Class r1 = (java.lang.Class) r1
                    r5 = 0
                    if (r1 == 0) goto L66
                    java.lang.Class<com.bytedance.android.live.network.api.INetworkService> r0 = com.bytedance.android.live.network.api.INetworkService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
                    if (r0 == 0) goto L66
                    com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder r2 = r0.getProtoDecoder(r1)
                L25:
                    if (r2 != 0) goto L39
                    java.lang.String r0 = "Message"
                    r2 = 0
                    r1 = 2
                    boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r0, r2, r1, r5)
                    if (r0 == 0) goto L43
                    java.lang.Class r0 = X.C1480110oVi.LIZ(r8)
                    com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder r2 = X.C1480110oVi.LIZIZ(r0)
                L39:
                    java.lang.String r6 = "LivePBDecoder"
                    if (r2 == 0) goto L99
                    com.bytedance.android.tools.pbadapter.runtime.ProtoReader r1 = new com.bytedance.android.tools.pbadapter.runtime.ProtoReader
                    r1.<init>()
                    goto L68
                L43:
                    java.lang.String r0 = "SyncData"
                    boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r0, r2, r1, r5)
                    if (r0 == 0) goto L64
                    java.util.Map<java.lang.String, java.lang.Class<?>> r0 = X.C924920a4F.LIZ
                    java.util.HashMap r0 = (java.util.HashMap) r0
                    java.lang.Object r1 = r0.get(r8)
                    java.lang.Class r1 = (java.lang.Class) r1
                    java.lang.Class<com.bytedance.android.live.network.api.INetworkService> r0 = com.bytedance.android.live.network.api.INetworkService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
                    if (r0 == 0) goto L64
                    com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder r2 = r0.getProtoDecoder(r1)
                    goto L39
                L64:
                    r2 = r5
                    goto L39
                L66:
                    r2 = r5
                    goto L25
                L68:
                    X.12XH r0 = new X.12XH     // Catch: java.lang.Throwable -> L75
                    r0.<init>(r9)     // Catch: java.lang.Throwable -> L75
                    r1.setup(r0)     // Catch: java.lang.Throwable -> L75
                    java.lang.Object r5 = r2.decode(r1)     // Catch: java.lang.Throwable -> L75
                    return r5
                L75:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.li.mes.LivePBDecoder"
                    java.lang.String r2 = "dec"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "decode error, e: "
                    r1.append(r0)
                    java.lang.String r0 = r4.getMessage()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.bytedance.android.live.core.log.ALogger.i(r6, r0)
                    return r5
                L99:
                    java.lang.String r0 = "value decoder is null"
                    com.bytedance.android.live.core.log.ALogger.i(r6, r0)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C938840aQh.LIZ(java.lang.String, byte[]):java.lang.Object");
            }
        });
        MessagePlatform.LJII = new ZstdDepend() { // from class: X.0mdJ
            @Override // com.ss.ugc.live.sdk.message.compress.ZstdDepend
            public final int zstdVersion() {
                return C1DHB.LIZIZ;
            }

            @Override // com.ss.ugc.live.sdk.message.compress.ZstdDepend
            public final byte[] zstdDict() {
                byte[] bArr = C1DHB.LIZJ;
                if (bArr == null) {
                    return new byte[0];
                }
                return bArr;
            }

            @Override // com.ss.ugc.live.sdk.message.compress.ZstdDepend
            public final boolean zstdSupport() {
                return C1DHB.LJ();
            }
        };
        MessagePlatform.injectCommonParamsSupplier(new Supplier() { // from class: X.0muc
            @Override // com.ss.ugc.live.sdk.platform.utils.Supplier
            public final Object get() {
                Map<String, String> commonParams;
                IHostNetwork iHostNetwork = (IHostNetwork) ServiceManager.getService(INetworkService.class);
                if (iHostNetwork == null || (commonParams = iHostNetwork.getCommonParams()) == null) {
                    return new HashMap();
                }
                return commonParams;
            }
        });
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        C2257231DGk c2257231DGkLIZ = C2257231DGk.LIZ();
        C1DGV c1dgv = new C1DGV();
        c2257231DGkLIZ.getClass();
        synchronized (C2257231DGk.class) {
            if (!C2257231DGk.LIZLLL) {
                c2257231DGkLIZ.LIZIZ = c1dgv;
                c2257231DGkLIZ.LIZ = new C1DJ2(c1dgv);
                C2257231DGk.LIZLLL = true;
            }
        }
        injectMessagePlatform();
        C2257241DGl c2257241DGl = C2257241DGl.LIZ;
        if (c2257241DGl.getValue().getEnableBytelink()) {
            C938820aQf.LIZ("WebcastDistributionStatusMessage", C0AG6.class);
            C938820aQf.LIZ("WebcastPcuLevelBroadcastMessage", C2453309ce.class);
            C938820aQf.LIZ("WebcastFollowTopRefreshMessage", C2524109o4.class);
            LiveByteLinkConfig value = c2257241DGl.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            final LiveByteLinkConfig liveByteLinkConfig = value;
            MessagePlatform.LIZ().LIZIZ(new C1DIQ() { // from class: X.1DGm
                @Override // X.C1DIQ
                public final boolean LIZ() {
                    return liveByteLinkConfig.LIZ();
                }

                @Override // X.C1DIQ
                public final boolean LIZIZ() {
                    return liveByteLinkConfig.LIZIZ();
                }

                @Override // X.C1DIQ
                public final boolean LIZJ() {
                    return liveByteLinkConfig.LIZJ();
                }

                @Override // X.C1DIQ
                public final boolean LIZLLL() {
                    return liveByteLinkConfig.LIZLLL();
                }
            });
            MessagePlatform.LIZ().start();
        }
        ALogger.i("UnifyMessageInitTask", "UnifyMessageInitTask run");
    }
}
