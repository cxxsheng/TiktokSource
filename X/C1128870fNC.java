package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fNC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128870fNC {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ(String str) {
        HashMap map = new HashMap();
        map.put("is_new", "2");
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            try {
                map.putAll(C2122708De.LIZ(GsonUtil.fromJson(str, JsonObject.class)));
                return map;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.all7.all10", "gcomex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }

    public static void LIZJ(String pageName, String bubbleText, String guideType) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", pageName);
        eventMapBuilderNewBuilder.appendParam("bubble_text", bubbleText);
        eventMapBuilderNewBuilder.appendParam("guide_type", guideType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("icon_guide_bubble_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "mobBubbleClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String pageName, String bubbleText, String guideType) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", pageName);
        eventMapBuilderNewBuilder.appendParam("bubble_text", bubbleText);
        eventMapBuilderNewBuilder.appendParam("guide_type", guideType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("icon_guide_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "mobBubbleShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, int i2, int i3, String pageName, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", pageName);
        eventMapBuilderNewBuilder.appendParam("ext_text", str);
        eventMapBuilderNewBuilder.appendParam("is_extend", i);
        if (zIsLogin) {
            str3 = "LI";
        } else {
            str3 = "NLI";
        }
        eventMapBuilderNewBuilder.appendParam("user_type", str3);
        eventMapBuilderNewBuilder.appendParam("if_effective", i2);
        eventMapBuilderNewBuilder.appendParam("tip_type", i3);
        eventMapBuilderNewBuilder.appendParam(LIZ(str2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_merge_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "mobAllowancePendantClick", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;I)V", "0");
    }
}
