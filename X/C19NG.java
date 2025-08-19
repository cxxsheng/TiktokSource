package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.19NG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19NG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Aweme aweme, String str, String str2, String str3, Function1 function1) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZ(aweme, str, str2, str3, null, null, null, eventMapBuilder);
        function1.invoke(eventMapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kuaduan_open_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionMobHelper", "com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionMobHelper", "onJumpReport", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)V", "0");
    }

    public static void LIZJ(Aweme aweme, String str, String str2, String str3, Function1 function1) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZ(aweme, str, str2, str3, null, null, null, eventMapBuilder);
        function1.invoke(eventMapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kuaduan_cancel_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionMobHelper", "com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionMobHelper", "onStayReport", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)V", "0");
    }

    public static void LIZLLL(Aweme aweme, String str, String str2, String str3, Function1 function1) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        LIZ(aweme, str, str2, str3, null, null, null, eventMapBuilder);
        if (function1 != null) {
            function1.invoke(eventMapBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kuaduan_window_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionMobHelper", "com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionMobHelper", "onWindowShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)V", "0");
    }

    public static void LIZ(Aweme aweme, String str, String str2, String str3, String str4, String str5, Boolean bool, EventMapBuilder eventMapBuilder) {
        String aid;
        String authorUid;
        String str6;
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("from_module", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilder.appendParam("from_module_name", str3);
        if (StringUtilsKt.isNonNullOrEmpty(str4)) {
            eventMapBuilder.appendParam("to_app", str4);
        }
        if (StringUtilsKt.isNonNullOrEmpty(str5)) {
            eventMapBuilder.appendParam("window_type", str5);
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                str6 = ProfileManager.VERSION;
            } else {
                str6 = "0";
            }
            eventMapBuilder.appendParam("if_consumable", str6);
        }
    }
}
