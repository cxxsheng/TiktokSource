package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.HotSearchInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320190kLm {
    @JvmStatic
    public static C1320180kLl LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (C1320180kLl) ViewModelProviders.of((FragmentActivity) activity).get(C1320180kLl.class);
    }

    @JvmStatic
    public static HotSearchItem LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return LIZIZ(activity).c.getValue();
    }

    @JvmStatic
    public static void LJII(FragmentActivity context, HotSearchItem hotSearchItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (hotSearchItem == null) {
            return;
        }
        LIZIZ(context).c.setValue(hotSearchItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(EventMapBuilder eventMapBuilder, FragmentActivity context) {
        int iEquals;
        String str;
        String word;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        C1320180kLl c1320180kLlLIZIZ = LIZIZ(context);
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
        HotSearchItem value = c1320180kLlLIZIZ.c.getValue();
        if (value != null && (word = value.getWord()) != null) {
            iEquals = word.equals(feedParamLIZ.getHotSearch());
        } else {
            iEquals = 1;
        }
        eventMapBuilder.appendParam("is_enter_topic", iEquals);
        boolean z = c1320180kLlLIZIZ.e;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_live", str);
        if (!c1320180kLlLIZIZ.b) {
            str2 = "0";
        }
        eventMapBuilder.appendParam("is_anchor", str2);
        eventMapBuilder.appendParam("enter_from", c1320180kLlLIZIZ.f);
        eventMapBuilder.appendParam("previous_page", feedParamLIZ.getPreviousPage());
        if (!TextUtils.isEmpty(c1320180kLlLIZIZ.a)) {
            eventMapBuilder.appendParam("previous_page", c1320180kLlLIZIZ.a);
        }
        Aweme awemeAl1 = C2002107m4.al1(context);
        if (awemeAl1 != null && awemeAl1.getHotSearchInfoStruct() != null) {
            HotSearchInfoStruct hotSearchInfoStruct = awemeAl1.getHotSearchInfoStruct();
            Intrinsics.checkNotNull(hotSearchInfoStruct);
            HashMap<String, String> logExtra = hotSearchInfoStruct.getLogExtra();
            if (logExtra != null) {
                eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) logExtra);
            }
        }
    }

    @JvmStatic
    public static Map LJ(Context context, boolean z) {
        String hotEnterMethod;
        String hotSearch;
        String sentenceId;
        Integer numValueOf;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (fragmentActivity instanceof HotSpotDetailActivity) {
            if (Intrinsics.areEqual(((C1319610kKq) ((HotSpotDetailActivity) fragmentActivity).L1.getValue()).h.getValue(), Boolean.TRUE)) {
                return new LinkedHashMap();
            }
            C1994307ko.b.getClass();
            FeedParam feedParamLIZ = C562730LvQ.LIZ(fragmentActivity);
            if (!feedParamLIZ.isHotSpot()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("anchor_id", feedParamLIZ.getAnchorId());
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                return mapBuilder;
            }
            C1320180kLl c1320180kLlLIZIZ = LIZIZ(fragmentActivity);
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            HotSearchItem value = c1320180kLlLIZIZ.c.getValue();
            if (TextUtils.equals(feedParamLIZ.getHotEnterMethod(), "homepage_channel")) {
                hotEnterMethod = "homepage_channel_trending";
            } else {
                hotEnterMethod = feedParamLIZ.getHotEnterMethod();
            }
            eventMapBuilderNewBuilder2.appendParam("enter_method", hotEnterMethod);
            if (value == null || (hotSearch = value.getWord()) == null) {
                hotSearch = feedParamLIZ.getHotSearch();
            }
            eventMapBuilderNewBuilder2.appendParam("trending_topic", hotSearch);
            Integer numValueOf2 = null;
            if (value != null) {
                sentenceId = value.getSentenceId();
            } else {
                sentenceId = null;
            }
            eventMapBuilderNewBuilder2.appendParam("sentence_id", sentenceId);
            eventMapBuilderNewBuilder2.appendParam("order", c1320180kLlLIZIZ.d + 1);
            LIZ(eventMapBuilderNewBuilder2, fragmentActivity);
            if (z) {
                int value2 = NetworkUtils.LIZ(context).getValue();
                if (value2 == NetworkUtils.NetworkType.WIFI.getValue()) {
                    value2 = 5;
                } else if (value2 == NetworkUtils.NetworkType.MOBILE_4G.getValue()) {
                    value2 = 4;
                }
                eventMapBuilderNewBuilder2.appendParam("access", value2);
                eventMapBuilderNewBuilder2.appendParam("internet_speed", C20049013Px.LIZLLL());
                if (value != null) {
                    numValueOf = Integer.valueOf(value.getVideoCount());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder2.appendParam("trending_item_cnt", numValueOf);
                if (value != null) {
                    numValueOf2 = Integer.valueOf(value.getRoomCount());
                }
                eventMapBuilderNewBuilder2.appendParam("trending_live_cnt", numValueOf2);
                if (C459970Hu4.LIZIZ() != null) {
                    numLIZIZ = C459970Hu4.LIZIZ();
                } else {
                    numLIZIZ = -1;
                }
                Intrinsics.checkNotNull(numLIZIZ);
                eventMapBuilderNewBuilder2.appendParam("cpu_rate", numLIZIZ.intValue());
            }
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            return mapBuilder2;
        }
        return new LinkedHashMap();
    }

    public static Map LJFF(Context context, HotSearchItem hotSearchItem, int i) {
        String word;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(fragmentActivity);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", feedParamLIZ.getHotEnterMethod());
        String sentenceId = null;
        if (hotSearchItem != null) {
            word = hotSearchItem.getWord();
        } else {
            word = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", word);
        if (hotSearchItem != null) {
            sentenceId = hotSearchItem.getSentenceId();
        }
        eventMapBuilderNewBuilder.appendParam("sentence_id", sentenceId);
        eventMapBuilderNewBuilder.appendParam("order", i);
        eventMapBuilderNewBuilder.appendParam("type", "recom_topic");
        LIZ(eventMapBuilderNewBuilder, fragmentActivity);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @JvmStatic
    public static Map LJI(Context context, HotSearchItem hotSearchItem, int i) {
        String id;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(fragmentActivity);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String word = null;
        if (hotSearchItem != null) {
            id = hotSearchItem.getId();
        } else {
            id = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", id);
        if (hotSearchItem != null) {
            word = hotSearchItem.getWord();
        }
        eventMapBuilderNewBuilder.appendParam("words_content", word);
        eventMapBuilderNewBuilder.appendParam("words_position", i + 1);
        eventMapBuilderNewBuilder.appendParam("words_source", "trending_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", feedParamLIZ.getHotEnterMethod());
        IHotSpotFeedService.Companion.getClass();
        if (C1331610keC.LIZIZ.isTrendingNew(hotSearchItem)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_rising_topic", str);
        LIZ(eventMapBuilderNewBuilder, fragmentActivity);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @JvmStatic
    public static Map LIZLLL(Context context, HotSearchItem hotSearchItem, boolean z, Integer num) {
        String word;
        String sentenceId;
        int iIntValue;
        String mTabName;
        String str;
        Integer numValueOf;
        String str2;
        HotSpotBoardTabStruct hotSpotBoardTabStruct;
        HotSpotBoardTabStruct hotSpotBoardTabStruct2;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(fragmentActivity);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", feedParamLIZ.getHotEnterMethod());
        Integer numValueOf2 = null;
        if (hotSearchItem != null) {
            word = hotSearchItem.getWord();
        } else {
            word = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", word);
        if (hotSearchItem != null) {
            sentenceId = hotSearchItem.getSentenceId();
        } else {
            sentenceId = null;
        }
        eventMapBuilderNewBuilder.appendParam("sentence_id", sentenceId);
        if (num != null) {
            iIntValue = num.intValue() + 1;
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("order", iIntValue);
        LIZ(eventMapBuilderNewBuilder, fragmentActivity);
        if (hotSearchItem != null && (hotSpotBoardTabStruct2 = hotSearchItem.channelInfo) != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            mTabName = hotSpotBoardTabStruct2.getMTabName();
            if (mTabName == null) {
                mTabName = applicationContext.getString(R.string.__res_0x7f1139d5);
                Intrinsics.checkNotNullExpressionValue(mTabName, "getString(...)");
            }
        } else {
            mTabName = null;
        }
        eventMapBuilderNewBuilder.appendParam("keyword_type", mTabName);
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_fresh", str);
        if (hotSearchItem != null) {
            numValueOf = Integer.valueOf(hotSearchItem.getPosition());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_rank", numValueOf);
        if (hotSearchItem != null && hotSearchItem.getParentWord() != null) {
            str2 = "relate";
        } else {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("topic_type", str2);
        IHotSpotFeedService.Companion.getClass();
        if (!C1331610keC.LIZIZ.isTrendingNew(hotSearchItem)) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_rising_topic", str3);
        if (hotSearchItem != null) {
            numValueOf2 = Integer.valueOf(hotSearchItem.getLabel());
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_tag_id", numValueOf2);
        if (hotSearchItem != null && (hotSpotBoardTabStruct = hotSearchItem.channelInfo) != null && hotSpotBoardTabStruct.getMBoardType() == 1) {
            eventMapBuilderNewBuilder.appendParam("city_code", hotSearchItem.cityCode);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }
}
