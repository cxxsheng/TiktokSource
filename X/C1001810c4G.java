package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.HalfDismissAnimType;
import com.bytedance.locallife.aweme.groupon.struct.AnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;

/* renamed from: X.0c4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001810c4G {
    public static final HalfDismissAnimType LIZ(CloseAnimationConfig closeAnimationConfig) {
        AnimationConfig animationConfig;
        Integer numValueOf;
        if (closeAnimationConfig != null && (animationConfig = closeAnimationConfig.getAnimationConfig()) != null && (numValueOf = Integer.valueOf(animationConfig.getContainerAnimType())) != null) {
            if (numValueOf.intValue() == 1) {
                return HalfDismissAnimType.TO_ENTRANCE;
            }
            if (numValueOf.intValue() == 2) {
                return HalfDismissAnimType.TO_ENTRANCE_WITH_MASK;
            }
        }
        return HalfDismissAnimType.NORMAL;
    }
}
