package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19tO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21724319tO implements Runnable {
    public static final RunnableC21724319tO a = new RunnableC21724319tO();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C21724519tQ.LIZ = new C21728119u0();
        C21724519tQ.LIZ();
        if (C21720919sq.LIZ(C21722719t8.LIZ())) {
            try {
                C462750HyY.LIZJ(new RunnableC21727219tr("clipboard_invoke", "forbid to check clipboard", new JSONObject(), C21724519tQ.LIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onForbidCheckClipBoard", "java/lang/Exception", ProfileManager.VERSION);
            }
            C462740HyX.LIZ("ZlinkApi", "DevicePrint is activated when canTryAutoCheck return true and sForbidCheckClipboard is true");
            C21729219uB.LIZ.LIZ(C21722719t8.LIZ(), "");
            return;
        }
        C462740HyX.LIZ("ZlinkApi", "checkAndDistributeClipboard is activated when canTryAutoCheck return true and sForbidCheckClipboard is false");
        C21724619tR c21724619tR = C21728919u8.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(c21724619tR, "AppFrontBackHelper.getInstance()");
        Activity activityLIZ = c21724619tR.LIZ();
        if (activityLIZ != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(activityLIZ)) {
            InterfaceC21723119tC interfaceC21723119tC = (InterfaceC21723119tC) C21722819t9.LIZIZ(InterfaceC21723119tC.class);
            if (interfaceC21723119tC != null) {
                interfaceC21723119tC.LJIIIIZZ();
                return;
            }
            return;
        }
        C462750HyY.LIZLLL().postDelayed(new Runnable() { // from class: X.19tD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC21723119tC interfaceC21723119tC2 = (InterfaceC21723119tC) C21722819t9.LIZIZ(InterfaceC21723119tC.class);
                if (interfaceC21723119tC2 != null) {
                    interfaceC21723119tC2.LJIIIIZZ();
                }
            }
        }, 500L);
    }
}
