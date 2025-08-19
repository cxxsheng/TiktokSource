package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;

/* renamed from: X.0Fc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397880Fc7 {
    public static final Bundle LIZ;

    static {
        Bundle bundleLJJJJZI;
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            bundleLJJJJZI = xrtcProxy.LJJJJZI();
        } else {
            bundleLJJJJZI = null;
        }
        LIZ = bundleLJJJJZI;
    }
}
