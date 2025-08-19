package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0pT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1516890pT2 extends JSONObject {
    public abstract String LIZ();

    public void LIZIZ() {
        try {
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null) {
                iHostContextDepend.isDebuggable();
            }
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Json(LIZ(), this);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.mon.abs70", "sentappl", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
