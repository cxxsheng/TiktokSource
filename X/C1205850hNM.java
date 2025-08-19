package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205850hNM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String str2, String module_type) {
        Intrinsics.checkNotNullParameter(module_type, "module_type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c000818");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("module_name", "application_idea");
        eventMapBuilderNewBuilder.appendParam("page_name", "ai_chat");
        eventMapBuilderNewBuilder.appendParam("module_type", module_type);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("enter_from_second", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_module_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.gaokao.AiSearchGaokaoTipsEvent", "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.gaokao.AiSearchGaokaoTipsEvent", "mobShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(String str, String str2, String button_type, String module_type) {
        Intrinsics.checkNotNullParameter(button_type, "button_type");
        Intrinsics.checkNotNullParameter(module_type, "module_type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c000818");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("enter_from_second", str2);
        eventMapBuilderNewBuilder.appendParam("module_name", "application_idea");
        eventMapBuilderNewBuilder.appendParam("page_name", "ai_chat");
        eventMapBuilderNewBuilder.appendParam("button_type", button_type);
        eventMapBuilderNewBuilder.appendParam("module_type", module_type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_module_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.gaokao.AiSearchGaokaoTipsEvent", "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.gaokao.AiSearchGaokaoTipsEvent", "mobClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
