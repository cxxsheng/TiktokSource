package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.SafeProxyHandler;

/* renamed from: X.02b4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C659902b4 {
    public final HandlerC660102b6 LIZ;

    public C659902b4(Handler handler, String str, boolean z) {
        HandlerC660102b6 handlerC660102b6;
        if (handler != null) {
            if (z) {
                handlerC660102b6 = new SafeProxyHandler(handler, str);
            } else {
                handlerC660102b6 = new HandlerC660102b6(handler, str);
            }
            this.LIZ = handlerC660102b6;
            return;
        }
        this.LIZ = new HandlerC660102b6(str);
    }
}
