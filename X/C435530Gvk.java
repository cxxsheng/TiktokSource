package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0Gvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435530Gvk implements InterfaceC435500Gvh {
    @Override // X.InterfaceC435500Gvh
    public final void LIZ(C435590Gvq c435590Gvq, Object obj) {
        Object obj2;
        if (c435590Gvq == null || (obj2 = c435590Gvq.LIZ.get()) == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c435590Gvq.LIZIZ, obj2, new Object[]{obj});
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.messagebus.ha.DefaultMessageHandler", "hme", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.messagebus.ha.DefaultMessageHandler", "hme", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (InvocationTargetException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.messagebus.ha.DefaultMessageHandler", "hme", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }
}
