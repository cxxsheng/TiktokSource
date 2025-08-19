package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0en3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106460en3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String recallFrom, String aid, boolean z) {
        Intrinsics.checkNotNullParameter(recallFrom, "recallFrom");
        Intrinsics.checkNotNullParameter(aid, "aid");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_aid_local_play_check_cut", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("recall_from", recallFrom), TuplesKt.to("has_more", String.valueOf(z)), TuplesKt.to("aid", aid)), "com.ss.android.ugc.aweme.follow.preload.FollowAidCacheUtil", "com.ss.android.ugc.aweme.follow.preload.FollowAidCacheUtil", "mobAidCacheRecall", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
