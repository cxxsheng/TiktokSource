package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172860gW9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("state", i);
        eventMapBuilderNewBuilder.appendParamIfNotNull("msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vos_asr_state", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.vos.constant.ECVoiceSearchEvent", "com.ss.android.ugc.aweme.search.vos.constant.ECVoiceSearchEvent", "onVosAsrState", "(ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(String scene, String reason) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_voice_search_report", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.vos.constant.ECVoiceSearchEvent", "com.ss.android.ugc.aweme.search.vos.constant.ECVoiceSearchEvent", "report", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String str, String enterFrom, String str2, String voiceButtonPosition, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(voiceButtonPosition, "voiceButtonPosition");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("btm", str);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("voice_button_position", voiceButtonPosition);
        eventMapBuilder.appendParam("allow_voice", z ? 1 : 0);
        eventMapBuilder.appendParamIfNotEmpty("enter_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("window_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.vos.constant.ECVoiceSearchEvent", "com.ss.android.ugc.aweme.search.vos.constant.ECVoiceSearchEvent", "onWindowClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
