package X;

import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16s0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20951316s0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i, String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        if (((!StringsKt__StringsKt.isBlank(activityId)) && !Intrinsics.areEqual(activityId, "0")) || i == IRivalRankRecommendResponse.LoadType.OnlyCommonPanel.ordinal()) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C289910BHu.LJ(new PluginProperty(key, ""), value);
    }
}
