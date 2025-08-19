package X;

import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.15il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20639215il {
    public static void LIZ(boolean z) {
        if (C197400if.LIZIZ && System.currentTimeMillis() % C197400if.LIZ == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "inner_push_show_detail");
            eventMapBuilderNewBuilder.appendParam("show_detail", Boolean.valueOf(z));
            eventMapBuilderNewBuilder.appendParam("push_time", Math.max(r1.getNetwork().getServerTime(), PlatformAbility.LIZIZ.getSpecAct().getServerTime()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_privacy_settings_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.NotificationManager", "com.ss.android.ugc.aweme.im.NotificationManager$Companion", "reportPrivacySettingCheck", "(Z)V", "0");
        }
    }
}
