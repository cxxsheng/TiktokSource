package X;

import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageQualityInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751880TUp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VideoPublishEditModel model, ImageQualityInfo imageQualityInfo, ImageEditBean imageEditBean) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        if (imageQualityInfo != null) {
            CreativeMonitorExperiment.LJII("image_album_quality", new ALambdaS241S0300000_18(model, imageQualityInfo, imageEditBean, 129));
        }
    }
}
