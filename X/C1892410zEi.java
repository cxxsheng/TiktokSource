package X;

import com.bytedance.lighten.core.ScaleType;
import com.facebook.drawee.drawable.ScalingUtils;

/* renamed from: X.0zEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892410zEi {
    public static final ScalingUtils.ScaleType LIZ = ScalingUtils.ScaleType.CENTER_CROP;

    public static ScalingUtils.ScaleType LIZ(ScaleType scaleType) {
        ScalingUtils.ScaleType scaleType2 = LIZ;
        switch (C1206570hOW.LIZ[scaleType.ordinal()]) {
            case 1:
                return ScalingUtils.ScaleType.FIT_XY;
            case 2:
                return ScalingUtils.ScaleType.FIT_START;
            case 3:
                return ScalingUtils.ScaleType.FIT_END;
            case 4:
                return ScalingUtils.ScaleType.FIT_CENTER;
            case 5:
                return ScalingUtils.ScaleType.CENTER;
            case 6:
                return ScalingUtils.ScaleType.CENTER_CROP;
            case 7:
                return ScalingUtils.ScaleType.CENTER_INSIDE;
            case 8:
                return ScalingUtils.ScaleType.FOCUS_CROP;
            default:
                return scaleType2;
        }
    }
}
