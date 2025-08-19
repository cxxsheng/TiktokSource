package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ab.ABLSExpInterceptOpt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02Ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C598202Ev {
    public static volatile boolean LIZ;
    public static final HashMap<String, InterfaceC598502Ey<?>> LIZIZ = new HashMap<>();
    public static C598102Eu LIZJ;

    @JvmStatic
    public static final boolean LIZ() {
        if (!LIZ && ((Boolean) ABLSExpInterceptOpt.LIZ.getValue()).booleanValue() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ() {
        C598102Eu c598102Eu = LIZJ;
        if (c598102Eu != null) {
            LIZJ = null;
            synchronized (C598602Ez.LIZ) {
                C598602Ez.LIZIZ.remove(c598102Eu);
            }
        }
    }

    @JvmStatic
    public static final void LIZJ() {
        if (!((Boolean) ABLSExpInterceptOpt.LIZ.getValue()).booleanValue()) {
            return;
        }
        try {
            Iterator<Map.Entry<String, InterfaceC598502Ey<?>>> it = LIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().update();
            }
            LIZIZ.clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.ABLSHelper", "u", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
