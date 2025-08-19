package X;

import android.util.Log;
import com.ss.android.ugc.aweme.im.abtest.IMTabPercentTailOptExp;
import java.util.HashMap;
import me.ele.lancet.base.Origin;

/* renamed from: X.14sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20446814sp {
    public final Boolean LIZ = Boolean.FALSE;

    public final void LIZ() {
        if (IMTabPercentTailOptExp.LIZ()) {
            if (this.LIZ.booleanValue() && C470940ISb.LIZ()) {
                HashMap map = new HashMap();
                map.put("error_stack", Log.getStackTraceString(new Throwable()));
                C1866710yZG.LJFF("im_sdk_wcdb_used_in_main_thread", map);
                Origin.callVoid();
                return;
            }
            return;
        }
        if (!C470940ISb.LIZ()) {
        }
    }
}
