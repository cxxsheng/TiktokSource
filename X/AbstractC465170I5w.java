package X;

import O.O;
import android.webkit.URLUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0I5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC465170I5w<T> extends AbstractRunnableC465190I5y<T> {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C0I63 c0i63;
        String strLIZ;
        C0I65 c0i65;
        String str = this.a;
        if (!URLUtil.isValidUrl(str)) {
            LIZ(new IllegalArgumentException("target url is invalid"));
            return;
        }
        C0I65 c0i652 = null;
        boolean z = false;
        if (this.f) {
            if (C1G1S.LIZ() && (c0i65 = C1G1S.LIZ.LJIIJJI) != null) {
                z = true;
                c0i652 = c0i65;
            }
            if (C444000HMl.LIZ == null) {
                synchronized (C444000HMl.class) {
                    if (C444000HMl.LIZ == null) {
                        C444000HMl.LIZ = new C444000HMl();
                    }
                }
            }
            c0i63 = C444000HMl.LIZ;
        } else {
            if (C1G1S.LIZ()) {
                c0i63 = C1G1S.LIZ.LIZLLL;
            }
            LIZ(new IllegalStateException("do not have a network executor"));
        }
        if (c0i63 != null || c0i652 != null) {
            try {
                Map<String, String> map = this.b;
                if (C1G1S.LJIIIZ()) {
                    C444500HOj.LIZIZ(O.C("请求url:", str, "; 请求参数:", C441910HEk.LIZJ(map)));
                }
                if (z && c0i652 != null) {
                    strLIZ = c0i652.LIZ(str, map);
                } else {
                    strLIZ = c0i63.LIZ(str, this.c, map);
                }
                LIZIZ(LIZJ(strLIZ));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ne.ta.DoPostTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                LIZ(e);
                return;
            }
        }
        LIZ(new IllegalStateException("do not have a network executor"));
    }

    public AbstractC465170I5w(String str, Map<String, String> map, C0I64<T> c0i64) {
        super(str, map, null, c0i64);
    }
}
