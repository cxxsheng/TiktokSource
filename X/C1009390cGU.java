package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import java.util.HashMap;

/* renamed from: X.0cGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009390cGU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Aweme aweme) {
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(LIZ(aweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_trending_top_cap_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobUtils", "mobSkyLightEnterShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }

    public static HashMap LIZ(Aweme aweme) {
        String groupId;
        Long sentenceId;
        HotListStruct hotListStruct;
        HotListStruct hotListStruct2;
        HashMap map = new HashMap();
        String hotSpotWord = null;
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        map.put("group_id", String.valueOf(groupId));
        if (aweme != null && (hotListStruct2 = aweme.getHotListStruct()) != null) {
            sentenceId = hotListStruct2.getSentenceId();
        } else {
            sentenceId = null;
        }
        map.put("ac_sentence_id", String.valueOf(sentenceId));
        if (aweme != null && (hotListStruct = aweme.getHotListStruct()) != null) {
            hotSpotWord = hotListStruct.getHotSpotWord();
        }
        map.put("topic_name", String.valueOf(hotSpotWord));
        return map;
    }
}
