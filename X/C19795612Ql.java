package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.ISCXGameProxy;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.hamlet.impl.world.proxy.CloudWorldProxy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19795612Ql {
    public static void LIZJ(ISCXGameProxy.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateChanged: ");
        sb.append(state.name());
        LogUtil.LIZ("EngineCallback", StringBuilderCache.release(sb));
        WorldTechMonitor.engineFlow(state.name(), null);
        int i = C19761012Dd.LIZ[state.ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        C12R8.LJ();
    }

    public static void LIZ(SCXError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        String strLIZLLL = C19800512Si.LIZLLL(error);
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError: ");
        sb.append(strLIZLLL);
        LogUtil.LIZIZ("EngineCallback", StringBuilderCache.release(sb));
        C12QL.LIZ("engineError", MapsKt__MapsKt.mapOf(TuplesKt.to("code", Integer.valueOf(error.getErrCode())), TuplesKt.to("msg", error.getErrMsg()), TuplesKt.to(MiPushMessage.KEY_EXTRA, error.getExtraData()), TuplesKt.to("subCode", error.getSubErrCode())), null);
        if (error.getEngineResult()) {
            WorldTechMonitor.engineResult(0, strLIZLLL, null);
        }
        C12RG.LIZJ(false);
        WorldTechMonitor.monitorException("onEngineError", error.toString());
    }

    public static void onEvent(InterfaceC19796712Qw interfaceC19796712Qw, C12QG event) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        C19796812Qx.onEvent(interfaceC19796712Qw, event);
        if (!CloudWorldProxy.LJIIJ.contains(event.LIZ)) {
            Object obj = event.LIZIZ;
            if (obj != null) {
                string = obj.toString();
            } else {
                string = null;
            }
            WorldTechMonitor.engineEvent(event.LIZ.name(), string);
            C12QL.LIZ.LIZJ(event.LIZ.name(), string);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEvent:");
            sb.append(event.LIZ);
            LogUtil.LIZ("EngineCallback", StringBuilderCache.release(sb));
        }
        int i = C19761012Dd.LIZIZ[event.LIZ.ordinal()];
        if (i != 1) {
            if (i != 3 && i != 4 && i != 5) {
                if (i == 6) {
                    C12R8.LJ();
                    return;
                }
                return;
            }
            C12R8.LJ();
            return;
        }
        C405550FoU.LIZJ("launch_world_first_frame", null);
        WorldTechMonitor.engineResult(1, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r5, org.json.JSONObject r6) {
        /*
            java.lang.String r0 = "status"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = X.C12RL.LIZ
            if (r0 == 0) goto La
            return
        La:
            r5 = 0
            if (r6 == 0) goto L88
            java.lang.String r0 = "target"
            java.lang.String r4 = r6.optString(r0)
        L13:
            r2 = 0
            r3 = 1
            if (r4 == 0) goto L80
            java.lang.String r0 = "trackEvent"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L38
            java.lang.String r0 = "teaEvent"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L38
            java.lang.String r0 = "getUnityPerfData"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L38
            java.lang.String r1 = "splitTimeStatistics"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r4, r1, r2, r0, r5)
            if (r0 == 0) goto L80
        L38:
            boolean r0 = com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper.LIZ()
            if (r0 == 0) goto L55
            boolean r0 = com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper.LJIIIIZZ
            if (r0 == 0) goto L55
        L42:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleMsgFromUnity:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.VBridgeLogger.d(r0)
        L55:
            if (r6 == 0) goto L64
            java.lang.String r0 = "transit"
            boolean r0 = r6.optBoolean(r0, r2)
            if (r0 == 0) goto L65
            X.12RB r0 = X.C12R8.LJII
            r0.callRemote(r6)
        L64:
            return
        L65:
            java.lang.String r0 = com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager.TUNNEL_UNITY
            com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager.handleMsgFromRemote(r0, r6)
            if (r3 != 0) goto L64
            boolean r0 = X.C12TL.LIZJ()
            if (r0 == 0) goto L64
            java.lang.String r4 = "Recv"
            java.lang.String r3 = "Unity"
            r2 = 0
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
            r0 = 1
            com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor.monitorVBridge(r0, r4, r3, r2, r1)
            return
        L80:
            boolean r0 = X.C12R8.LJIIJJI(r6)
            if (r0 != 0) goto L38
            r3 = 0
            goto L42
        L88:
            r4 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19795612Ql.LIZIZ(java.lang.String, org.json.JSONObject):void");
    }
}
