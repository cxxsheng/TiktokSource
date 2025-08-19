package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138780fdB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HashMap map = new HashMap();
        map.put("enter_from", enterFrom);
        map.put("params_for_special", "performance");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_lucky_enter_click", map, "com.ss.android.ugc.aweme.ug.stat.UgRewardChainStat", "com.ss.android.ugc.aweme.ug.stat.UgRewardChainStat", "mobEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HashMap map = new HashMap();
        map.put("enter_from", enterFrom);
        map.put("params_for_special", "performance");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_lucky_enter_show", map, "com.ss.android.ugc.aweme.ug.stat.UgRewardChainStat", "com.ss.android.ugc.aweme.ug.stat.UgRewardChainStat", "mobEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }
}
