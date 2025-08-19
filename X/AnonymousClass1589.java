package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponMessage;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;

/* renamed from: X.1589, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1589 implements C158B {
    @Override // X.C158B
    public final Object LIZ(C155W c155w) {
        try {
            return JsonParseUtils.LIZJ(new String(c155w.getPayload()), CouponMessage.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not.ws.par.poi210", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
