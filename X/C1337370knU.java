package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.Map;

/* renamed from: X.0knU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337370knU {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i) {
        if (i == 1) {
            return "heat";
        }
        if (i != 2) {
            return null;
        }
        return "user_count";
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentActivity r45, com.ss.android.ugc.aweme.feed.model.Aweme r46, com.ss.android.ugc.aweme.music.model.Music r47, com.ss.android.ugc.aweme.feed.param.FeedParam r48, java.lang.Integer r49, java.lang.Integer r50, boolean r51, java.lang.Integer r52, java.lang.Integer r53) {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1337370knU.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.music.model.Music, com.ss.android.ugc.aweme.feed.param.FeedParam, java.lang.Integer, java.lang.Integer, boolean, java.lang.Integer, java.lang.Integer):void");
    }

    public static void LIZJ(String str, Music music, Aweme aweme, Integer num, Integer num2, boolean z, Integer num3, Integer num4, Map map, int i) {
        Long lValueOf;
        String musicName;
        String groupId;
        int iIntValue;
        String authorUid = null;
        if ((i & 64) != 0) {
            num3 = null;
        }
        if ((i & 128) != 0) {
            num4 = null;
        }
        if ((i & 256) != 0) {
            map = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!z) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
            eventMapBuilderNewBuilder.appendParam("bottom_page", "video_feed_enter");
            eventMapBuilderNewBuilder.appendParam("btn_type", ProfileManager.VERSION);
        } else {
            eventMapBuilderNewBuilder.appendParam("page", "hot_music_list");
            eventMapBuilderNewBuilder.appendParam("previous_page", "hot_music_video");
        }
        if (music != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
        if (music != null) {
            musicName = music.getMusicName();
        } else {
            musicName = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_name", musicName);
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        eventMapBuilderNewBuilder.appendParam("song_order", iIntValue);
        eventMapBuilderNewBuilder.appendParam("video_order", num2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (num3 != null) {
            int iIntValue2 = num3.intValue();
            eventMapBuilderNewBuilder.appendParam("anchor_type", LIZIZ(num3.intValue()));
            if (iIntValue2 != 1) {
                if (iIntValue2 == 2) {
                    eventMapBuilderNewBuilder.appendParam("user_count", num4);
                }
            } else {
                eventMapBuilderNewBuilder.appendParam("heat", num4);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartLogUtil", "com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartLogUtil", "logShootBtnShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/model/Music;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;)V", "0");
    }
}
