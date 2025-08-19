package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;

/* renamed from: X.0oVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480070oVe extends BaseStatelessMethod<C1480080oVf, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C1480080oVf c1480080oVf, CallContext callContext) {
        C1480080oVf c1480080oVf2 = c1480080oVf;
        if (TextUtils.equals(c1480080oVf2.LIZ, "toolbar")) {
            if (TextUtils.equals(c1480080oVf2.LIZIZ, "gift")) {
                RxBus.LIZJ().LIZ(new C1480090oVg(1, 1));
                return null;
            }
            return null;
        }
        if (!TextUtils.equals(c1480080oVf2.LIZ, "gift_panel") || !TextUtils.equals(c1480080oVf2.LIZIZ, "prop")) {
            return null;
        }
        RxBus.LIZJ().LIZ(new C1480090oVg(2, 1));
        return null;
    }
}
