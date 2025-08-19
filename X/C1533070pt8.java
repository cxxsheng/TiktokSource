package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533070pt8 implements C0XL3 {
    public static final C1533070pt8 LIZ = new C1533070pt8();

    @Override // X.C0XL3
    public final C0XL2 LIZ() {
        String str;
        String strLIZJ = LIZJ("follow_feed_lottie_res");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append(File.separator);
        sb.append("profile_img_empty_userlist_light.png");
        String strRelease = StringBuilderCache.release(sb);
        boolean zLJII = C1532150pre.LJII();
        if (!LIZ.LIZLLL(strRelease, "follow_feed_lottie_res")) {
            strRelease = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        if (zLJII) {
            str = "https://tosv.byted.org/obj/gecko-internal/1324/gecko/resource/follow_feed_lottie_res/";
        } else {
            str = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/follow_feed_lottie_res/";
        }
        sb2.append(str);
        sb2.append("profile_img_empty_userlist_light.png");
        return new C0XL2(strRelease, StringBuilderCache.release(sb2));
    }

    public final String LIZJ(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), channelName);
    }

    @Override // X.C0XL3
    public final String LIZIZ(String resName) {
        Intrinsics.checkNotNullParameter(resName, "resName");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_gecko_res_access", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("res_name", resName), TuplesKt.to("type", "get_channel_path")), "com.ss.android.ugc.aweme.feed.util.FollowFeedLottieResUtil", "com.ss.android.ugc.aweme.feed.util.FollowFeedLottieResUtil", "getResByName", "(Ljava/lang/String;)Ljava/lang/String;", "0");
        String strLIZJ = LIZJ("follow_feed_lottie_res");
        new StringBuilder();
        String strC = O.C(strLIZJ, File.separator, resName);
        if (!LIZ.LIZLLL(strC, "follow_feed_lottie_res")) {
            return null;
        }
        return strC;
    }

    public final boolean LIZLLL(String filePath, String channel) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(channel, "channel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_gecko_res_access", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("res_name", filePath), TuplesKt.to("type", "check_is_prepared")), "com.ss.android.ugc.aweme.feed.util.FollowFeedLottieResUtil", "com.ss.android.ugc.aweme.feed.util.FollowFeedLottieResUtil", "isResourcePrepared", "(Ljava/lang/String;Ljava/lang/String;)Z", "0");
        if (!GeckoUtils.checkIsExists(channel)) {
            return false;
        }
        return new File(filePath).exists();
    }
}
