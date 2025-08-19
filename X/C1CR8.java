package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.ReverseRemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CR8, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CR8 {
    public Drawable LIZ;
    public ScalingUtils.ScaleType LIZIZ;
    public ScalingUtils.ScaleType LIZJ;
    public Drawable LIZLLL;
    public float LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public C1CR8() {
        ScalingUtils.ScaleType CENTER_INSIDE = ScalingUtils.ScaleType.CENTER_INSIDE;
        Intrinsics.checkNotNullExpressionValue(CENTER_INSIDE, "CENTER_INSIDE");
        this.LIZIZ = CENTER_INSIDE;
        this.LIZJ = CENTER_INSIDE;
        this.LJI = true;
        this.LJII = true;
        this.LJIIIIZZ = true;
        this.LJIIIZ = true;
    }

    public static RoundingParams LIZ(SimpleDraweeView simpleDraweeView) {
        RoundingParams roundingParams = simpleDraweeView.getHierarchy().getRoundingParams();
        if (roundingParams == null) {
            RoundingParams roundingParams2 = new RoundingParams();
            simpleDraweeView.getHierarchy().setRoundingParams(roundingParams2);
            return roundingParams2;
        }
        return roundingParams;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static ScalingUtils.ScaleType LIZIZ(String str) {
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LIZJ(String key, C2234351CQk value, ReverseRemoteImageView view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Context context = view.getContext();
        String strLJFF = C2234381CQn.LJFF(key);
        switch (strLJFF.hashCode()) {
            case -2024905967:
                if (strLJFF.equals("roundingBorderPadding")) {
                    RoundingParams roundingParamsLIZ = LIZ(view);
                    Intrinsics.checkNotNull(context);
                    roundingParamsLIZ.setPadding(C2234381CQn.LIZJ(context, value));
                    break;
                }
                break;
            case -1571314776:
                if (strLJFF.equals("placeholderImage")) {
                    Intrinsics.checkNotNull(context);
                    this.LIZ = C2234381CQn.LIZLLL(context, value);
                    break;
                }
                break;
            case -828257865:
                if (strLJFF.equals("actualImageScaleType")) {
                    GenericDraweeHierarchy hierarchy = view.getHierarchy();
                    String value2 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value2, "value");
                    hierarchy.setActualImageScaleType(LIZIZ(value2));
                    break;
                }
                break;
            case -574205305:
                if (strLJFF.equals("roundWithOverlayColor")) {
                    RoundingParams roundingParamsLIZ2 = LIZ(view);
                    Intrinsics.checkNotNull(context);
                    roundingParamsLIZ2.setOverlayColor(C2234381CQn.LIZIZ(context, value));
                    break;
                }
                break;
            case -548532620:
                if (!strLJFF.equals("roundTopEnd")) {
                }
                this.LJFF = true;
                this.LJII = Boolean.parseBoolean(value.LIZ);
                break;
            case -210833935:
                if (strLJFF.equals("failureImage")) {
                    Intrinsics.checkNotNull(context);
                    this.LIZLLL = C2234381CQn.LIZLLL(context, value);
                    break;
                }
                break;
            case -208400190:
                if (!strLJFF.equals("roundBottomEnd")) {
                }
                this.LJFF = true;
                this.LJIIIZ = Boolean.parseBoolean(value.LIZ);
                break;
            case -197243856:
                if (strLJFF.equals("fadeDuration")) {
                    GenericDraweeHierarchy hierarchy2 = view.getHierarchy();
                    String value3 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value3, "value");
                    hierarchy2.setFadeDuration(Integer.parseInt(value3));
                    break;
                }
                break;
            case 112371891:
                if (strLJFF.equals("failureImageScaleType")) {
                    String value4 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value4, "value");
                    this.LIZJ = LIZIZ(value4);
                    break;
                }
                break;
            case 175558030:
                if (!strLJFF.equals("roundTopLeft")) {
                }
                this.LJFF = true;
                this.LJI = Boolean.parseBoolean(value.LIZ);
                break;
            case 265397995:
                if (strLJFF.equals("overlayImage")) {
                    GenericDraweeHierarchy hierarchy3 = view.getHierarchy();
                    Intrinsics.checkNotNull(context);
                    hierarchy3.setOverlayImage(C2234381CQn.LIZLLL(context, value));
                    break;
                }
                break;
            case 387575632:
                if (strLJFF.equals("roundAsCircle")) {
                    LIZ(view).setRoundAsCircle(C2234381CQn.LIZ(value));
                    break;
                }
                break;
            case 694764180:
                if (strLJFF.equals("roundedCornerRadius")) {
                    Intrinsics.checkNotNull(context);
                    this.LJ = C2234381CQn.LIZJ(context, value);
                    LIZ(view).setCornersRadius(this.LJ);
                    break;
                }
                break;
            case 709193948:
                if (strLJFF.equals("placeholderImageScaleType")) {
                    String value5 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value5, "value");
                    this.LIZIZ = LIZIZ(value5);
                    break;
                }
                break;
            case 1152992629:
                if (!strLJFF.equals("roundTopRight")) {
                }
                this.LJFF = true;
                this.LJII = Boolean.parseBoolean(value.LIZ);
                break;
            case 1154238395:
                if (!strLJFF.equals("roundTopStart")) {
                }
                this.LJFF = true;
                this.LJI = Boolean.parseBoolean(value.LIZ);
                break;
            case 1493910427:
                if (strLJFF.equals("actualImageResource")) {
                    Intrinsics.checkNotNull(context);
                    view.setActualImageResource(C2234381CQn.LJ(context, value));
                    break;
                }
                break;
            case 1602743363:
                if (!strLJFF.equals("roundBottomRight")) {
                }
                this.LJFF = true;
                this.LJIIIZ = Boolean.parseBoolean(value.LIZ);
                break;
            case 1603989129:
                if (!strLJFF.equals("roundBottomStart")) {
                }
                this.LJFF = true;
                this.LJIIIIZZ = Boolean.parseBoolean(value.LIZ);
                break;
            case 1625491118:
                if (strLJFF.equals("viewAspectRatio")) {
                    String value6 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value6, "value");
                    view.setAspectRatio(Float.parseFloat(value6));
                    break;
                }
                break;
            case 2086868579:
                if (strLJFF.equals("roundingBorderColor")) {
                    RoundingParams roundingParamsLIZ3 = LIZ(view);
                    Intrinsics.checkNotNull(context);
                    roundingParamsLIZ3.setBorderColor(C2234381CQn.LIZIZ(context, value));
                    break;
                }
                break;
            case 2105152710:
                if (strLJFF.equals("roundingBorderWidth")) {
                    RoundingParams roundingParamsLIZ4 = LIZ(view);
                    Intrinsics.checkNotNull(context);
                    roundingParamsLIZ4.setBorderWidth(C2234381CQn.LIZJ(context, value));
                    break;
                }
                break;
            case 2129728768:
                if (!strLJFF.equals("roundBottomLeft")) {
                }
                this.LJFF = true;
                this.LJIIIIZZ = Boolean.parseBoolean(value.LIZ);
                break;
        }
    }
}
