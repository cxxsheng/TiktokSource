package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20712915ue {
    public static final void LIZJ(String errorDesc, String errorCode, String errorStatus, String type) {
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorStatus, "errorStatus");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public static final void LIZIZ(String isSuccess, HashMap<String, String> jsonMob) {
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        Intrinsics.checkNotNullParameter(jsonMob, "jsonMob");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_pic_video_success", isSuccess);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) jsonMob);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tc21.util.MobUtilKt", "com.ss.android.ugc.aweme.tc21.util.MobUtilKt", "mobShareDialogShow", "(Ljava/lang/String;Ljava/util/HashMap;)V", ProfileManager.VERSION);
    }

    public static final void LIZ(String isSuccess, String target, HashMap<String, String> jsonMob) {
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(jsonMob, "jsonMob");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("target", target);
        eventMapBuilderNewBuilder.appendParam("is_pic_video_success", isSuccess);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) jsonMob);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tc21.util.MobUtilKt", "com.ss.android.ugc.aweme.tc21.util.MobUtilKt", "mobShareDialogClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", ProfileManager.VERSION);
    }
}
