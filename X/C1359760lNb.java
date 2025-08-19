package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359760lNb {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public String LIZJ;

    public final void LIZ() {
        this.LIZIZ.put("event_type", this.LIZ);
        String str = this.LIZJ;
        if (str != null) {
            this.LIZIZ.put("interest_type", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("learn_interest_window", this.LIZIZ, "com.bytedance.ies.ugc.aweme.learning.utils.mob.InterestSelectionMobEvent", "com.bytedance.ies.ugc.aweme.learning.utils.mob.InterestSelectionMobEvent", "post", "()V", "0");
    }

    public C1359760lNb(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = new LinkedHashMap();
    }
}
