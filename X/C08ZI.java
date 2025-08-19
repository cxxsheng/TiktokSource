package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ZI, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08ZI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "ai_chat_original_page");
        eventMapBuilderNewBuilder.appendParam("button_type", "click_close");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("original_page_click_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "mobOriginalPageClickCloseEvent", "()V", "0");
    }

    public static void LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZIZ(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("app_guide_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "mobGuideEntranceShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static EventMapBuilder LIZIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        eventMapBuilder.appendParam("enter_from", "ai_chat_original_page");
        eventMapBuilder.appendParam(Constants.APP_ID, "615883");
        eventMapBuilder.appendParam("btm", "a1128.b876950.c451783");
        eventMapBuilder.appendParam("show_position", "aichat_bot_logo");
        eventMapBuilder.appendParam("guide_type", "icon");
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        return eventMapBuilder;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, String str, Aweme aweme, LogPbBean logPbBean) {
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("log_pb", logPbBean);
    }
}
