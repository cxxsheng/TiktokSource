package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677960Qbn {
    public static final void LIZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId == null || creationId.length() == 0) {
            videoPublishEditModel.getEditContextModel().setCreationId(UUID.randomUUID().toString());
            CreativeMonitorExperiment.LJII("check_creation_id", new ALambdaS98S1200000_16(videoPublishEditModel, videoPublishEditModel, "ImageGroupCompileTask", 7));
        }
    }
}
