package X;

import com.bytedance.android.ec.core.imagex.common.ProxyRequestListener;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.listener.RequestListener;
import java.util.Set;

/* renamed from: X.0z2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885120z2x {
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0z2z, com.bytedance.android.ec.core.imagex.common.ProxyRequestListener] */
    public static C1885140z2z LIZ(RequestListener requestListener, BaseRequestListener baseRequestListener) {
        ?? r2 = new ProxyRequestListener() { // from class: X.0z2z
        };
        if (requestListener instanceof ProxyRequestListener) {
            Set<RequestListener> set = ((ProxyRequestListener) requestListener).LIZ.LIZIZ;
            C022V<RequestListener> c022v = r2.LIZ;
            if (set != null) {
                c022v.LIZIZ.addAll(set);
            } else {
                c022v.getClass();
            }
        } else {
            C022V<RequestListener> c022v2 = r2.LIZ;
            if (requestListener != null) {
                c022v2.LIZIZ.add(requestListener);
            } else {
                c022v2.getClass();
            }
        }
        r2.LIZ.LIZIZ.add(baseRequestListener);
        return r2;
    }
}
