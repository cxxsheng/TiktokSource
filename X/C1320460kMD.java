package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSpotCons;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import java.util.HashMap;

/* renamed from: X.0kMD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320460kMD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(HotSpotParam hotSpotParam) {
        String enterFrom;
        int i;
        if (hotSpotParam == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty(hotSpotParam.getEnterMethod())) {
            enterFrom = hotSpotParam.getEnterMethod();
        } else {
            enterFrom = hotSpotParam.getEnterFrom();
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterFrom);
        eventMapBuilderNewBuilder.appendParam("trending_topic", hotSpotParam.getKeyword());
        eventMapBuilderNewBuilder.appendParam("enter_from", hotSpotParam.getEnterFrom());
        String str = HotSpotUtils.LIZ;
        int wordType = hotSpotParam.getWordType();
        HotSpotCons.INSTANCE.getClass();
        if (wordType == HotSpotCons.LIZLLL()) {
            i = 2;
        } else if (wordType == HotSpotCons.LIZ()) {
            i = 3;
        } else if (wordType == HotSpotCons.LJ()) {
            i = 4;
        } else {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("topic_type", i);
        eventMapBuilderNewBuilder.appendParam("previous_page", hotSpotParam.getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("is_fresh", hotSpotParam.getFromNewNearbyTag() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("trending_rank", hotSpotParam.getPosition());
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) hotSpotParam.extraInHotList);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_trending_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.HotSpotMobHelper", "com.ss.android.ugc.aweme.hotspot.HotSpotMobHelper", "mobEnterTrendingPage", "(Lcom/ss/android/ugc/aweme/search/model/HotSpotParam;)V", "0");
    }
}
