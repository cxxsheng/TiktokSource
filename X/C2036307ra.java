package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.07ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2036307ra {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Map map) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "H5PublishCallback_sendMessageToH5");
        transmitHandler.post(new Runnable() { // from class: X.08IO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Event event = new Event("share_promotion_list_published", System.currentTimeMillis(), null);
                event.setMapParams(map);
                EventCenter.enqueueEvent(event);
            }
        });
    }
}
