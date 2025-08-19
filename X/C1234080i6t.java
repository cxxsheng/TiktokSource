package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234080i6t implements InterfaceC1083380eBp {
    public final Activity a;
    public final AtomicBoolean b;

    public C1234080i6t() {
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        this.a = topActivity;
        this.b = new AtomicBoolean(false);
    }

    public static void LIZ(final Map map) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "H5PhotosShareAction_sendMessageToH5");
        transmitHandler.post(new Runnable() { // from class: X.08IP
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
