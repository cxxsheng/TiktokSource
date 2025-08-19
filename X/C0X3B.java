package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAIVoiceHotZoneIncreaseExperiment;

@ABKey("search_ai_flow_voice_input")
/* renamed from: X.0X3B, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X3B {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "search_ai_flow_voice_input", 31744, false);

    public static boolean LIZ() {
        if (!LIZ && !((Boolean) SearchAIVoiceHotZoneIncreaseExperiment.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }
}
