package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21720319sk {
    public static final Set<AbstractC1033140csn> LIZ = new LinkedHashSet();

    @JvmStatic
    public static final void onAdEvent(final String str, final JSONObject jSONObject) {
        C20317814Vh c20317814Vh;
        Executor executor;
        C2335721GOh c2335721GOhLJIIJJI = C2335721GOh.LJIIJJI();
        Intrinsics.checkExpressionValueIsNotNull(c2335721GOhLJIIJJI, "AdTrackerSDKImpl.getInstance()");
        if (c2335721GOhLJIIJJI.LIZ && (c20317814Vh = C2335721GOh.LJIIJJI().LIZJ) != null && c20317814Vh.LIZIZ) {
            if (C21720219sj.LIZIZ != null) {
                executor = C21720219sj.LIZIZ;
            } else {
                synchronized (C21720219sj.class) {
                    if (C21720219sj.LIZIZ == null) {
                        C21720219sj.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
                    }
                }
                executor = C21720219sj.LIZIZ;
            }
            executor.execute(new Runnable() { // from class: X.0csm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (jSONObject.optInt("is_ad_event", 0) == 1) {
                        Set<AbstractC1033140csn> set = C21720319sk.LIZ;
                        Iterator<AbstractC1033140csn> it = C21720319sk.LIZ.iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().LIZ(str, jSONObject);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ad.daemon.Daemon$onAdEvent$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                }
            });
        }
    }
}
