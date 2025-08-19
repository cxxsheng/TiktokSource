package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CR9, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CR9 {
    public Drawable LIZ;
    public Drawable LIZIZ;
    public ScalingUtils.ScaleType LIZJ;
    public ScalingUtils.ScaleType LIZLLL;
    public float LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public C1CR9() {
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_INSIDE;
        Intrinsics.checkExpressionValueIsNotNull(scaleType, "ScalingUtils.ScaleType.CENTER_INSIDE");
        this.LIZJ = scaleType;
        this.LIZLLL = scaleType;
        this.LJI = true;
        this.LJII = true;
        this.LJIIIIZZ = true;
        this.LJIIIZ = true;
    }

    public static RoundingParams LIZ(SimpleDraweeView simpleDraweeView) {
        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
        Intrinsics.checkExpressionValueIsNotNull(hierarchy, "hierarchy");
        RoundingParams roundingParams = hierarchy.getRoundingParams();
        if (roundingParams == null) {
            RoundingParams roundingParams2 = new RoundingParams();
            GenericDraweeHierarchy hierarchy2 = simpleDraweeView.getHierarchy();
            Intrinsics.checkExpressionValueIsNotNull(hierarchy2, "hierarchy");
            hierarchy2.setRoundingParams(roundingParams2);
            return roundingParams2;
        }
        return roundingParams;
    }

    public final void LIZJ(SimpleDraweeView simpleDraweeView) {
        float f;
        float f2;
        float f3;
        Drawable drawable = this.LIZ;
        if (drawable != null) {
            simpleDraweeView.getHierarchy().setPlaceholderImage(drawable, this.LIZJ);
        }
        if (this.LIZIZ != null) {
            simpleDraweeView.getHierarchy().setFailureImage(this.LIZIZ, this.LIZLLL);
        }
        if (this.LJFF) {
            float f4 = 0.0f;
            if (this.LJI) {
                f = this.LJ;
            } else {
                f = 0.0f;
            }
            if (this.LJII) {
                f2 = this.LJ;
            } else {
                f2 = 0.0f;
            }
            if (this.LJIIIIZZ) {
                f3 = this.LJ;
            } else {
                f3 = 0.0f;
            }
            if (this.LJIIIZ) {
                f4 = this.LJ;
            }
            LIZ(simpleDraweeView).setCornersRadii(f, f2, f4, f3);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static ScalingUtils.ScaleType LIZIZ(String str) {
        switch (str.hashCode()) {
            case -1928367066:
                if (str.equals("fitBottomStart")) {
                    ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_BOTTOM_START;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType, "ScalingUtils.ScaleType.FIT_BOTTOM_START");
                    return scaleType;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    ScalingUtils.ScaleType scaleType2 = ScalingUtils.ScaleType.CENTER;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType2, "ScalingUtils.ScaleType.CENTER");
                    return scaleType2;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    ScalingUtils.ScaleType scaleType3 = ScalingUtils.ScaleType.FIT_END;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType3, "ScalingUtils.ScaleType.FIT_END");
                    return scaleType3;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    ScalingUtils.ScaleType scaleType4 = ScalingUtils.ScaleType.FIT_START;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType4, "ScalingUtils.ScaleType.FIT_START");
                    return scaleType4;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    ScalingUtils.ScaleType scaleType5 = ScalingUtils.ScaleType.CENTER_INSIDE;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType5, "ScalingUtils.ScaleType.CENTER_INSIDE");
                    return scaleType5;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    ScalingUtils.ScaleType scaleType6 = ScalingUtils.ScaleType.FIT_XY;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType6, "ScalingUtils.ScaleType.FIT_XY");
                    return scaleType6;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    ScalingUtils.ScaleType scaleType7 = ScalingUtils.ScaleType.FIT_CENTER;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType7, "ScalingUtils.ScaleType.FIT_CENTER");
                    return scaleType7;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    ScalingUtils.ScaleType scaleType8 = ScalingUtils.ScaleType.CENTER_CROP;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType8, "ScalingUtils.ScaleType.CENTER_CROP");
                    return scaleType8;
                }
                break;
            case 1628133256:
                if (str.equals("focusCrop")) {
                    ScalingUtils.ScaleType scaleType9 = ScalingUtils.ScaleType.FOCUS_CROP;
                    Intrinsics.checkExpressionValueIsNotNull(scaleType9, "ScalingUtils.ScaleType.FOCUS_CROP");
                    return scaleType9;
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fresco unsupported scale attr ");
        sb.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
    
        if (r1.equals("roundTopEnd") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00aa, code lost:
    
        if (r1.equals("roundBottomEnd") != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e6, code lost:
    
        if (r1.equals("roundTopLeft") != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014b, code lost:
    
        if (r1.equals("roundTopRight") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014d, code lost:
    
        r7.LJFF = true;
        r0 = r9.LIZ;
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "params.value");
        r7.LJII = java.lang.Boolean.parseBoolean(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0161, code lost:
    
        if (r1.equals("roundTopStart") != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0163, code lost:
    
        r7.LJFF = true;
        r0 = r9.LIZ;
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "params.value");
        r7.LJI = java.lang.Boolean.parseBoolean(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0170, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018a, code lost:
    
        if (r1.equals("roundBottomRight") != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018c, code lost:
    
        r7.LJFF = true;
        r0 = r9.LIZ;
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "params.value");
        r7.LJIIIZ = java.lang.Boolean.parseBoolean(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0199, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a0, code lost:
    
        if (r1.equals("roundBottomStart") != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ec, code lost:
    
        if (r1.equals("roundBottomLeft") != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ee, code lost:
    
        r7.LJFF = true;
        r0 = r9.LIZ;
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, "params.value");
        r7.LJIIIIZZ = java.lang.Boolean.parseBoolean(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01fb, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r8, X.C2234351CQk r9, com.facebook.drawee.view.SimpleDraweeView r10) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CR9.LIZLLL(java.lang.String, X.1CQk, com.facebook.drawee.view.SimpleDraweeView):void");
    }
}
