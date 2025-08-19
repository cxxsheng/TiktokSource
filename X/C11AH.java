package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11AH, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11AH {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;

    public final void LIZIZ(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (Intrinsics.areEqual(actionType, "leave_tab")) {
            if (System.currentTimeMillis() - this.LIZ <= 5000) {
                LIZ(actionType, String.valueOf(this.LIZJ));
                this.LIZ = 0L;
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(actionType, "enter_history")) {
            if (System.currentTimeMillis() - this.LIZIZ > 30000) {
                return;
            }
            LIZ(actionType, String.valueOf(this.LIZJ));
            this.LIZIZ = 0L;
            return;
        }
        LIZ(actionType, String.valueOf(this.LIZJ));
    }

    public static void LIZ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("action_type", str);
        map.put("is_progress", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("false_refresh", map, "com.ss.android.ugc.aweme.homepage.helper.MobFalseRefreshEventHelper", "com.ss.android.ugc.aweme.homepage.helper.MobFalseRefreshEventHelper", "mobEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
