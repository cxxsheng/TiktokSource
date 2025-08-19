package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428310Gk6 {
    public static final VideoPublishEditModel LIZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        try {
            VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(videoPublishEditModel);
            Intrinsics.checkNotNullExpressionValue(videoPublishEditModelMakeCopy, "makeCopy(...)");
            return videoPublishEditModelMakeCopy;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch5.ima5.vid6", "copob", "java/lang/Exception", ProfileManager.VERSION);
            return videoPublishEditModel;
        }
    }
}
