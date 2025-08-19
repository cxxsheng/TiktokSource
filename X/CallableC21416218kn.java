package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class CallableC21416218kn<V> implements Callable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C199L b;
    public final /* synthetic */ C21416118km c;
    public final /* synthetic */ String d;

    public CallableC21416218kn(boolean z, C199L c199l, C21416118km c21416118km, String str) {
        this.a = z;
        this.b = c199l;
        this.c = c21416118km;
        this.d = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        int i;
        try {
            if (this.a) {
                i = 0;
            } else {
                i = 1;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("material_url", this.b.LIZ);
            jSONObject.put("egg_type", this.c.LIZ);
            jSONObject.put("egg_id", this.c.LJ);
            jSONObject.put("creative_id", this.c.LIZIZ);
            jSONObject.put("log_extra", this.c.LIZJ);
            jSONObject.put("aweme_id", this.c.LIZLLL);
            TerminalMonitor.monitorStatusRate(this.d, i, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.eg.im.log.CommerceEggMonitorLog$monitorStatusRate$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
