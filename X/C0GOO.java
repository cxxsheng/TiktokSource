package X;

import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GOO implements WsDataReceiveListener, WsStateListener {
    public static WsChannelBridgeService b;
    public static Function1<? super AigcProcessResponse, Unit> c;
    public static Function1<? super AigcProcessTaskInfoResponse, Unit> d;
    public static boolean f;
    public static final C0GOO a = new C0GOO();
    public static final Map<String, Function2<AigcProcessResponse, AigcProcessTaskInfoResponse, Boolean>> e = new LinkedHashMap();

    public final void LIZ() {
        if (f) {
            return;
        }
        WsChannelBridgeService wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin = WsChannelBridgeServiceImpl.createWsChannelBridgeServicebyMonsterPlugin(false);
        if (wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin != null) {
            PsmIdentifier psmIdentifier = new PsmIdentifier(33554785, 1);
            C0GOO c0goo = a;
            wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin.registerDataReceiveListenerForTargetData(psmIdentifier, c0goo);
            wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin.registerConnectStateListener(c0goo);
            f = true;
        } else {
            wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin = null;
        }
        b = wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
    public void onReceiveConnectEvent(WsConnectState state) {
        int i;
        ConnectionState connectionState;
        Intrinsics.checkNotNullParameter(state, "state");
        ConnectEvent connectEvent = state.getConnectEvent();
        ConnectionState connectionState2 = null;
        if (connectEvent != null && (connectionState = connectEvent.connectionState) != null) {
            i = C11K1.LIZ[connectionState.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        C0GGY c0ggy = C0GGY.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ConnectionState ");
                        ConnectEvent connectEvent2 = state.getConnectEvent();
                        if (connectEvent2 != null) {
                            connectionState2 = connectEvent2.connectionState;
                        }
                        sb.append(connectionState2);
                        C1G59.LJII(c0ggy, "AIGCEditLoadingWsService", StringBuilderCache.release(sb));
                        return;
                    }
                    C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCEditLoadingWsService", "ConnectionState CONNECT_CLOSED");
                    return;
                }
                C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCEditLoadingWsService", "ConnectionState CONNECT_FAILED");
                return;
            }
            C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCEditLoadingWsService", "ConnectionState CONNECTING");
            return;
        }
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCEditLoadingWsService", "ConnectionState CONNECTED");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0272 A[Catch: all -> 0x0299, PHI: r8
      0x0272: PHI (r8v5 java.lang.String) = (r8v2 java.lang.String), (r8v6 java.lang.String) binds: [B:72:0x0270, B:70:0x026d] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0299, blocks: (B:31:0x013c, B:32:0x0183, B:34:0x0189, B:35:0x019b, B:40:0x01b2, B:41:0x01bc, B:43:0x01c4, B:45:0x01d0, B:47:0x01d8, B:49:0x01df, B:51:0x01e7, B:60:0x021c, B:53:0x01fc, B:54:0x0200, B:56:0x020e, B:58:0x0216, B:39:0x01ae, B:62:0x0252, B:64:0x0258, B:66:0x0263, B:69:0x0269, B:73:0x0272, B:76:0x0279, B:65:0x025d), top: B:90:0x013c, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0278 A[PHI: r8
      0x0278: PHI (r8v4 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:72:0x0270, B:74:0x0276] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021c A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder r30) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GOO.onReceiveMsg(com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder):void");
    }

    public static void LIZIZ(String str, AigcProcessResponse aigcProcessResponse, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse) {
        Function1<? super AigcProcessTaskInfoResponse, Unit> function1;
        Function1<? super AigcProcessTaskInfoResponse, Unit> function12;
        Function2 function2 = (Function2) ((LinkedHashMap) e).get(str);
        if (function2 == null) {
            if (aigcProcessResponse != null) {
                Function1<? super AigcProcessResponse, Unit> function13 = c;
                if (function13 != null) {
                    function13.invoke(aigcProcessResponse);
                    return;
                }
                return;
            }
            if (aigcProcessTaskInfoResponse == null || (function12 = d) == null) {
                return;
            }
            function12.invoke(aigcProcessTaskInfoResponse);
            return;
        }
        if (((Boolean) function2.invoke(aigcProcessResponse, aigcProcessTaskInfoResponse)).booleanValue()) {
            return;
        }
        if (aigcProcessResponse != null) {
            Function1<? super AigcProcessResponse, Unit> function14 = c;
            if (function14 == null) {
                return;
            }
            function14.invoke(aigcProcessResponse);
            return;
        }
        if (aigcProcessTaskInfoResponse == null || (function1 = d) == null) {
            return;
        }
        function1.invoke(aigcProcessTaskInfoResponse);
    }
}
