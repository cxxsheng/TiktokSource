package X;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.core.BPEANode;
import com.bytedance.bpea.core.BPEATransmit;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy;
import com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0iUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248870iUk {
    @JvmStatic
    public static Cert LIZ() {
        Object obj = null;
        if (!BPEATransmit.enable) {
            return null;
        }
        if (ConfigCenter.enableNodeMode) {
            AsyncContext nearbyNode = TransmitDataHolder.getNearbyNode("bpea_cert");
            if (nearbyNode instanceof AsyncContextLegacy) {
                Object data = nearbyNode.getData("bpea_cert");
                if (data instanceof Cert) {
                    obj = data;
                }
                return (Cert) obj;
            }
            if (!(nearbyNode instanceof BPEANode)) {
                nearbyNode = null;
            }
            BPEANode bPEANode = (BPEANode) nearbyNode;
            if (bPEANode == null) {
                return null;
            }
            return bPEANode.getCert();
        }
        Object nearby = TransmitDataHolder.getNearby("bpea_cert");
        if (nearby instanceof Cert) {
            obj = nearby;
        }
        return (Cert) obj;
    }

    @JvmStatic
    public static boolean LIZIZ(Cert cert) {
        if (BPEATransmit.enable && cert != null) {
            if (ConfigCenter.enableNodeMode) {
                return TransmitDataHolder.transmitNode(new BPEANode(cert));
            }
            return TransmitDataHolder.transmit("bpea_cert", cert);
        }
        return false;
    }
}
