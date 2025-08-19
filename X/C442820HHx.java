package X;

import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442820HHx {
    public static final Map<String, ? extends Object> LIZ;

    static {
        new Object() { // from class: X.0HHz
        };
        QmiHandler.setName2(new TransmitHandler() { // from class: X.0H3w
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        sendEmptyMessageDelayed(1, 0L);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        }, "SearchRealtimeMonitor_<clinit>");
        LIZ = MapsKt__MapsKt.emptyMap();
    }
}
