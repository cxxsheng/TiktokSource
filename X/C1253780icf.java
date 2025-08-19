package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.impl.route_out.control.MatchResult;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import org.json.JSONObject;

/* renamed from: X.0icf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253780icf {
    public final C1254550idu LIZ;
    public final MatchResult LIZIZ;
    public final ControlRule LIZJ;
    public final boolean LIZLLL;

    public final String toString() {
        JSONObject jsonObject$route_monitor_release;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{result=");
        sb.append(this.LIZIZ);
        sb.append(", hasRuleForCertId=");
        sb.append(this.LIZLLL);
        sb.append(", routeOutInfo=");
        sb.append(this.LIZ);
        sb.append(",rule=");
        ControlRule controlRule = this.LIZJ;
        if (controlRule != null) {
            jsonObject$route_monitor_release = controlRule.toJsonObject$route_monitor_release();
        } else {
            jsonObject$route_monitor_release = null;
        }
        sb.append(jsonObject$route_monitor_release);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1253780icf(C1254550idu c1254550idu, MatchResult matchResult, ControlRule controlRule, boolean z) {
        this.LIZ = c1254550idu;
        this.LIZIZ = matchResult;
        this.LIZJ = controlRule;
        this.LIZLLL = z;
    }
}
