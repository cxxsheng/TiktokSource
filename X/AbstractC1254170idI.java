package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;

/* renamed from: X.0idI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1254170idI {
    public abstract void LIZIZ(C1253780icf c1253780icf);

    public abstract void LIZJ(ControlRule controlRule);

    public abstract void LIZLLL(ControlRule controlRule);

    public void LIZ(ControlRule controlRule, boolean z) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ruleExecFinished() called with: canOpen = ");
        sb.append(z);
        sb.append(", rule = ");
        sb.append(controlRule);
        logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
    }
}
