package X;

import com.facebook.drawee.drawable.ScalingUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CR7, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CR7 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final ScalingUtils.ScaleType LIZ(String str) {
        switch (str.hashCode()) {
            case -1928367066:
                if (str.equals("fitBottomStart")) {
                    ScalingUtils.ScaleType FIT_BOTTOM_START = ScalingUtils.ScaleType.FIT_BOTTOM_START;
                    Intrinsics.checkNotNullExpressionValue(FIT_BOTTOM_START, "FIT_BOTTOM_START");
                    return FIT_BOTTOM_START;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    ScalingUtils.ScaleType CENTER = ScalingUtils.ScaleType.CENTER;
                    Intrinsics.checkNotNullExpressionValue(CENTER, "CENTER");
                    return CENTER;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    ScalingUtils.ScaleType FIT_END = ScalingUtils.ScaleType.FIT_END;
                    Intrinsics.checkNotNullExpressionValue(FIT_END, "FIT_END");
                    return FIT_END;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    ScalingUtils.ScaleType FIT_START = ScalingUtils.ScaleType.FIT_START;
                    Intrinsics.checkNotNullExpressionValue(FIT_START, "FIT_START");
                    return FIT_START;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    ScalingUtils.ScaleType CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_INSIDE;
                    Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_INSIDE");
                    return CENTER_INSIDE;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    ScalingUtils.ScaleType FIT_XY = ScalingUtils.ScaleType.FIT_XY;
                    Intrinsics.checkNotNullExpressionValue(FIT_XY, "FIT_XY");
                    return FIT_XY;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    ScalingUtils.ScaleType FIT_CENTER = ScalingUtils.ScaleType.FIT_CENTER;
                    Intrinsics.checkNotNullExpressionValue(FIT_CENTER, "FIT_CENTER");
                    return FIT_CENTER;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    ScalingUtils.ScaleType CENTER_CROP = ScalingUtils.ScaleType.CENTER_CROP;
                    Intrinsics.checkNotNullExpressionValue(CENTER_CROP, "CENTER_CROP");
                    return CENTER_CROP;
                }
                break;
            case 1628133256:
                if (str.equals("focusCrop")) {
                    ScalingUtils.ScaleType FOCUS_CROP = ScalingUtils.ScaleType.FOCUS_CROP;
                    Intrinsics.checkNotNullExpressionValue(FOCUS_CROP, "FOCUS_CROP");
                    return FOCUS_CROP;
                }
                break;
        }
        ScalingUtils.ScaleType FIT_CENTER2 = ScalingUtils.ScaleType.FIT_CENTER;
        Intrinsics.checkNotNullExpressionValue(FIT_CENTER2, "FIT_CENTER");
        return FIT_CENTER2;
    }
}
