package X;

import com.bytedance.android.live.core.feed.LiveFeedType;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Apv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279040Apv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, LiveFeedType type, String str3, boolean z) {
        String str4;
        Intrinsics.checkNotNullParameter(type, "type");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from_merge", str);
        pairArr[1] = TuplesKt.to("enter_method", str2);
        if (z) {
            str4 = "success";
        } else {
            str4 = "error";
        }
        pairArr[2] = TuplesKt.to("result", str4);
        pairArr[3] = TuplesKt.to("feed_type", type.lowerName());
        pairArr[4] = TuplesKt.to("live_feed_url", str3);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_feed_result", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }
}
