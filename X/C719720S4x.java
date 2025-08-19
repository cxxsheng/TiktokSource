package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719720S4x {
    public static final boolean LIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.mVideoCanvasWidth == model.getTranscodingModel().getOutputWidth() && model.mVideoCanvasHeight == model.getTranscodingModel().getOutputHeight()) {
            return false;
        }
        return true;
    }
}
