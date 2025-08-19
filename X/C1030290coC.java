package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.JvmStatic;

@ABKey("follow_feed_empty_recommend_card")
/* renamed from: X.0coC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030290coC {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_feed_empty_recommend_card", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn() && LIZ) {
            return true;
        }
        return false;
    }
}
