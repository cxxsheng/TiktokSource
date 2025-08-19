package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIWebCastDepend;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0erm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109390erm implements ICastSourceUIWebCastDepend {
    public static final C1109390erm LIZ = new C1109390erm();
    public static final TransmitHandler LIZIZ;
    public static final AtomicBoolean LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebCastDependImpl_<clinit>_mainHandler");
        LIZIZ = transmitHandler;
        LIZJ = new AtomicBoolean(false);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIWebCastDepend
    public final void sendNativeEvent(final JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZIZ.post(new Runnable() { // from class: X.0ern
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1109390erm.LIZ.sendNativeEvent(data);
                }
            });
        } else {
            EventCenter.enqueueEvent(new Event("onCastNativeEvent", System.currentTimeMillis(), new DefaultXReadableMapImpl(data)));
        }
    }
}
