package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0QTE, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QTE {
    public static void LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", "click_to_bottom");
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
        eventMapBuilderNewBuilder.appendParam("token_type", "ai_chat_integration");
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c85052");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiToBottomActionMob", "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiToBottomActionMob", "mobBottomClick", "()V", "0");
    }

    public static void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", "click_to_bottom");
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
        eventMapBuilderNewBuilder.appendParam("token_type", "ai_chat_integration");
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c85052");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiToBottomActionMob", "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiToBottomActionMob", "mobBottomShow", "()V", "0");
    }
}
