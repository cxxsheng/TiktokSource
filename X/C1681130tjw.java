package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681130tjw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Boolean bool, Boolean bool2, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        Boolean bool3 = Boolean.TRUE;
        eventMapBuilderNewBuilder.appendParam("with_text", Intrinsics.areEqual(bool, bool3) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("with_video", Intrinsics.areEqual(bool2, bool3) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wenda_ask_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "mobAskCancel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "0");
    }

    public static void LIZJ(Integer num, Integer num2, Integer num3, Integer num4, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "wenda_detail");
        eventMapBuilderNewBuilder.appendParam("load_result", num);
        eventMapBuilderNewBuilder.appendParam("status_code", num2);
        eventMapBuilderNewBuilder.appendParam("error_code", num3);
        eventMapBuilderNewBuilder.appendParam("is_empty", num4);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_qa_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "mobLoadResult", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(Integer num, String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        eventMapBuilderNewBuilder.appendParam("wenda_id", str3);
        eventMapBuilderNewBuilder.appendParam("wenda_type", num);
        eventMapBuilderNewBuilder.appendParam("previous_page", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wenda_ask_succeed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "mobAskSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
