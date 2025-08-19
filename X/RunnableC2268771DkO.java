package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.renderscript.RSRuntimeException;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Array;

/* renamed from: X.1DkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2268771DkO implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2279791E5e a;

    @Override // java.lang.Runnable
    public final void run() {
        final Context context = this.a.LIZ.get();
        if (this.a.LIZLLL != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BlurTask$1_run");
            transmitHandler.post(new Runnable() { // from class: X.1E6O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    C2279791E5e c2279791E5e = this.b.a;
                    InterfaceC2268781DkP interfaceC2268781DkP = c2279791E5e.LIZLLL;
                    Context context2 = context;
                    Bitmap bitmap = c2279791E5e.LIZJ;
                    C2279781E5d c2279781E5d = c2279791E5e.LIZIZ;
                    int i = c2279781E5d.LIZ;
                    int i2 = c2279781E5d.LIZLLL;
                    int i3 = i / i2;
                    int i4 = c2279781E5d.LIZIZ / i2;
                    int[] iArr = {i3, i4};
                    int i5 = 0;
                    while (true) {
                        if (iArr[i5] == 0) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                            break;
                        }
                        i5++;
                        if (i5 >= 2) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            float f = 1.0f / c2279781E5d.LIZLLL;
                            canvas.scale(f, f);
                            Paint paint = new Paint();
                            paint.setFlags(3);
                            paint.setColorFilter(new PorterDuffColorFilter(c2279781E5d.LJ, PorterDuff.Mode.SRC_ATOP));
                            Rect rect = c2279781E5d.LJFF;
                            if (rect != null) {
                                canvas.drawBitmap(bitmap, new Rect(rect.left, rect.top, rect.right, rect.bottom), new Rect(0, 0, c2279781E5d.LIZ, c2279781E5d.LIZIZ), paint);
                            } else {
                                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            }
                            try {
                                C2293771Ejc.LIZ(context2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, c2279781E5d.LIZJ);
                            } catch (RSRuntimeException unused) {
                                int i6 = c2279781E5d.LIZJ;
                                if (i6 < 1) {
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                                } else {
                                    int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                                    int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                                    int i7 = width * height;
                                    int[] iArr2 = new int[i7];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iArr2, 0, width, 0, 0, width, height);
                                    int i8 = width - 1;
                                    int i9 = height - 1;
                                    int i10 = i6 + i6 + 1;
                                    int[] iArr3 = new int[i7];
                                    int[] iArr4 = new int[i7];
                                    int[] iArr5 = new int[i7];
                                    int[] iArr6 = new int[Math.max(width, height)];
                                    int i11 = (i10 + 1) >> 1;
                                    int i12 = i11 * i11;
                                    int i13 = i12 * 256;
                                    int[] iArr7 = new int[i13];
                                    for (int i14 = 0; i14 < i13; i14++) {
                                        iArr7[i14] = i14 / i12;
                                    }
                                    int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, 3);
                                    int i15 = i6 + 1;
                                    int i16 = 0;
                                    int i17 = 0;
                                    for (int i18 = 0; i18 < height; i18++) {
                                        int i19 = 0;
                                        int i20 = 0;
                                        int i21 = 0;
                                        int i22 = 0;
                                        int i23 = 0;
                                        int i24 = 0;
                                        int i25 = 0;
                                        int i26 = 0;
                                        int i27 = 0;
                                        for (int i28 = -i6; i28 <= i6; i28++) {
                                            int i29 = iArr2[i16 + Math.min(i8, Math.max(i28, 0))];
                                            int[] iArr9 = iArr8[i28 + i6];
                                            iArr9[0] = (i29 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                            iArr9[1] = (i29 & 65280) >> 8;
                                            iArr9[2] = i29 & 255;
                                            int iAbs = i15 - Math.abs(i28);
                                            int i30 = iArr9[0];
                                            i19 += i30 * iAbs;
                                            int i31 = iArr9[1];
                                            i20 += i31 * iAbs;
                                            int i32 = iArr9[2];
                                            i21 += iAbs * i32;
                                            if (i28 > 0) {
                                                i25 += i30;
                                                i26 += i31;
                                                i27 += i32;
                                            } else {
                                                i22 += i30;
                                                i23 += i31;
                                                i24 += i32;
                                            }
                                        }
                                        int i33 = i6;
                                        for (int i34 = 0; i34 < width; i34++) {
                                            iArr3[i16] = iArr7[i19];
                                            iArr4[i16] = iArr7[i20];
                                            iArr5[i16] = iArr7[i21];
                                            int i35 = i19 - i22;
                                            int i36 = i20 - i23;
                                            int i37 = i21 - i24;
                                            int[] iArr10 = iArr8[((i33 - i6) + i10) % i10];
                                            int i38 = i22 - iArr10[0];
                                            int i39 = i23 - iArr10[1];
                                            int i40 = i24 - iArr10[2];
                                            if (i18 == 0) {
                                                iArr6[i34] = Math.min(i34 + i6 + 1, i8);
                                            }
                                            int i41 = iArr2[i17 + iArr6[i34]];
                                            int i42 = (i41 & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                                            iArr10[0] = i42;
                                            int i43 = (i41 & 65280) >> 8;
                                            iArr10[1] = i43;
                                            int i44 = i41 & 255;
                                            iArr10[2] = i44;
                                            int i45 = i25 + i42;
                                            int i46 = i26 + i43;
                                            int i47 = i27 + i44;
                                            i19 = i35 + i45;
                                            i20 = i36 + i46;
                                            i21 = i37 + i47;
                                            i33 = (i33 + 1) % i10;
                                            int[] iArr11 = iArr8[i33 % i10];
                                            int i48 = iArr11[0];
                                            i22 = i38 + i48;
                                            int i49 = iArr11[1];
                                            i23 = i39 + i49;
                                            int i50 = iArr11[2];
                                            i24 = i40 + i50;
                                            i25 = i45 - i48;
                                            i26 = i46 - i49;
                                            i27 = i47 - i50;
                                            i16++;
                                        }
                                        i17 += width;
                                    }
                                    for (int i51 = 0; i51 < width; i51++) {
                                        int i52 = -i6;
                                        int i53 = i52 * width;
                                        int i54 = 0;
                                        int i55 = 0;
                                        int i56 = 0;
                                        int i57 = 0;
                                        int i58 = 0;
                                        int i59 = 0;
                                        int i60 = 0;
                                        int i61 = 0;
                                        int i62 = 0;
                                        while (i52 <= i6) {
                                            int iMax = Math.max(0, i53) + i51;
                                            int[] iArr12 = iArr8[i52 + i6];
                                            iArr12[0] = iArr3[iMax];
                                            iArr12[1] = iArr4[iMax];
                                            iArr12[2] = iArr5[iMax];
                                            int iAbs2 = i15 - Math.abs(i52);
                                            i54 += iArr3[iMax] * iAbs2;
                                            i55 += iArr4[iMax] * iAbs2;
                                            i56 += iArr5[iMax] * iAbs2;
                                            if (i52 > 0) {
                                                i60 += iArr12[0];
                                                i61 += iArr12[1];
                                                i62 += iArr12[2];
                                            } else {
                                                i57 += iArr12[0];
                                                i58 += iArr12[1];
                                                i59 += iArr12[2];
                                            }
                                            if (i52 < i9) {
                                                i53 += width;
                                            }
                                            i52++;
                                        }
                                        int i63 = i51;
                                        int i64 = i6;
                                        for (int i65 = 0; i65 < height; i65++) {
                                            iArr2[i63] = (iArr2[i63] & ViewCompat.MEASURED_STATE_MASK) | (iArr7[i54] << 16) | (iArr7[i55] << 8) | iArr7[i56];
                                            int i66 = i54 - i57;
                                            int i67 = i55 - i58;
                                            int i68 = i56 - i59;
                                            int[] iArr13 = iArr8[((i64 - i6) + i10) % i10];
                                            int i69 = i57 - iArr13[0];
                                            int i70 = i58 - iArr13[1];
                                            int i71 = i59 - iArr13[2];
                                            if (i51 == 0) {
                                                iArr6[i65] = Math.min(i65 + i15, i9) * width;
                                            }
                                            int i72 = iArr6[i65] + i51;
                                            int i73 = iArr3[i72];
                                            iArr13[0] = i73;
                                            int i74 = iArr4[i72];
                                            iArr13[1] = i74;
                                            int i75 = iArr5[i72];
                                            iArr13[2] = i75;
                                            int i76 = i60 + i73;
                                            int i77 = i61 + i74;
                                            int i78 = i62 + i75;
                                            i54 = i66 + i76;
                                            i55 = i67 + i77;
                                            i56 = i68 + i78;
                                            i64 = (i64 + 1) % i10;
                                            int[] iArr14 = iArr8[i64];
                                            int i79 = iArr14[0];
                                            i57 = i69 + i79;
                                            int i80 = iArr14[1];
                                            i58 = i70 + i80;
                                            int i81 = iArr14[2];
                                            i59 = i71 + i81;
                                            i60 = i76 - i79;
                                            i61 = i77 - i80;
                                            i62 = i78 - i81;
                                            i63 += width;
                                        }
                                    }
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setPixels(iArr2, 0, width, 0, 0, width, height);
                                }
                            }
                            if (c2279781E5d.LIZLLL != 1) {
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, c2279781E5d.LIZ, c2279781E5d.LIZIZ, true);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                            }
                        }
                    }
                    interfaceC2268781DkP.done(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            });
        }
    }

    public RunnableC2268771DkO(C2279791E5e c2279791E5e) {
        this.a = c2279791E5e;
    }
}
