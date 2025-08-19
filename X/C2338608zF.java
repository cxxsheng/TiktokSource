package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2338608zF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, boolean z, Boolean bool, Map map, int i3) {
        String str7;
        String str8;
        Boolean bool2 = bool;
        if ((i3 & 1024) != 0) {
            bool2 = null;
        }
        if ((i3 & 2048) != 0) {
            map = null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", str);
        bundle.putString("enter_method", str2);
        bundle.putString("group_id", str3);
        bundle.putString("account_type", str4);
        bundle.putString("author_id", str5);
        bundle.putString("log_pb", str6);
        bundle.putInt("video_time", i);
        bundle.putInt("video_pct", i2);
        String str9 = ProfileManager.VERSION;
        if (z) {
            str7 = "2";
        } else {
            str7 = ProfileManager.VERSION;
        }
        bundle.putString("danmaku_pub_style", str7);
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.isPad()) {
            if (!iPadCommonServiceDelegate.LIZIZ()) {
                str8 = "0";
            } else {
                str8 = ProfileManager.VERSION;
            }
            bundle.putString("is_landscape_status", str8);
        } else {
            bundle.putString("is_landscape_status", "0");
        }
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            bundle.putInt("group_source", C1695730u7U.LJJIFFI(aweme));
            bundle.putLong("episode_type", C1695730u7U.LJJ(aweme));
            bundle.putString("album_id", C1695730u7U.LJIIZILJ(aweme));
            bundle.putString("episode_id", C1695730u7U.LJIJJLI(aweme));
        }
        if (!Intrinsics.areEqual(bool2, Boolean.TRUE)) {
            str9 = "0";
        }
        bundle.putString("is_pause_mode", str9);
        bundle.putInt("is_from_pinch_mode", FeedPinchService.INSTANCE.isPinchStableView(ActivityStack.getTopActivity(), str) ? 1 : 0);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_pub_click", bundle, "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.TrackUtils", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.TrackUtils", "reportPortraitDanmakuInputPanelClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/Boolean;Ljava/util/Map;)V", "0");
    }
}
