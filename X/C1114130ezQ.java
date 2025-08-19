package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114130ezQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String key, String scene) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("key", key);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("intelligent_popup_compensate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupEventHelper", "com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupEventHelper", "mobIntelligentPopupCompensate", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String key, String scene) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("key", key);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("intelligent_popup_trigger", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupEventHelper", "com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupEventHelper", "mobIntelligentPopupTrigger", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String key, String type, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("key", key);
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("should_show", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("intelligent_popup_rule_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupEventHelper", "com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupEventHelper", "mobIntelligentPopupRuleCheck", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
