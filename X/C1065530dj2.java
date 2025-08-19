package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.comment.experiment.AnimateOptConfig;

@ABKey("comment_image_animation_optimize_config")
/* renamed from: X.0dj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065530dj2 {
    public static final AnimateOptConfig LIZ = (AnimateOptConfig) ABManager.getInstance().getValueSafely(true, "comment_image_animation_optimize_config", 31744, AnimateOptConfig.class, new AnimateOptConfig());

    public static boolean LIZ() {
        Integer enableAimOpt;
        AnimateOptConfig animateOptConfig = LIZ;
        if (animateOptConfig != null && (enableAimOpt = animateOptConfig.getEnableAimOpt()) != null && enableAimOpt.intValue() == 1) {
            return true;
        }
        return false;
    }
}
