package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HT, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HT {
    public static final void LIZ(String event, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extra, "extra");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, extra, "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mob.AntiAdditionNoticeMobKt", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mob.AntiAdditionNoticeMobKt", "reportEvent", "(Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }
}
