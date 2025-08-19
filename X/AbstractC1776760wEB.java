package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.ss.android.agilelogger.ALog;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0wEB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1776760wEB {
    public final C1776770wEC LIZ;

    public AbstractC1776760wEB(C1776770wEC config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    public final void LIZJ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(content);
        sb.append(' ');
        sb.append(hashCode());
        ALog.i("StrategyImpl", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(Canvas canvas, int i, int i2) {
        Bitmap bitmap = this.LIZ.LIZ;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            Integer numValueOf = Integer.valueOf(i2 + 100);
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                Matrix matrix = new Matrix();
                matrix.postScale(1.0f, -1.0f);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, iIntValue, matrix, false);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    C1776770wEC c1776770wEC = this.LIZ;
                    if (c1776770wEC.LIZJ) {
                        NativeBlurFilter.iterativeBoxBlur(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, c1776770wEC.LIZLLL, c1776770wEC.LJ);
                    }
                    int width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                    int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                    int[] iArr = new int[width2 * height];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iArr, 0, width2, 0, 0, width2, height);
                    float fMax = 255.0f;
                    float f = height - i2;
                    float f2 = (255.0f - 0) / f;
                    float f3 = (f2 / f) * 2 * 0.8f * 1.05f;
                    float f4 = f2 - ((f * f3) / 2.0f);
                    IntRange indices = ArraysKt___ArraysKt.getIndices(iArr);
                    int first = indices.getFirst();
                    int last = indices.getLast();
                    if (first <= last) {
                        while (true) {
                            if (first > width2 * i2) {
                                if (first % width2 == 0) {
                                    fMax = Math.max(fMax - f4, 0.0f);
                                    f4 += f3;
                                }
                                iArr[first] = (((int) fMax) << 24) | (iArr[first] & ViewCompat.MEASURED_SIZE_MASK);
                            }
                            if (first == last) {
                                break;
                            } else {
                                first++;
                            }
                        }
                    }
                    Bitmap.Config config = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, width2, height, config);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, (Rect) null, new RectF(0.0f, 0.0f, i, i2 + 100), (Paint) null);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
                }
            }
        }
    }

    public final void LIZ(Canvas canvas, int i, int i2, int i3) {
        Integer numValueOf;
        float fFloatValue;
        Bitmap bitmap = this.LIZ.LIZ;
        if (bitmap != null && (numValueOf = Integer.valueOf(i3 + 100)) != null) {
            int iIntValue = numValueOf.intValue();
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f, -1.0f);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, bitmap.getHeight() - iIntValue, bitmap.getWidth(), iIntValue, matrix, false);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                C1776770wEC c1776770wEC = this.LIZ;
                if (c1776770wEC.LIZJ) {
                    NativeBlurFilter.iterativeBoxBlur(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, c1776770wEC.LIZLLL, c1776770wEC.LJ);
                }
                int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                int[] iArr = new int[width * height];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iArr, 0, width, 0, 0, width, height);
                float f = 100;
                float f2 = 255.0f;
                float f3 = 255.0f / f;
                float f4 = (f3 / f) * 2.0f * 0.8f * 0.96f;
                IntRange indices = ArraysKt___ArraysKt.getIndices(iArr);
                int first = indices.getFirst();
                int last = indices.getLast();
                if (first <= last) {
                    float fMin = 0.0f;
                    Float fValueOf = null;
                    while (true) {
                        if (first < width * 100) {
                            if (first % width == 0) {
                                if (fValueOf != null) {
                                    fFloatValue = fValueOf.floatValue();
                                } else {
                                    fFloatValue = 0.0f;
                                }
                                fMin = Math.min(fMin + fFloatValue, f2);
                                if (fValueOf == null) {
                                    fValueOf = Float.valueOf(((f4 * f) / 2.0f) + f3);
                                } else {
                                    fValueOf = Float.valueOf(fValueOf.floatValue() - f4);
                                }
                            }
                            iArr[first] = (((int) fMin) << 24) | (iArr[first] & ViewCompat.MEASURED_SIZE_MASK);
                        }
                        if (first == last) {
                            break;
                        }
                        first++;
                        f2 = 255.0f;
                    }
                }
                Bitmap.Config config = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, width, height, config);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, (Rect) null, new RectF(0.0f, (i2 - i3) - 100, i, i2), (Paint) null);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
            }
        }
    }
}
