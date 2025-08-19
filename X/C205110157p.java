package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.157p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205110157p implements C158B {
    @Override // X.C158B
    public final Object LIZ(C155W c155w) {
        Iterator it = ((HashSet) C789020UqX.LIZIZ.LIZ).iterator();
        Object objLIZJ = null;
        Class classByMethod = null;
        while (it.hasNext() && (classByMethod = ((C0UFR) it.next()).getClassByMethod(c155w.getMethod())) == null) {
        }
        if (classByMethod == null) {
            return null;
        }
        try {
            objLIZJ = JsonParseUtils.LIZJ(new String(c155w.getPayload()), classByMethod);
            return objLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not.ws.par.mes47", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return objLIZJ;
        }
    }
}
