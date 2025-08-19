package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0jcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292160jcZ implements Observer {
    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        try {
            if (observable instanceof C20341314bo) {
                HashMap map = (HashMap) obj;
                ApmAgent.trafficStats(Long.valueOf(((Long) map.get("sent_bytes")).longValue() + ((Long) map.get("received_bytes")).longValue()).longValue(), AnonymousClass0295.LIZ((String) map.get("url")), "websocket", "", null, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.tra67", "u", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
