package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ozl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498740ozl {
    public static final HashMap<String, HashMap<String, Long>> LIZ = new HashMap<>();
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveHybridLogWithJsb_<clinit>_handler");
        LIZIZ = transmitHandler;
    }

    public static void LIZ(IBDXBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseBridgeCall<?> bridgeCall = context.getBridgeCall();
        final C1498730ozk c1498730ozk = new C1498730ozk(bridgeCall.getMethodName(), bridgeCall.LIZLLL());
        LIZIZ.post(new Runnable(c1498730ozk) { // from class: X.0ozm
            public CallbackRunnable _d_p;
            public final C1498730ozk a;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long jLongValue;
                HashMap<String, HashMap<String, Long>> map = C1498740ozl.LIZ;
                HashMap<String, Long> map2 = map.get(this.a.LIZ);
                if (map2 == null) {
                    map2 = new HashMap<>();
                    map.put(this.a.LIZ, map2);
                }
                Long l = map2.get(this.a.LIZIZ);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis < jLongValue) {
                    return;
                }
                map2.put(this.a.LIZIZ, Long.valueOf(jCurrentTimeMillis + 60000));
                JSONObject jSONObjectLIZ = C607202Ih.LIZ(new Pair[0]);
                jSONObjectLIZ.put("url", this.a.LIZIZ);
                jSONObjectLIZ.put("name", this.a.LIZ);
                C524120KaF.LIZ.LIZIZ("live_hybrid_log_with_jsb", jSONObjectLIZ);
            }

            {
                Intrinsics.checkNotNullParameter(c1498730ozk, "info");
                this.a = c1498730ozk;
            }
        });
    }
}
