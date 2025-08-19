package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.IMResManager;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.widget.utils.ResFetchScene;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetDescExp;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.widget.MultiColorGradientView;
import com.ss.android.ugc.exview.ImImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0Ley, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552530Ley {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(1);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.5f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        C1109470eru.LIZIZ(bitmap);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d009b, (ViewGroup) null);
        float f = 155;
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1073741824), View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1073741824));
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewInflate.getWidth(), viewInflate.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        viewInflate.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap LJII(Bitmap input, float f) {
        Intrinsics.checkNotNullParameter(input, "input");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(input.getWidth(), input.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, input.getWidth(), input.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(input, rect, rect, paint);
        C1109470eru.LIZIZ(input);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap LIZJ(Bitmap bitmap, C552500Lev widgetFriendInfo, boolean z) {
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(widgetFriendInfo, "widgetFriendInfo");
        int width = bitmap.getWidth();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f = width / 2;
        canvas.drawCircle(f, r7 / 2, f, paint);
        C552610Lf6 c552610Lf6LIZIZ = widgetFriendInfo.LIZIZ();
        if (c552610Lf6LIZIZ != null && (numLIZJ = c552610Lf6LIZIZ.LIZJ()) != null && numLIZJ.intValue() == 1 && z) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            float f2 = width;
            float f3 = 0.21875f * f2;
            float f4 = (f2 - f3) + (f2 * 0.0625f);
            canvas.drawCircle(f4, f4, f3, paint);
        }
        C1109470eru.LIZIZ(bitmap);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static View LJFF(Context context, C552500Lev c552500Lev, boolean z) {
        C552410Lem c552410Lem;
        Bitmap bitmap;
        String strLIZ;
        int[] iArr;
        C552510Lew c552510LewLJI;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        List<C552410Lem> listLJIILIIL;
        Object next;
        long jLongValue;
        List<Integer> listLIZJ;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJIILJJIL = null;
        float[] fArr = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d17ac, (ViewGroup) null);
        ImImageView imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m4x);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nau);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ld4);
        MultiColorGradientView multiColorGradientView = (MultiColorGradientView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ld2);
        long jLIZJ = C1748600vUl.LIZJ();
        if (c552500Lev != null && (listLJIILIIL = c552500Lev.LJIILIIL()) != null) {
            Iterator<T> it = listLJIILIIL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C552410Lem c552410Lem2 = (C552410Lem) next;
                    Long lLIZIZ = c552410Lem2.LIZIZ();
                    long jLongValue2 = 0;
                    if (lLIZIZ != null) {
                        jLongValue = lLIZIZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLongValue <= jLIZJ) {
                        Long lLIZLLL = c552410Lem2.LIZLLL();
                        if (lLIZLLL != null) {
                            jLongValue2 = lLIZLLL.longValue();
                        }
                        if (jLIZJ <= jLongValue2 && (listLIZJ = c552410Lem2.LIZJ()) != null) {
                            C552420Len c552420LenLJII = c552500Lev.LJII();
                            if (c552420LenLJII != null) {
                                numLIZIZ = c552420LenLJII.LIZIZ();
                            } else {
                                numLIZIZ = null;
                            }
                            if (CollectionsKt___CollectionsKt.contains(listLIZJ, numLIZIZ)) {
                                break;
                            }
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c552410Lem = (C552410Lem) next;
        } else {
            c552410Lem = null;
        }
        IMResManager iMResManager = IMResManager.LIZ;
        ResFetchScene resFetchScene = ResFetchScene.WIDGET;
        iMResManager.getClass();
        String strLIZIZ = IMResManager.LIZIZ(resFetchScene, "guide@3x.png");
        if (strLIZIZ != null && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLIZIZ)) != null && imImageView != null) {
            imImageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        }
        if (c552500Lev != null && (c552510LewLJI = c552500Lev.LJI()) != null) {
            bitmap = c552510LewLJI.LJIIIZ;
        } else {
            bitmap = null;
        }
        imageView.setImageBitmap(bitmap);
        if (z) {
            multiColorGradientView.setVisibility(0);
            if (c552410Lem != null) {
                strLIZ = c552410Lem.LIZ();
            } else {
                strLIZ = null;
            }
            Pair pairLIZ = MultiColorGradientView.LIZ(strLIZ);
            if (pairLIZ != null) {
                iArr = (int[]) pairLIZ.getFirst();
                fArr = (float[]) pairLIZ.getSecond();
            } else {
                iArr = null;
            }
            multiColorGradientView.b = iArr;
            multiColorGradientView.c = fArr;
            multiColorGradientView.invalidate();
        } else {
            C555440Ljf c555440Ljf = new C555440Ljf(imageView2);
            if (c552500Lev != null) {
                strLJIILJJIL = c552500Lev.LJIILJJIL();
            }
            c555440Ljf.LIZ.LIZLLL = strLJIILJJIL;
            c555440Ljf.LIZ("cause_StreakWidgetBitmapUtils");
            c555440Ljf.LIZ.setAutoPlayAnimations(true);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public static Object LJIIIIZZ(int i, int i2, String str, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (str == null) {
            Result.m1866constructorimpl(null);
            cancellableContinuationImpl.resumeWith(null);
        }
        try {
            LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) str);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(C1740710vI2.LIZJ());
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.resize(i, i2);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJIIZI = ImThreadManager.LIZ();
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new ImageLoadListener() { // from class: X.091S
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(null);
                        cancellableContinuation.resumeWith(null);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(bitmap);
                        cancellableContinuation.resumeWith(bitmap);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(null);
                        cancellableContinuation.resumeWith(null);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.w.StreakWidgetBitmapUtils", "loadImageBitmap", "java/lang/Exception", ProfileManager.VERSION);
            C1748600vUl c1748600vUl = C1748600vUl.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadImageBitmap error: ");
            sb.append(e);
            C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), null, 6);
            Result.m1866constructorimpl(null);
            cancellableContinuationImpl.resumeWith(null);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Bitmap LJ(Context context, C552500Lev widgetFriendInfo, C552410Lem dynamicConfig, boolean z) {
        Object next;
        long jLongValue;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetFriendInfo, "widgetFriendInfo");
        Intrinsics.checkNotNullParameter(dynamicConfig, "dynamicConfig");
        String strLJFF = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1c8c, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        int iIntValue = 0;
        if (((Number) IMStreakPetWidgetDescExp.LIZ.getValue()).intValue() == 1) {
            strLJFF = dynamicConfig.LJI();
        } else {
            long jLIZJ = C1748600vUl.LIZJ();
            List<C552430Leo> listLJIILL = widgetFriendInfo.LJIILL();
            if (listLJIILL != null) {
                Iterator<T> it = listLJIILL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C552430Leo c552430Leo = (C552430Leo) next;
                        Long lLIZ = c552430Leo.LIZ();
                        long jLongValue2 = 0;
                        if (lLIZ != null) {
                            jLongValue = lLIZ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jLongValue <= jLIZJ) {
                            Long lLIZJ = c552430Leo.LIZJ();
                            if (lLIZJ != null) {
                                jLongValue2 = lLIZJ.longValue();
                            }
                            if (jLIZJ <= jLongValue2) {
                                Integer numLIZIZ3 = c552430Leo.LIZIZ();
                                C552420Len c552420LenLJII = widgetFriendInfo.LJII();
                                if (c552420LenLJII != null) {
                                    numLIZIZ = c552420LenLJII.LIZIZ();
                                } else {
                                    numLIZIZ = null;
                                }
                                if (Intrinsics.areEqual(numLIZIZ3, numLIZIZ)) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C552430Leo c552430Leo2 = (C552430Leo) next;
                if (c552430Leo2 != null) {
                    strLJFF = c552430Leo2.LJFF();
                }
            }
        }
        C552420Len c552420LenLJII2 = widgetFriendInfo.LJII();
        if (c552420LenLJII2 != null && (numLIZIZ2 = c552420LenLJII2.LIZIZ()) != null) {
            iIntValue = numLIZIZ2.intValue();
        }
        return LIZIZ(viewInflate, iIntValue, strLJFF, widgetFriendInfo, z);
    }

    public static Bitmap LJI(Context context, C552500Lev widgetFriendInfo, C552430Leo petInfo, boolean z) {
        boolean z2;
        Bitmap bitmap;
        C552420Len c552420LenLJII;
        C552420Len c552420LenLJII2;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Integer numLIZIZ3;
        Integer numLIZIZ4;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetFriendInfo, "widgetFriendInfo");
        Intrinsics.checkNotNullParameter(petInfo, "petInfo");
        Bitmap bitmap4 = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1c8c, (ViewGroup) null);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s_y_res_0x7f0a7ef3);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s_0_res_0x7f0a7ef5);
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s_1_res_0x7f0a7ef6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lw);
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s_4_res_0x7f0a7ef9);
        ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s_3_res_0x7f0a7ef8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lx);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s_2_res_0x7f0a7ef7);
        C552610Lf6 c552610Lf6LIZIZ = widgetFriendInfo.LIZIZ();
        if (c552610Lf6LIZIZ != null && (numLIZJ = c552610Lf6LIZIZ.LIZJ()) != null && numLIZJ.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && z) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        C552510Lew c552510LewLJI = widgetFriendInfo.LJI();
        if (c552510LewLJI != null) {
            bitmap = c552510LewLJI.LIZ;
        } else {
            bitmap = null;
        }
        imageView.setImageBitmap(bitmap);
        C552420Len c552420LenLJII3 = widgetFriendInfo.LJII();
        if (c552420LenLJII3 != null && (numLIZIZ4 = c552420LenLJII3.LIZIZ()) != null && numLIZIZ4.intValue() == 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            textView.setTextSize(16.0f);
        } else {
            C552420Len c552420LenLJII4 = widgetFriendInfo.LJII();
            if ((c552420LenLJII4 != null && (numLIZIZ3 = c552420LenLJII4.LIZIZ()) != null && numLIZIZ3.intValue() == 1) || (((c552420LenLJII = widgetFriendInfo.LJII()) != null && (numLIZIZ2 = c552420LenLJII.LIZIZ()) != null && numLIZIZ2.intValue() == 2) || ((c552420LenLJII2 = widgetFriendInfo.LJII()) != null && (numLIZIZ = c552420LenLJII2.LIZIZ()) != null && numLIZIZ.intValue() == 3))) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                C552510Lew c552510LewLJI2 = widgetFriendInfo.LJI();
                if (c552510LewLJI2 != null) {
                    bitmap2 = c552510LewLJI2.LJFF;
                } else {
                    bitmap2 = null;
                }
                imageView4.setImageBitmap(bitmap2);
                C552510Lew c552510LewLJI3 = widgetFriendInfo.LJI();
                if (c552510LewLJI3 != null) {
                    bitmap3 = c552510LewLJI3.LJI;
                } else {
                    bitmap3 = null;
                }
                imageView5.setImageBitmap(bitmap3);
            }
        }
        C552510Lew c552510LewLJI4 = widgetFriendInfo.LJI();
        if (c552510LewLJI4 != null && c552510LewLJI4.LJII != null) {
            C552510Lew c552510LewLJI5 = widgetFriendInfo.LJI();
            if (c552510LewLJI5 != null) {
                bitmap4 = c552510LewLJI5.LJII;
            }
            imageView3.setImageBitmap(bitmap4);
        } else {
            imageView3.setImageResource(R.drawable.im_streak_pet_widget_default);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_streak_pet_widget_light_default_gradient_bg);
        }
        textView.setText(petInfo.LJFF());
        float f = 155;
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1073741824), View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1073741824));
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewInflate.getWidth(), viewInflate.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        viewInflate.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        return LJII(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static Bitmap LIZIZ(View view, int i, String str, C552500Lev c552500Lev, boolean z) {
        Bitmap bitmap;
        Integer numLIZJ;
        Bitmap bitmap2;
        Bitmap bitmap3;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_y_res_0x7f0a7ef3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_1_res_0x7f0a7ef6);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_4_res_0x7f0a7ef9);
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_3_res_0x7f0a7ef8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lx);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_2_res_0x7f0a7ef7);
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_0_res_0x7f0a7ef5);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(1.2f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(1.2f);
        C552510Lew c552510LewLJI = c552500Lev.LJI();
        Bitmap bitmap4 = null;
        if (c552510LewLJI != null) {
            bitmap = c552510LewLJI.LIZ;
        } else {
            bitmap = null;
        }
        imageView.setImageBitmap(bitmap);
        if (i != 0) {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    C552510Lew c552510LewLJI2 = c552500Lev.LJI();
                    if (c552510LewLJI2 != null) {
                        bitmap3 = c552510LewLJI2.LJFF;
                    } else {
                        bitmap3 = null;
                    }
                    imageView2.setImageBitmap(bitmap3);
                    C552510Lew c552510LewLJI3 = c552500Lev.LJI();
                    if (c552510LewLJI3 != null) {
                        bitmap4 = c552510LewLJI3.LJI;
                    }
                    imageView3.setImageBitmap(bitmap4);
                    textView.setText(str);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                C552510Lew c552510LewLJI4 = c552500Lev.LJI();
                if (c552510LewLJI4 != null) {
                    bitmap2 = c552510LewLJI4.LJFF;
                } else {
                    bitmap2 = null;
                }
                imageView2.setImageBitmap(bitmap2);
                C552510Lew c552510LewLJI5 = c552500Lev.LJI();
                if (c552510LewLJI5 != null) {
                    bitmap4 = c552510LewLJI5.LJI;
                }
                imageView3.setImageBitmap(bitmap4);
                textView.setText(str);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            textView.setText(str);
            textView.setTextSize(16.0f);
        }
        C552610Lf6 c552610Lf6LIZIZ = c552500Lev.LIZIZ();
        if (c552610Lf6LIZIZ != null && (numLIZJ = c552610Lf6LIZIZ.LIZJ()) != null && numLIZJ.intValue() == 1 && z) {
            imageView4.setVisibility(0);
        } else {
            imageView4.setVisibility(8);
        }
        float f = 155;
        view.measure(View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1073741824), View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        return LJII(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
