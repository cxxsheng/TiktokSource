package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixCachalotExperiment;

@ABKey("enable_search_dynamic_refactor_1")
/* renamed from: X.010W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010W {
    public static final boolean LIZ;

    static {
        boolean z;
        boolean z2 = true;
        if (ABManager.getInstance().getBooleanValue(true, "enable_search_dynamic_refactor_1", 31744, true)) {
            z = true;
        } else {
            z = false;
        }
        if (!SearchMixCachalotExperiment.LIZ()) {
            z2 = z;
        }
        LIZ = z2;
    }
}
