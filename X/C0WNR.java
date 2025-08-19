package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0WNR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WNR {
    public static void LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mobile_model", Build.MODEL);
        eventMapBuilderNewBuilder.appendParam("mobile_brand", Build.BRAND);
        eventMapBuilderNewBuilder.appendParam("android_version", Build.VERSION.RELEASE);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("system_camera_stickers", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.utils.MobEnterRecordUtils", "com.ss.android.ugc.aweme.base.utils.MobEnterRecordUtils", "eventTrack", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
