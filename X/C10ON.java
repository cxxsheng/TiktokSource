package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ON, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ON {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "collection_goods");
        eventMapBuilder.appendParam("guidebar_id", i);
        eventMapBuilder.appendParam("guidebar_position", position);
        eventMapBuilder.appendParam("tab_name", "collection_goods");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("goods_guide_bar_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.collection.groupbuy.GuideMobUtil", "com.ss.android.ugc.aweme.commerce.sdk.collection.groupbuy.GuideMobUtil", "mobGuideBarShow", "(ILjava/lang/String;)V", "0");
    }

    public static void LIZ(int i, String position, String str) {
        Intrinsics.checkNotNullParameter(position, "position");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "collection_goods");
        eventMapBuilder.appendParam("guidebar_id", i);
        eventMapBuilder.appendParam("guidebar_position", position);
        eventMapBuilder.appendParam("guidewords", str);
        eventMapBuilder.appendParam("tab_name", "collection_goods");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_goods_guide_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.collection.groupbuy.GuideMobUtil", "com.ss.android.ugc.aweme.commerce.sdk.collection.groupbuy.GuideMobUtil", "mobGuideBarClick", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
