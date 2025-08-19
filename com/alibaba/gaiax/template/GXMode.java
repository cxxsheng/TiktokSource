package com.alibaba.gaiax.template;

import android.graphics.Matrix;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GXMode {
    public static final Companion Companion = new Companion();
    public final String mode;
    public final String modeType;

    public static final class Companion {
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getModeType() {
        return this.modeType;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final ImageView.ScaleType getScaleType() {
        String str = this.mode;
        switch (str.hashCode()) {
            case -1687059567:
                if (str.equals("top right")) {
                    return ImageView.ScaleType.MATRIX;
                }
                break;
            case -1383228885:
                if (str.equals("bottom")) {
                    return ImageView.ScaleType.MATRIX;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    return ImageView.ScaleType.CENTER;
                }
                break;
            case -1362001767:
                if (str.equals("aspectFit")) {
                    return ImageView.ScaleType.FIT_CENTER;
                }
                break;
            case -1024435214:
                if (str.equals("top left")) {
                    return ImageView.ScaleType.MATRIX;
                }
                break;
            case -797304696:
                if (str.equals("scaleToFill")) {
                    return ImageView.ScaleType.FIT_XY;
                }
                break;
            case -667379492:
                if (str.equals("bottom left")) {
                    return ImageView.ScaleType.MATRIX;
                }
                break;
            case 115029:
                if (str.equals("top")) {
                    return ImageView.ScaleType.MATRIX;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    return ImageView.ScaleType.MATRIX;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    return ImageView.ScaleType.MATRIX;
                }
                break;
            case 727618043:
                if (str.equals("aspectFill")) {
                    return ImageView.ScaleType.CENTER_CROP;
                }
                break;
            case 791733223:
                if (str.equals("bottom right")) {
                    return ImageView.ScaleType.MATRIX;
                }
                break;
        }
        return ImageView.ScaleType.FIT_XY;
    }

    public GXMode(String modeType, String mode) {
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.modeType = modeType;
        this.mode = mode;
    }

    private final Matrix getCropMatrixTopLeft(int i, int i2, int i3, int i4) {
        Matrix matrix = new Matrix();
        matrix.postTranslate(0.0f, 0.0f);
        return matrix;
    }

    private final Matrix getCropLeftMatrix(int i, int i2, int i3, int i4) {
        float f;
        Matrix matrix = new Matrix();
        if (i2 > i4) {
            float f2 = 2;
            f = (i4 / f2) - (i2 / f2);
        } else {
            float f3 = 2;
            f = (i2 / f3) - (i4 / f3);
        }
        matrix.postTranslate(0.0f, f);
        return matrix;
    }

    private final Matrix getCropMatrixBottomLeft(int i, int i2, int i3, int i4) {
        float f;
        Matrix matrix = new Matrix();
        if (i2 > i4) {
            f = i4 - i2;
        } else {
            f = i2 - i4;
        }
        matrix.postTranslate(0.0f, f);
        return matrix;
    }

    private final Matrix getCropMatrixBottomRight(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        Matrix matrix = new Matrix();
        if (i > i3) {
            f = i - i3;
        } else {
            f = i3 - i;
        }
        if (i2 > i4) {
            f2 = i4 - i2;
        } else {
            f2 = i2 - i4;
        }
        matrix.postTranslate(f, f2);
        return matrix;
    }

    private final Matrix getCropMatrixTop(int i, int i2, int i3, int i4) {
        float f;
        Matrix matrix = new Matrix();
        if (i > i3) {
            float f2 = 2;
            f = (i / f2) - (i3 / f2);
        } else {
            float f3 = 2;
            f = (i3 / f3) - (i / f3);
        }
        matrix.postTranslate(f, 0.0f);
        return matrix;
    }

    private final Matrix getCropMatrixTopRight(int i, int i2, int i3, int i4) {
        float f;
        Matrix matrix = new Matrix();
        if (i > i3) {
            f = i - i3;
        } else {
            f = i3 - i;
        }
        matrix.postTranslate(f, 0.0f);
        return matrix;
    }

    private final Matrix getCropMatrixBottom(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        Matrix matrix = new Matrix();
        if (i > i3) {
            float f3 = 2;
            f = (i / f3) - (i3 / f3);
        } else {
            float f4 = 2;
            f = (i3 / f4) - (i / f4);
        }
        if (i2 > i4) {
            f2 = i4 - i2;
        } else {
            f2 = i2 - i4;
        }
        matrix.postTranslate(f, f2);
        return matrix;
    }

    private final Matrix getCropMatrixRight(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        Matrix matrix = new Matrix();
        if (i > i3) {
            f = i - i3;
        } else {
            f = i3 - i;
        }
        if (i2 > i4) {
            float f3 = 2;
            f2 = (i4 / f3) - (i2 / f3);
        } else {
            float f4 = 2;
            f2 = (i2 / f4) - (i4 / f4);
        }
        matrix.postTranslate(f, f2);
        return matrix;
    }

    private final Matrix getScaleMatrixBottom(int i, int i2, int i3, int i4) {
        float fMin;
        float f;
        float f2;
        Matrix matrix = new Matrix();
        float f3 = i;
        float f4 = i4;
        float f5 = i2;
        float f6 = i3;
        if (f3 * f4 >= f5 * f6) {
            fMin = Math.min(f6 / f3, f4 / f5);
            f2 = f4 - (f5 * fMin);
            f = 0.0f;
        } else {
            fMin = f4 / f5;
            f = 0.5f * (f6 - (f3 * fMin));
            f2 = f4 - (f5 * fMin);
        }
        matrix.setScale(fMin, fMin);
        matrix.postTranslate(f, f2);
        return matrix;
    }

    private final Matrix getScaleMatrixLeft(int i, int i2, int i3, int i4) {
        float fMin;
        float f;
        Matrix matrix = new Matrix();
        float f2 = i;
        float f3 = i4;
        float f4 = i2;
        float f5 = i3;
        if (f2 * f3 >= f4 * f5) {
            fMin = Math.min(f5 / f2, f3 / f4);
            f = (f3 - (f4 * fMin)) * 0.5f;
        } else {
            fMin = f3 / f4;
            f = 0.0f;
        }
        matrix.setScale(fMin, fMin);
        matrix.postTranslate(0.0f, f);
        return matrix;
    }

    private final Matrix getScaleMatrixRight(int i, int i2, int i3, int i4) {
        float fMin;
        float f;
        float f2;
        Matrix matrix = new Matrix();
        float f3 = i;
        float f4 = i4;
        float f5 = i2;
        float f6 = i3;
        if (f3 * f4 >= f5 * f6) {
            fMin = Math.min(f6 / f3, f4 / f5);
            f = f6 - (f3 * fMin);
            f2 = (f4 - (f5 * fMin)) * 0.5f;
        } else {
            fMin = f4 / f5;
            f = f6 - (f3 * fMin);
            f2 = 0.0f;
        }
        matrix.setScale(fMin, fMin);
        matrix.postTranslate(f, f2);
        return matrix;
    }

    private final Matrix getScaleMatrixTop(int i, int i2, int i3, int i4) {
        float fMin;
        float f;
        Matrix matrix = new Matrix();
        float f2 = i;
        float f3 = i4;
        float f4 = i2;
        float f5 = i3;
        if (f2 * f3 >= f4 * f5) {
            fMin = Math.min(f5 / f2, f3 / f4);
            f = 0.0f;
        } else {
            fMin = f3 / f4;
            f = (f5 - (f2 * fMin)) * 0.5f;
        }
        matrix.setScale(fMin, fMin);
        matrix.postTranslate(f, 0.0f);
        return matrix;
    }

    public final Matrix getMatrix(int i, int i2, int i3, int i4) {
        String str = this.modeType;
        int iHashCode = str.hashCode();
        if (iHashCode != 3062416) {
            if (iHashCode == 109250890 && str.equals("scale")) {
                return getScaleMatrix(i3, i4, i, i2);
            }
            return null;
        }
        if (str.equals("crop")) {
            return getCropMatrix(i3, i4, i, i2);
        }
        return null;
    }

    private final Matrix getScaleMatrix(int i, int i2, int i3, int i4) {
        String str = this.mode;
        switch (str.hashCode()) {
            case -1383228885:
                if (!str.equals("bottom")) {
                    return null;
                }
                return getScaleMatrixBottom(i, i2, i3, i4);
            case 115029:
                if (!str.equals("top")) {
                    return null;
                }
                return getScaleMatrixTop(i, i2, i3, i4);
            case 3317767:
                if (!str.equals("left")) {
                    return null;
                }
                return getScaleMatrixLeft(i, i2, i3, i4);
            case 108511772:
                if (!str.equals("right")) {
                    return null;
                }
                return getScaleMatrixRight(i, i2, i3, i4);
            default:
                return null;
        }
    }

    private final Matrix getCropMatrix(int i, int i2, int i3, int i4) {
        String str = this.mode;
        switch (str.hashCode()) {
            case -1687059567:
                if (!str.equals("top right")) {
                    return null;
                }
                return getCropMatrixTopRight(i, i2, i3, i4);
            case -1383228885:
                if (!str.equals("bottom")) {
                    return null;
                }
                return getCropMatrixBottom(i, i2, i3, i4);
            case -1024435214:
                if (!str.equals("top left")) {
                    return null;
                }
                return getCropMatrixTopLeft(i, i2, i3, i4);
            case -667379492:
                if (!str.equals("bottom left")) {
                    return null;
                }
                return getCropMatrixBottomLeft(i, i2, i3, i4);
            case 115029:
                if (!str.equals("top")) {
                    return null;
                }
                return getCropMatrixTop(i, i2, i3, i4);
            case 3317767:
                if (!str.equals("left")) {
                    return null;
                }
                return getCropLeftMatrix(i, i2, i3, i4);
            case 108511772:
                if (!str.equals("right")) {
                    return null;
                }
                return getCropMatrixRight(i, i2, i3, i4);
            case 791733223:
                if (!str.equals("bottom right")) {
                    return null;
                }
                return getCropMatrixBottomRight(i, i2, i3, i4);
            default:
                return null;
        }
    }
}
