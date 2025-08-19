package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;

/* renamed from: X.0AeY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271990AeY {
    public static void LIZ(C271670Ae2 c271670Ae2) {
        try {
            c271670Ae2.LJ.setAdapter(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com21.inn6.h.inn24", "relinnpag1ada", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C277150Ams c277150Ams = c271670Ae2.LJII;
        if (c277150Ams != null) {
            InterfaceC272740Afl interfaceC272740Afl = c277150Ams.e;
            ((HashSet) ((AbstractC272200Aet) interfaceC272740Afl).a).remove(c277150Ams.f);
            c271670Ae2.LJII = null;
        }
        AbstractC272200Aet abstractC272200Aet = c271670Ae2.LIZJ;
        if (abstractC272200Aet != null) {
            abstractC272200Aet.release();
            c271670Ae2.LIZJ = null;
        }
        if (c271670Ae2.LJIIIIZZ != null) {
            c271670Ae2.LJIIIIZZ = null;
        }
    }
}
