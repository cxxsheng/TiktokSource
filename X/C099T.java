package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;

@ABKey("search_aigc_deep_think_integrated_into_input_box")
/* renamed from: X.099T, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C099T {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "search_aigc_deep_think_integrated_into_input_box", 31744, false);

    public static boolean LIZ() {
        if (LIZ && SearchAiInputHotZoneExperiment.LIZ()) {
            return true;
        }
        return false;
    }
}
