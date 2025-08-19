package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03CA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CA {
    public static final void LIZ(String str, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair<String, String> pair : params) {
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, linkedHashMap, "com.ss.android.ugc.aweme.FollowMobConstsKt", "com.ss.android.ugc.aweme.FollowMobConstsKt", "mobHelper", "(Ljava/lang/String;[Lkotlin/Pair;)V", ProfileManager.VERSION);
    }
}
