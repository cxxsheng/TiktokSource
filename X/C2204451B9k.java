package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204451B9k {
    public static void LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, C2204461B9l c2204461B9l) {
        final C1776260wDN c1776260wDN;
        final int i;
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        if (c2204461B9l != null && (c1776260wDN = c2204461B9l.LIZJ) != null) {
            if (c2204461B9l.LIZIZ == ScaleType.FIT_CENTER && (i = c2204461B9l.LIZLLL) != 0) {
                lightenImageRequestBuilder.transform(new ITransform(c1776260wDN, i) { // from class: X.0wCn
                    public final C1776260wDN LIZ;
                    public final int LIZIZ;

                    @Override // com.bytedance.lighten.core.listener.ITransform
                    public final String getKey() {
                        return "background_color_transform";
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1776260wDN, "cropOptions");
                        this.LIZ = c1776260wDN;
                        this.LIZIZ = i;
                    }

                    @Override // com.bytedance.lighten.core.listener.ITransform
                    public final BitmapSupplier transform(Bitmap bitmap, IBitmapFactory iBitmapFactory) {
                        int width;
                        int height;
                        C1776260wDN c1776260wDN2;
                        int i2;
                        int i3;
                        if (bitmap != null) {
                            width = bitmap.getWidth();
                            height = bitmap.getHeight();
                        } else {
                            width = 0;
                            height = 0;
                        }
                        if (width > 0 && height > 0 && (i2 = (c1776260wDN2 = this.LIZ).LIZJ) > 0 && (i3 = c1776260wDN2.LIZLLL) > 0) {
                            if (iBitmapFactory == null) {
                                return null;
                            }
                            if (bitmap != null) {
                                if (i3 * width < height * i2) {
                                    int i4 = (int) (((width * 1.0d) / height) * i3);
                                    int i5 = (i2 - i4) / 2;
                                    BitmapSupplier bitmapSupplierLIZ = iBitmapFactory.LIZ(i2, i3, bitmap.getConfig());
                                    Canvas canvas = new Canvas(bitmapSupplierLIZ.getBitmap());
                                    canvas.drawColor(this.LIZIZ);
                                    canvas.drawBitmap(bitmap, new Rect(0, 0, width, height), new Rect(i5, 0, i4 + i5, this.LIZ.LIZLLL), (Paint) null);
                                    return bitmapSupplierLIZ;
                                }
                                if (i3 * width > height * i2) {
                                    int i6 = (int) (((height * 1.0d) / width) * i2);
                                    int i7 = (i3 - i6) / 2;
                                    BitmapSupplier bitmapSupplierLIZ2 = iBitmapFactory.LIZ(i2, i3, bitmap.getConfig());
                                    Canvas canvas2 = new Canvas(bitmapSupplierLIZ2.getBitmap());
                                    canvas2.drawColor(this.LIZIZ);
                                    canvas2.drawBitmap(bitmap, new Rect(0, 0, width, height), new Rect(0, i7, this.LIZ.LIZJ, i6 + i7), (Paint) null);
                                    return bitmapSupplierLIZ2;
                                }
                                return iBitmapFactory.createBitmap(bitmap);
                            }
                        } else if (iBitmapFactory == null) {
                            return null;
                        }
                        return iBitmapFactory.createBitmap(bitmap);
                    }
                });
                lightenImageRequestBuilder.actualImageScaleType(ScaleType.FIT_XY);
            } else {
                lightenImageRequestBuilder.transform(new ITransform(c1776260wDN) { // from class: X.0wDO
                    public final C1776260wDN LIZ;
                    public final PlatformBitmapFactory LIZIZ;

                    @Override // com.bytedance.lighten.core.listener.ITransform
                    public final String getKey() {
                        return "crop_within_transform";
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1776260wDN, "cropOptions");
                        this.LIZ = c1776260wDN;
                        this.LIZIZ = ImagePipelineFactory.getInstance().getPlatformBitmapFactory();
                    }

                    @Override // com.bytedance.lighten.core.listener.ITransform
                    public final BitmapSupplier transform(Bitmap bitmap, IBitmapFactory iBitmapFactory) {
                        C1776260wDN c1776260wDN2;
                        int i2;
                        int i3;
                        Bitmap bitmap2 = bitmap;
                        PlatformBitmapFactory platformBitmapFactory = this.LIZIZ;
                        if (bitmap2 != null) {
                            int width = bitmap2.getWidth();
                            int height = bitmap2.getHeight();
                            if (width > 0 && height > 0 && (i2 = (c1776260wDN2 = this.LIZ).LJ) > 0 && (i3 = c1776260wDN2.LJFF) > 0) {
                                if ((width != i2 || height != i3) && i3 * width == i2 * height) {
                                    double d = (width * 1.0d) / i2;
                                    c1776260wDN2.LIZ = (int) (c1776260wDN2.LIZ * d);
                                    c1776260wDN2.LIZIZ = (int) (c1776260wDN2.LIZIZ * d);
                                    c1776260wDN2.LIZJ = (int) (c1776260wDN2.LIZJ * d);
                                    c1776260wDN2.LIZLLL = (int) (c1776260wDN2.LIZLLL * d);
                                }
                                int i4 = c1776260wDN2.LIZ;
                                int i5 = c1776260wDN2.LIZJ;
                                if (i4 + i5 <= width) {
                                    int i6 = c1776260wDN2.LIZIZ;
                                    int i7 = c1776260wDN2.LIZLLL;
                                    if (i6 + i7 <= height) {
                                        bitmap2 = this.LIZIZ.createBitmap(bitmap2, i4, i6, i5, i7).get();
                                    }
                                }
                            }
                        }
                        CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmap2);
                        Intrinsics.checkNotNullExpressionValue(closeableReferenceCreateBitmap, "createBitmap(...)");
                        return new C1776280wDP(closeableReferenceCreateBitmap);
                    }
                });
                lightenImageRequestBuilder.actualImageScaleType(c2204461B9l.LIZIZ);
            }
        }
    }

    public static C2204461B9l LIZIZ(int i, long j, int i2, long j2, int i3, long j3, int i4, long j4) {
        C2204461B9l c2204461B9l = new C2204461B9l();
        if (i > 0 && i2 > 0 && i3 > 0 && i4 > 0 && j >= 0 && j2 >= 0 && j3 > 0 && j4 > 0) {
            int i5 = i2 * i3;
            int i6 = i4 * i;
            if (i5 < i6) {
                int i7 = (int) (i2 * ((i3 * 1.0d) / i));
                long j5 = i7;
                if (j4 >= j5) {
                    c2204461B9l.LIZ(ScaleType.FIT_CENTER);
                    c2204461B9l.LIZJ = new C1776260wDN(0, 0, i, i2, i3, i4);
                    c2204461B9l.LIZ = 4;
                } else {
                    long j6 = (j5 - j4) / 2;
                    long j7 = j2 - j6;
                    long j8 = j2 + j4 + j6;
                    if (j7 >= 0) {
                        if (j8 <= i4) {
                            c2204461B9l.LIZJ = new C1776260wDN(0, (int) j7, i3, i7, i3, i4);
                            c2204461B9l.LIZ(ScaleType.FIT_XY);
                            c2204461B9l.LIZ = 1;
                        } else {
                            c2204461B9l.LIZJ = new C1776260wDN(0, i4 - i7, i3, i7, i3, i4);
                            c2204461B9l.LIZ(ScaleType.FIT_XY);
                            c2204461B9l.LIZ = 3;
                        }
                    } else {
                        c2204461B9l.LIZJ = new C1776260wDN(0, 0, i3, i7, i3, i4);
                        c2204461B9l.LIZ(ScaleType.FIT_XY);
                        c2204461B9l.LIZ = 2;
                    }
                }
            } else if (i5 > i6) {
                int i8 = (int) (i * ((i4 * 1.0d) / i2));
                long j9 = i8;
                if (j3 >= j9) {
                    c2204461B9l.LIZ(ScaleType.FIT_CENTER);
                    c2204461B9l.LIZJ = new C1776260wDN(0, 0, i, i2, i3, i4);
                    c2204461B9l.LIZ = 8;
                } else {
                    long j10 = (j9 - j4) / 2;
                    long j11 = j - j10;
                    long j12 = j + j3 + j10;
                    if (j11 >= 0) {
                        if (j12 <= i3) {
                            c2204461B9l.LIZJ = new C1776260wDN((int) j11, 0, i8, i4, i3, i4);
                            c2204461B9l.LIZ(ScaleType.FIT_XY);
                            c2204461B9l.LIZ = 5;
                        } else {
                            c2204461B9l.LIZJ = new C1776260wDN(i3 - i8, 0, i8, i4, i3, i4);
                            c2204461B9l.LIZ(ScaleType.FIT_XY);
                            c2204461B9l.LIZ = 7;
                        }
                    } else {
                        c2204461B9l.LIZJ = new C1776260wDN(0, 0, i8, i4, i3, i4);
                        c2204461B9l.LIZ(ScaleType.FIT_XY);
                        c2204461B9l.LIZ = 6;
                    }
                }
            }
            if (c2204461B9l.LIZ == 0) {
                c2204461B9l.LIZ(ScaleType.CENTER_CROP);
            }
            return c2204461B9l;
        }
        c2204461B9l.LIZ(ScaleType.CENTER_CROP);
        return c2204461B9l;
    }
}
