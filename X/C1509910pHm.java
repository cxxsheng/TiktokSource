package X;

import com.bytedance.sdk.bridge.js.delegate.JsCallInterceptor;
import java.util.concurrent.LinkedBlockingDeque;

/* renamed from: X.0pHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509910pHm {
    public static final LinkedBlockingDeque<JsCallInterceptor> LIZ = new LinkedBlockingDeque<>();

    public static void LIZ(JsCallInterceptor jsCallInterceptor) {
        if (jsCallInterceptor == null) {
            return;
        }
        LinkedBlockingDeque<JsCallInterceptor> linkedBlockingDeque = LIZ;
        if (linkedBlockingDeque.contains(jsCallInterceptor)) {
            linkedBlockingDeque.remove(jsCallInterceptor);
        }
        linkedBlockingDeque.addFirst(jsCallInterceptor);
    }
}
