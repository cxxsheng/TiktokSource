package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048140dGz {
    @JvmStatic
    public static final void LIZ(String errorType, String str) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        if (SettingsManager.getInstance().getIntValue("comment_abnormal_monitor", 1) == 1) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, errorType);
            eventMapBuilderNewBuilder.appendParamIfNotNull("error_msg", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("track_abnormal_case", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentAbnormalTrackMob", "com.ss.android.ugc.aweme.comment.statistics.CommentAbnormalTrackMob", "reportAbnormal", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }
}
