package X;

import com.bytedance.android.livesdk.interactivity.service.uplink.FrontierTransformConfig;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DGA, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGA implements C1DHX, C1DG2 {
    public C1DFY a;

    @Override // X.C1DHX
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.C1DHX
    public final void LIZJ() {
        this.a = null;
        LiveHostWsMessageBridge.LIZ().LIZJ.remove(this);
    }

    @Override // X.C1DHX
    public final boolean isWSConnected() {
        C1DGE c1dge = LiveHostWsMessageBridge.LIZ().LIZ;
        if (c1dge != null && c1dge.isConnected()) {
            return true;
        }
        return false;
    }

    @Override // X.C1DHX
    public final void LJFF(C1DFY c1dfy) {
        this.a = c1dfy;
        LiveHostWsMessageBridge.LIZ().LIZJ.add(this);
    }

    @Override // X.C1DG2
    public final void LIZ(LiveWsMessage liveWsMessage) {
        C1DFY c1dfy = this.a;
        if (c1dfy == null) {
            return;
        }
        try {
            PayloadItem payloadItemLIZIZ = C1DFJ.LIZIZ(liveWsMessage);
            if (Intrinsics.areEqual(payloadItemLIZIZ.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_UPLINK.getType())) {
                C1DGN.LIZ("host ws uplink packet received");
                c1dfy.LJ(payloadItemLIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.upl29", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1DHX
    public final void LIZIZ(PayloadItem payloadItem) throws NumberFormatException {
        Object next;
        int i;
        int defaultValue;
        String str;
        String str2;
        List<C1603020rhx> headers = payloadItem.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
        Iterator<T> it = headers.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1603020rhx) next).LIZ, "im_uplink_service_id")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx != null && (str2 = c1603020rhx.LIZIZ) != null) {
            i = Integer.parseInt(str2);
        } else {
            i = 0;
        }
        C1DG0 c1dg0 = new C1DG0(2345234);
        c1dg0.LIZJ = payloadItem.getLogId();
        c1dg0.LJIIIIZZ = payloadItem.getSeqId();
        FrontierTransformConfig frontierTransformConfig = C1DGD.LIZ;
        Integer num = frontierTransformConfig.getConfigMap().get(Integer.valueOf(i));
        if (num != null) {
            defaultValue = num.intValue();
        } else {
            defaultValue = frontierTransformConfig.getDefaultValue();
        }
        c1dg0.LIZLLL = defaultValue;
        c1dg0.LJ = 1;
        c1dg0.LJFF = payloadItem.getPayload();
        c1dg0.LJI = payloadItem.getPayloadType();
        c1dg0.LJII = payloadItem.getPayloadEncoding();
        c1dg0.LJIIJ = 4;
        List<C1603020rhx> headers2 = payloadItem.getHeaders();
        if (headers2 != null) {
            for (C1603020rhx c1603020rhx2 : headers2) {
                String str3 = c1603020rhx2.LIZ;
                if (str3 != null && str3.length() != 0 && (str = c1603020rhx2.LIZIZ) != null && str.length() != 0) {
                    c1dg0.LIZ(c1603020rhx2.LIZ, c1603020rhx2.LIZIZ);
                }
            }
        }
        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
        LiveWsMessage liveWsMessageLIZIZ = c1dg0.LIZIZ();
        C1DGE c1dge = liveHostWsMessageBridgeLIZ.LIZ;
        if (c1dge != null) {
            c1dge.LIZIZ(liveWsMessageLIZIZ);
        }
    }

    @Override // X.C1DG2
    public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
        C1DFY c1dfy;
        if (liveWsConnectState == null) {
            return;
        }
        int i = C11KH.LIZ[liveWsConnectState.ordinal()];
        if (i != 1) {
            if ((i != 2 && i != 3) || (c1dfy = this.a) == null) {
                return;
            }
            c1dfy.onWSDisconnected("host frontier ws disconnect");
            return;
        }
        C1DFY c1dfy2 = this.a;
        if (c1dfy2 == null) {
            return;
        }
        c1dfy2.onWSConnected();
    }
}
