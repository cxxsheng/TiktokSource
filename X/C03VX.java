package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03VX, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03VX {
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 7000) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(int i, long j, String enterFrom, String videoType, String groupId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(j);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(i);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(groupId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("duration", StringBuilderCache.release(sb)), TuplesKt.to("addiction_notice_type", StringBuilderCache.release(sb2)), TuplesKt.to("group_id", StringBuilderCache.release(sb3)), TuplesKt.to("video_type", videoType)), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionExtensionKt", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionExtensionKt", "reportAntiAddictionStayTime", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
