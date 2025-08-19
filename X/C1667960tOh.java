package X;

import android.text.TextUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667960tOh {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(Aweme aweme) {
        if (aweme != null) {
            if (aweme.isStory()) {
                return "story";
            }
            if (aweme.getAwemeType() == 68) {
                if (BgPIPPlayOptConfig.LIZ()) {
                    return "image";
                }
                return "caption";
            }
            return UGCMonitor.TYPE_VIDEO;
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static void LIZIZ(Long l, String str, Aweme aweme) {
        if (l != null) {
            l.longValue();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("duration", l.longValue());
            if (str == null) {
                str = "switch_to_background";
            }
            eventMapBuilder.appendParam("small_window_enter_method", str);
            eventMapBuilder.appendParam("content_type", LIZJ(aweme));
            eventMapBuilder.appendParam("small_window_type", "pinch");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_duration", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "floatWinDuration", "(Ljava/lang/Long;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }

    public static void LIZ(Boolean bool, String str, String str2, int i) {
        if ((i & 1) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        String str3 = "switch_to_background";
        if ((i & 4) != 0) {
            str2 = "switch_to_background";
        }
        if (TextUtils.isEmpty(str)) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                str = "auto";
            } else {
                str = "click";
            }
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("event_type", str);
        if (str2 != null) {
            str3 = str2;
        }
        eventMapBuilder.appendParam("small_window_enter_method", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_small_window_mode", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "dismissFloatWin", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
