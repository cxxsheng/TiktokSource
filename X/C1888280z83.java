package X;

import android.graphics.Matrix;
import com.facebook.common.internal.ImmutableList;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.IOException;

/* renamed from: X.0z83, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888280z83 {
    public static final ImmutableList<Integer> INVERTED_EXIF_ORIENTATIONS = ImmutableList.of((Object[]) new Integer[]{2, 7, 4, 5});

    public static boolean isExifOrientationAllowed(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static int roundNumerator(float f, float f2) {
        return (int) (f2 + (f * 8.0f));
    }

    public static int calculateDownsampleNumerator(int i) {
        return Math.max(1, 8 / i);
    }

    public static boolean isRotationAngleAllowed(int i) {
        if (i >= 0 && i <= 270 && i % 90 == 0) {
            return true;
        }
        return false;
    }

    public static int getForceRotatedInvertedExifOrientation(RotationOptions rotationOptions, EncodedImage encodedImage) throws IOException {
        int forcedAngle;
        int exifOrientation = encodedImage.getExifOrientation();
        ImmutableList<Integer> immutableList = INVERTED_EXIF_ORIENTATIONS;
        int iIndexOf = immutableList.indexOf(Integer.valueOf(exifOrientation));
        if (iIndexOf >= 0) {
            if (!rotationOptions.useImageMetadata()) {
                forcedAngle = rotationOptions.getForcedAngle();
            } else {
                forcedAngle = 0;
            }
            return immutableList.get((iIndexOf + (forcedAngle / 90)) % immutableList.size()).intValue();
        }
        throw new IllegalArgumentException("Only accepts inverted exif orientations");
    }

    public static int getRotationAngle(RotationOptions rotationOptions, EncodedImage encodedImage) throws IOException {
        int rotationAngle = 0;
        if (!rotationOptions.rotationEnabled()) {
            return 0;
        }
        int rotationAngle2 = encodedImage.getRotationAngle();
        if (rotationAngle2 == 90 || rotationAngle2 == 180 || rotationAngle2 == 270) {
            rotationAngle = encodedImage.getRotationAngle();
        }
        if (rotationOptions.useImageMetadata()) {
            return rotationAngle;
        }
        return (rotationAngle + rotationOptions.getForcedAngle()) % 360;
    }

    public static Matrix getTransformationMatrix(EncodedImage encodedImage, RotationOptions rotationOptions) {
        if (INVERTED_EXIF_ORIENTATIONS.contains(Integer.valueOf(encodedImage.getExifOrientation()))) {
            int forceRotatedInvertedExifOrientation = getForceRotatedInvertedExifOrientation(rotationOptions, encodedImage);
            Matrix matrix = new Matrix();
            if (forceRotatedInvertedExifOrientation != 2) {
                if (forceRotatedInvertedExifOrientation != 7) {
                    if (forceRotatedInvertedExifOrientation != 4) {
                        if (forceRotatedInvertedExifOrientation == 5) {
                            matrix.setRotate(90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            return matrix;
                        }
                    } else {
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        return matrix;
                    }
                } else {
                    matrix.setRotate(-90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    return matrix;
                }
            } else {
                matrix.setScale(-1.0f, 1.0f);
                return matrix;
            }
        } else {
            int rotationAngle = getRotationAngle(rotationOptions, encodedImage);
            if (rotationAngle != 0) {
                Matrix matrix2 = new Matrix();
                matrix2.setRotate(rotationAngle);
                return matrix2;
            }
        }
        return null;
    }

    public static float determineResizeRatio(ResizeOptions resizeOptions, int i, int i2) {
        if (resizeOptions == null) {
            return 1.0f;
        }
        float f = i;
        float f2 = i2;
        float fMax = Math.max(resizeOptions.width / f, resizeOptions.height / f2);
        float f3 = f * fMax;
        float f4 = resizeOptions.maxBitmapSize;
        if (f3 > f4) {
            fMax = f4 / f;
        }
        if (f2 * fMax > f4) {
            return f4 / f2;
        }
        return fMax;
    }

    public static int getSoftwareNumerator(RotationOptions rotationOptions, ResizeOptions resizeOptions, EncodedImage encodedImage, boolean z) throws IOException {
        int forceRotatedInvertedExifOrientation;
        int height;
        int width;
        if (!z || resizeOptions == null) {
            return 8;
        }
        int rotationAngle = getRotationAngle(rotationOptions, encodedImage);
        if (INVERTED_EXIF_ORIENTATIONS.contains(Integer.valueOf(encodedImage.getExifOrientation()))) {
            forceRotatedInvertedExifOrientation = getForceRotatedInvertedExifOrientation(rotationOptions, encodedImage);
        } else {
            forceRotatedInvertedExifOrientation = 0;
        }
        if (rotationAngle != 90 && rotationAngle != 270 && forceRotatedInvertedExifOrientation != 5 && forceRotatedInvertedExifOrientation != 7) {
            height = encodedImage.getWidth();
            width = encodedImage.getHeight();
        } else {
            height = encodedImage.getHeight();
            width = encodedImage.getWidth();
        }
        int iRoundNumerator = roundNumerator(determineResizeRatio(resizeOptions, height, width), resizeOptions.roundUpFraction);
        if (iRoundNumerator > 8) {
            return 8;
        }
        if (iRoundNumerator < 1) {
            return 1;
        }
        return iRoundNumerator;
    }
}
