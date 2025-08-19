package Y;

import X.C1854550yFe;
import X.C1866710yZG;
import X.C556250Lky;
import X.C559630LqQ;
import X.C574440MYd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ACallableS5S0000100_13 implements Callable {
    public final int $t;
    public long j0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS5S0000100_13 aCallableS5S0000100_13) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", aCallableS5S0000100_13.j0);
        jSONObject.put("from", C556250Lky.LIZIZ);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("detail_page_launch_event", jSONObject, "com.ss.android.ugc.aweme.detail.logs.DetailPageLaunchEventTracker", "com.ss.android.ugc.aweme.detail.logs.DetailPageLaunchEventTracker$end$1", "call", "()V", "0");
        TerminalMonitor.monitorCommonLog("detail_page_launch_event", jSONObject);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS5S0000100_13 aCallableS5S0000100_13) {
        String str;
        try {
            int i = ((int) aCallableS5S0000100_13.j0) / 1000;
            if (i != 0) {
                new C1854550yFe();
                String strValueOf = String.valueOf(i);
                boolean z = C574440MYd.LIZJ;
                HashMap map = new HashMap();
                map.put("parse_time", strValueOf);
                if (!z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("parse_first", str);
                C1866710yZG.LJFF("event_content_parse", map);
                C574440MYd.LIZJ = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.MsgContentResolverWrapper$calculateParseTime$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LIZLLL(e, false);
        }
        return Unit.INSTANCE;
    }

    public ACallableS5S0000100_13(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }
}
