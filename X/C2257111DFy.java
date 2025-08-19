package X;

import com.bytedance.common.utility.collection.WeakContainer;
import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsConnectState;
import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsMessage;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.1DFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257111DFy {
    public static volatile C2257111DFy LIZIZ;
    public final WeakContainer<InterfaceC2257021DFp> LIZ = new WeakContainer<>();

    public static C2257111DFy LIZ() {
        if (LIZIZ == null) {
            synchronized (LiveWsMessage.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2257111DFy();
                }
            }
        }
        return LIZIZ;
    }

    public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
        Iterator<InterfaceC2257021DFp> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onReceiveConnectEvent(liveWsConnectState, jSONObject);
        }
    }
}
