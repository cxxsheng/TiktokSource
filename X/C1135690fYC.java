package X;

import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.AnimationType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0fYC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135690fYC {
    public static final List<C952703hC> LIZ;
    public static final List<C952703hC> LIZIZ;
    public static final List<C952703hC> LIZJ;
    public static final List<C952703hC> LIZLLL;
    public static final List<C952703hC> LJ;
    public static final List<C952703hC> LJFF;
    public static final List<C952703hC> LJI;
    public static final C1135130fXI LJII;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C952703hC("scaleX", 170, 0, 0.0f, 1.05f, false, null, 224));
        arrayList.add(new C952703hC("scaleY", 170, 0, 0.0f, 1.05f, false, null, 224));
        arrayList.add(new C952703hC("scaleX", 80, 170, 0.0f, 1.05f, false, null, 224));
        arrayList.add(new C952703hC("scaleY", 80, 170, 0.0f, 1.05f, false, null, 224));
        arrayList.add(new C952703hC("scaleX", 167, 3250, 1.0f, 0.0f, false, null, 224));
        arrayList.add(new C952703hC("scaleY", 167, 3250, 1.0f, 0.0f, false, null, 224));
        LIZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C952703hC("scaleX", CameraPositionSearchWaitTime.DEFAULT, 1200, 0.3f, 1.03f, false, null, 224));
        arrayList2.add(new C952703hC("scaleY", CameraPositionSearchWaitTime.DEFAULT, 1200, 0.3f, 1.03f, true, null, 128));
        arrayList2.add(new C952703hC("scaleX", 170, 0, 1.03f, 1.0f, false, null, 128));
        arrayList2.add(new C952703hC("scaleY", 170, 0, 1.03f, 1.0f, true, null, 128));
        LIZIZ = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new C952703hC("scaleX", CameraPositionSearchWaitTime.DEFAULT, 1200, 1.0f, 1.3f, false, null, 224));
        arrayList3.add(new C952703hC("scaleY", CameraPositionSearchWaitTime.DEFAULT, 1200, 1.0f, 1.3f, true, null, 128));
        arrayList3.add(new C952703hC("scaleX", 100, 0, 1.3f, 1.0f, false, null, 128));
        arrayList3.add(new C952703hC("scaleY", 100, 0, 1.3f, 1.0f, true, null, 128));
        LIZJ = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(new C952703hC("scaleX", CameraPositionSearchWaitTime.DEFAULT, 0, 1.0f, 1.06f, false, null, 224));
        arrayList4.add(new C952703hC("scaleY", CameraPositionSearchWaitTime.DEFAULT, 0, 1.0f, 1.06f, true, null, 128));
        arrayList4.add(new C952703hC("scaleX", CameraPositionSearchWaitTime.DEFAULT, 0, 1.06f, 0.0f, false, null, 128));
        arrayList4.add(new C952703hC("scaleY", CameraPositionSearchWaitTime.DEFAULT, 0, 1.06f, 0.0f, true, null, 128));
        LIZLLL = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new C952703hC("scaleX", CameraPositionSearchWaitTime.DEFAULT, 1200, 1.0f, 1.3f, false, null, 224));
        arrayList5.add(new C952703hC("scaleY", CameraPositionSearchWaitTime.DEFAULT, 1200, 1.0f, 1.3f, true, null, 128));
        arrayList5.add(new C952703hC("scaleX", 100, 0, 1.3f, 1.0f, false, null, 128));
        arrayList5.add(new C952703hC("scaleY", 100, 0, 1.3f, 1.0f, true, null, 128));
        arrayList5.add(new C952703hC("scaleX", 1300, 0, 1.0f, 1.0f, false, null, 128));
        arrayList5.add(new C952703hC("scaleY", 1300, 0, 1.0f, 1.0f, true, null, 128));
        LJ = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new C952703hC("alpha", 250, 284, 0.0f, 1.0f, false, null, 224));
        arrayList6.add(new C952703hC("alpha", 250, 1616, 1.0f, 0.0f, false, null, 128));
        LJFF = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(new C952703hC("translationY", 700, 0, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false, null, 224));
        arrayList7.add(new C952703hC("alpha", 700, 0, 0.0f, 1.0f, true, null, 128));
        arrayList7.add(new C952703hC("alpha", 400, 0, 1.0f, 1.0f, false, null, 128));
        arrayList7.add(new C952703hC("alpha", 300, 0, 1.0f, 0.0f, false, null, 128));
        LJI = arrayList7;
        LJII = new C1135130fXI("#FFE3AE", Float.valueOf(1.0f), "#FFFFFF", Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(100.0f));
    }

    public static final View LJII(NewAnimationDelegate newAnimationDelegate) {
        if (newAnimationDelegate != null) {
            LottieAnimationView lottieAnimationView = newAnimationDelegate.LIZJ;
            if (lottieAnimationView == null) {
                return newAnimationDelegate.LIZLLL;
            }
            return lottieAnimationView;
        }
        return null;
    }

    public static final void LJFF(final FormatTextView formatTextView, final C1134380fW5 c1134380fW5) {
        if (formatTextView != null) {
            if (c1134380fW5 == null) {
                formatTextView.setVisibility(8);
            } else {
                formatTextView.setVisibility(0);
                C537801wT.LIZIZ(new Runnable() { // from class: X.0fYB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        boolean z2;
                        String strLIZIZ;
                        String strLIZ;
                        float fFloatValue;
                        DisplayMetrics displayMetrics;
                        int iIntValue;
                        float f;
                        Integer numLIZJ;
                        Integer numLJ;
                        int iIntValue2;
                        int i;
                        int iIntValue3;
                        int iIntValue4;
                        Integer numLIZ;
                        Integer numLIZJ2;
                        Integer numLJ2;
                        Integer numLJI;
                        Long lLIZ;
                        Long lLIZ2;
                        FormatTextView formatTextView2 = formatTextView;
                        int i2 = 0;
                        if (c1134380fW5.LJII() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!formatTextView2.b) {
                            formatTextView2.b = true;
                            formatTextView2.setOrientation(0);
                            formatTextView2.setGravity(17);
                            formatTextView2.addView(formatTextView2.g, new LinearLayout.LayoutParams(-2, -2));
                            formatTextView2.i.setMaxLines(1);
                            formatTextView2.addView(formatTextView2.i, new LinearLayout.LayoutParams(-2, -2));
                            formatTextView2.addView(formatTextView2.h, new LinearLayout.LayoutParams(-2, -2));
                        }
                        if (z && formatTextView2.getFlipView().getParent() == null) {
                            formatTextView2.addView(formatTextView2.getFlipView(), 1, new LinearLayout.LayoutParams(-2, -2));
                        }
                        FormatTextView formatTextView3 = formatTextView;
                        C1134380fW5 c1134380fW52 = c1134380fW5;
                        formatTextView3.k = c1134380fW52;
                        if (c1134380fW52.LJIIJJI() != null && (!r0.isEmpty())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        CharSequence charSequenceLIZ = null;
                        if (z2) {
                            DuxTextView duxTextView = formatTextView.i;
                            List<C1134410fW8> listLJIIJJI = c1134380fW5.LJIIJJI();
                            if (listLJIIJJI != null) {
                                charSequenceLIZ = C1134420fW9.LIZ(listLJIIJJI);
                            }
                            duxTextView.setText(charSequenceLIZ);
                        } else {
                            formatTextView.i.setText(c1134380fW5.LJIIJ());
                            String strLIZ2 = c1134380fW5.LIZ();
                            if (strLIZ2 != null && StringExtKt.isNotNullOrEmpty(strLIZ2)) {
                                formatTextView.i.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1134380fW5.LIZ()));
                            } else {
                                List<String> listLIZIZ = c1134380fW5.LIZIZ();
                                if (listLIZIZ != null && C1748690vUu.LIZIZ(listLIZIZ)) {
                                    ArrayList arrayList = new ArrayList();
                                    List<String> listLIZIZ2 = c1134380fW5.LIZIZ();
                                    if (listLIZIZ2 != null) {
                                        Iterator<T> it = listLIZIZ2.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
                                        }
                                    }
                                    LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, formatTextView.i.getLineHeight(), CollectionsKt___CollectionsKt.toIntArray(arrayList), (float[]) null, Shader.TileMode.REPEAT);
                                    TextPaint paint = formatTextView.i.getPaint();
                                    if (paint != null) {
                                        paint.setShader(linearGradient);
                                    }
                                }
                            }
                            if (c1134380fW5.LJ() != null) {
                                formatTextView.i.setTextSize(r0.intValue());
                            }
                            if (Intrinsics.areEqual(c1134380fW5.LJFF(), Boolean.TRUE)) {
                                formatTextView.i.setTypeface(Typeface.defaultFromStyle(1));
                            } else {
                                formatTextView.i.setTypeface(Typeface.defaultFromStyle(0));
                            }
                        }
                        if (c1134380fW5.LIZJ() != null) {
                            C780390Ucc c780390UccLIZJ = c1134380fW5.LIZJ();
                            long jLongValue = 0;
                            if (c780390UccLIZJ != null && (lLIZ = c780390UccLIZJ.LIZ()) != null && lLIZ.longValue() > 0) {
                                formatTextView.LIZLLL();
                                FormatTextView formatTextView4 = formatTextView;
                                C780390Ucc c780390UccLIZJ2 = c1134380fW5.LIZJ();
                                if (c780390UccLIZJ2 != null && (lLIZ2 = c780390UccLIZJ2.LIZ()) != null) {
                                    jLongValue = lLIZ2.longValue();
                                }
                                formatTextView4.setCountDownDuration(jLongValue);
                                formatTextView.LIZJ();
                            }
                        }
                        if (c1134380fW5.LJII() != null) {
                            formatTextView.getFlipView().setVisibility(0);
                            C1133090fU0 c1133090fU0LJII = c1134380fW5.LJII();
                            if (c1133090fU0LJII == null || (strLIZIZ = c1133090fU0LJII.LIZIZ()) == null) {
                                strLIZIZ = "";
                            }
                            Typeface typefaceLIZLLL = UIExtKt.LIZLLL(strLIZIZ);
                            if (typefaceLIZLLL == null) {
                                C1133090fU0 c1133090fU0LJII2 = c1134380fW5.LJII();
                                if ((c1133090fU0LJII2 == null || !Intrinsics.areEqual(c1133090fU0LJII2.LIZLLL(), Boolean.TRUE)) && !Intrinsics.areEqual(c1134380fW5.LJFF(), Boolean.TRUE)) {
                                    typefaceLIZLLL = Typeface.DEFAULT;
                                } else {
                                    typefaceLIZLLL = Typeface.DEFAULT_BOLD;
                                }
                            }
                            FlipNumberView flipView = formatTextView.getFlipView();
                            C1133090fU0 c1133090fU0LJII3 = c1134380fW5.LJII();
                            if (c1133090fU0LJII3 == null || (strLIZ = c1133090fU0LJII3.LJFF()) == null) {
                                strLIZ = c1134380fW5.LIZ();
                            }
                            Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                            C1133090fU0 c1133090fU0LJII4 = c1134380fW5.LJII();
                            if (c1133090fU0LJII4 != null && (numLJI = c1133090fU0LJII4.LJI()) != null) {
                                fFloatValue = numLJI.floatValue();
                                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                            } else {
                                Integer numLJ3 = c1134380fW5.LJ();
                                if (numLJ3 != null) {
                                    fFloatValue = numLJ3.floatValue();
                                } else {
                                    fFloatValue = 11;
                                }
                                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                            }
                            flipView.setTextAttr(new C10882047h(numValueOf, Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, displayMetrics))), typefaceLIZLLL));
                            C1134380fW5 c1134380fW53 = formatTextView.k;
                            if (c1134380fW53 != null) {
                                C1133090fU0 c1133090fU0LJII5 = c1134380fW53.LJII();
                                if (c1133090fU0LJII5 != null && (numLJ = c1133090fU0LJII5.LJ()) != null && numLJ.intValue() != 0) {
                                    C1133090fU0 c1133090fU0LJII6 = c1134380fW53.LJII();
                                    if (c1133090fU0LJII6 != null && (numLJ2 = c1133090fU0LJII6.LJ()) != null) {
                                        iIntValue2 = numLJ2.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 == 2) {
                                        i = 1000;
                                    } else {
                                        i = 100;
                                    }
                                    C1133090fU0 c1133090fU0LJII7 = c1134380fW53.LJII();
                                    if (c1133090fU0LJII7 != null && (numLIZJ2 = c1133090fU0LJII7.LIZJ()) != null) {
                                        iIntValue3 = numLIZJ2.intValue();
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    f = iIntValue3 / i;
                                    C1133090fU0 c1133090fU0LJII8 = c1134380fW53.LJII();
                                    if (c1133090fU0LJII8 != null && (numLIZ = c1133090fU0LJII8.LIZ()) != null) {
                                        iIntValue4 = numLIZ.intValue();
                                    } else {
                                        iIntValue4 = 0;
                                    }
                                    if (iIntValue4 % i != 0) {
                                        i2 = i == 100 ? 2 : 3;
                                    }
                                } else {
                                    C1133090fU0 c1133090fU0LJII9 = c1134380fW53.LJII();
                                    if (c1133090fU0LJII9 != null && (numLIZJ = c1133090fU0LJII9.LIZJ()) != null) {
                                        iIntValue = numLIZJ.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    f = iIntValue;
                                }
                                new Pair(Float.valueOf(f), Integer.valueOf(i2));
                                FormatTextView formatTextView5 = formatTextView;
                                C1137170faa.LIZ(4, "FormatTextView", "play scroll text animation " + formatTextView5.k);
                                formatTextView5.LIZIZ();
                            }
                        } else {
                            formatTextView.getFlipView().setVisibility(8);
                        }
                        formatTextView.setIcon(c1134380fW5.LJI());
                    }
                });
            }
        }
    }

    public static final void LIZJ(C1134270fVu c1134270fVu, View view) {
        int iRoundToInt;
        int iRoundToInt2;
        Integer numLIZ;
        String strLJ;
        Integer numLIZ2;
        String strLJ2;
        if (c1134270fVu == null || view == null) {
            return;
        }
        boolean z = false;
        view.setVisibility(0);
        if (view instanceof ImageView) {
            if (c1134270fVu.LIZLLL() != null) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.LJFF(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = 0;
            }
            if (iRoundToInt == 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (c1134270fVu.LIZLLL() == null || (iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) == 0) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1image width:");
            sb.append(iRoundToInt);
            sb.append(", height:");
            sb.append(iRoundToInt2);
            C1137170faa.LIZ(4, "dataApply", StringBuilderCache.release(sb));
            C1126860fJx c1126860fJxLIZLLL = c1134270fVu.LIZLLL();
            if (c1126860fJxLIZLLL != null && (strLJ2 = c1126860fJxLIZLLL.LJ()) != null && StringExtKt.isNotNullOrEmpty(strLJ2)) {
                z = true;
            }
            int iIntValue = R.drawable.__res_0x7f084e2c;
            if (z) {
                C1126860fJx c1126860fJxLIZLLL2 = c1134270fVu.LIZLLL();
                if (c1126860fJxLIZLLL2 != null) {
                    strLJ = c1126860fJxLIZLLL2.LJ();
                } else {
                    strLJ = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLJ);
                if (lightenImageRequestBuilderLoad != null) {
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
                    lightenImageRequestBuilderLoad.LJIILIIL = iRoundToInt;
                    lightenImageRequestBuilderLoad.LJIILJJIL = iRoundToInt2;
                    C1126860fJx c1126860fJxLIZLLL3 = c1134270fVu.LIZLLL();
                    if (c1126860fJxLIZLLL3 != null && (numLIZ2 = c1126860fJxLIZLLL3.LIZ()) != null) {
                        iIntValue = numLIZ2.intValue();
                    }
                    lightenImageRequestBuilderLoad.placeholder(iIntValue);
                    lightenImageRequestBuilderLoad.intoImageView((ImageView) view);
                    lightenImageRequestBuilderLoad.display();
                    return;
                }
                return;
            }
            C1126860fJx c1126860fJxLIZLLL4 = c1134270fVu.LIZLLL();
            if (c1126860fJxLIZLLL4 != null && (numLIZ = c1126860fJxLIZLLL4.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(iIntValue);
            if (lightenImageRequestBuilderLoad2 == null) {
                return;
            }
            lightenImageRequestBuilderLoad2.LJIILIIL = iRoundToInt;
            lightenImageRequestBuilderLoad2.LJIILJJIL = iRoundToInt2;
            lightenImageRequestBuilderLoad2.intoImageView((ImageView) view);
            lightenImageRequestBuilderLoad2.display();
        }
    }

    public static void LIZLLL(C1134270fVu c1134270fVu, View view) {
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        float fFloatValue;
        float fFloatValue2;
        DisplayMetrics displayMetrics;
        String strLIZIZ;
        Float f;
        Float fLIZ;
        Float f2;
        C1135130fXI c1135130fXI = LJII;
        if (c1134270fVu != null && view != null) {
            Drawable background = view.getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if (drawableMutate instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) drawableMutate;
            } else {
                gradientDrawable = null;
            }
            boolean z = false;
            if (gradientDrawable == null) {
                gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
            }
            List<String> listLIZJ = c1134270fVu.LIZJ();
            if (listLIZJ != null && C1748690vUu.LIZIZ(listLIZJ)) {
                z = true;
            }
            float fFloatValue3 = 1.0f;
            if (z) {
                ArrayList arrayList = new ArrayList();
                List<String> listLIZJ2 = c1134270fVu.LIZJ();
                if (listLIZJ2 != null) {
                    Iterator<T> it = listLIZJ2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
                    }
                }
                gradientDrawable.setColors(CollectionsKt___CollectionsKt.toIntArray(arrayList));
            } else {
                String strLIZIZ2 = c1134270fVu.LIZIZ();
                if (strLIZIZ2 == null) {
                    if (c1135130fXI != null) {
                        strLIZIZ2 = c1135130fXI.LIZ;
                    } else {
                        strLIZIZ2 = null;
                    }
                }
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ2);
                Float fLIZ2 = c1134270fVu.LIZ();
                if (fLIZ2 != null || (c1135130fXI != null && (fLIZ2 = c1135130fXI.LIZIZ) != null)) {
                    fFloatValue = fLIZ2.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                gradientDrawable.setColor(ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, (int) (fFloatValue * 255)));
            }
            if (c1135130fXI != null && (f2 = c1135130fXI.LJ) != null) {
                fFloatValue2 = f2.floatValue();
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                fFloatValue2 = (float) 0.5d;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue2, displayMetrics));
            C1133780fV7 c1133780fV7LJ = c1134270fVu.LJ();
            if (c1133780fV7LJ == null || (strLIZIZ = c1133780fV7LJ.LIZIZ()) == null) {
                if (c1135130fXI != null) {
                    strLIZIZ = c1135130fXI.LIZJ;
                } else {
                    strLIZIZ = null;
                }
            }
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
            C1133780fV7 c1133780fV7LJ2 = c1134270fVu.LJ();
            if (c1133780fV7LJ2 != null && (fLIZ = c1133780fV7LJ2.LIZ()) != null) {
                fFloatValue3 = fLIZ.floatValue();
            } else if (c1135130fXI != null && (f = c1135130fXI.LIZLLL) != null) {
                fFloatValue3 = f.floatValue();
            }
            gradientDrawable.setStroke(iRoundToInt, ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, (int) (fFloatValue3 * 255)));
            view.setBackground(gradientDrawable);
        }
    }

    public static final boolean LJI(DuxTextView duxTextView, C1134380fW5 c1134380fW5) {
        Typeface typefaceDefaultFromStyle;
        CharSequence charSequenceLIZ;
        if (duxTextView != null) {
            if (c1134380fW5 == null) {
                duxTextView.setVisibility(8);
            } else {
                if (c1134380fW5.LJIIJJI() != null && (!r0.isEmpty())) {
                    List<C1134410fW8> listLJIIJJI = c1134380fW5.LJIIJJI();
                    if (listLJIIJJI != null) {
                        charSequenceLIZ = C1134420fW9.LIZ(listLJIIJJI);
                    } else {
                        charSequenceLIZ = null;
                    }
                    duxTextView.setText(charSequenceLIZ);
                } else {
                    duxTextView.setText(c1134380fW5.LJIIJ());
                    String strLIZ = c1134380fW5.LIZ();
                    if (strLIZ != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1134380fW5.LIZ()));
                    } else {
                        List<String> listLIZIZ = c1134380fW5.LIZIZ();
                        if (listLIZIZ != null && C1748690vUu.LIZIZ(listLIZIZ)) {
                            ArrayList arrayList = new ArrayList();
                            List<String> listLIZIZ2 = c1134380fW5.LIZIZ();
                            if (listLIZIZ2 != null) {
                                Iterator<T> it = listLIZIZ2.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
                                }
                            }
                            duxTextView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, duxTextView.getLineHeight(), CollectionsKt___CollectionsKt.toIntArray(arrayList), (float[]) null, Shader.TileMode.REPEAT));
                        }
                    }
                    if (c1134380fW5.LJ() != null) {
                        duxTextView.setTextSize(1, r0.intValue());
                    }
                    Boolean boolLJFF = c1134380fW5.LJFF();
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(boolLJFF, bool)) {
                        typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                    } else {
                        typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
                    }
                    duxTextView.setTypeface(typefaceDefaultFromStyle);
                    String strLIZLLL = c1134380fW5.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    Typeface typefaceLIZLLL = UIExtKt.LIZLLL(strLIZLLL);
                    if (typefaceLIZLLL == null) {
                        if (Intrinsics.areEqual(c1134380fW5.LJFF(), bool)) {
                            typefaceLIZLLL = Typeface.DEFAULT_BOLD;
                        } else {
                            typefaceLIZLLL = Typeface.DEFAULT;
                        }
                    }
                    duxTextView.setTypeface(typefaceLIZLLL);
                }
                duxTextView.setIncludeFontPadding(false);
                if (!c1134380fW5.LJIIL()) {
                    duxTextView.setVisibility(8);
                }
                return true;
            }
        }
        return false;
    }

    public static final void LJ(C1135710fYE c1135710fYE, Object obj, C1136030fYk c1136030fYk) {
        if (c1135710fYE != null && obj != null) {
            C1135880fYV c1135880fYV = c1135710fYE.LIZ;
            if (c1135880fYV != null && (obj instanceof NewAnimationDelegate)) {
                LIZ(c1135880fYV, (NewAnimationDelegate) obj, c1136030fYk, c1135710fYE.LIZIZ, c1135710fYE.LIZJ);
                return;
            }
            if (c1135710fYE.LIZIZ == null || !(!r0.isEmpty()) || !(obj instanceof View)) {
                return;
            }
            LIZIZ(c1135710fYE.LIZIZ, (View) obj, c1136030fYk, c1135710fYE.LIZJ);
        }
    }

    public static final void LIZIZ(List<C952703hC> list, final View view, final Animator.AnimatorListener animatorListener, long j) {
        ValueAnimator duration;
        if (view != null && list != null && !list.isEmpty()) {
            view.clearAnimation();
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1136030fYk(animatorListener) { // from class: X.0fYj
                public DelegateAnimatorListener _d_p;

                @Override // X.C1136030fYk, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                }

                @Override // X.C1136030fYk, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                }

                @Override // X.C1136030fYk, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation, z);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                }
            });
            C1136030fYk c1136030fYk = null;
            ValueAnimator valueAnimator = null;
            AnimatorSet.Builder builderAfter = null;
            for (C952703hC c952703hC : list) {
                if (Intrinsics.areEqual(c952703hC.LIZ, AnimationType.VALUE_ANIMATION.getType())) {
                    duration = ValueAnimator.ofFloat(c952703hC.LIZLLL, c952703hC.LJ).setDuration(c952703hC.LIZIZ);
                    duration.setStartDelay(c952703hC.LIZJ);
                    duration.setInterpolator(new C1138540fcn());
                    duration.addUpdateListener(new AUListenerS208S0200000_1(c952703hC, view, 54));
                } else {
                    duration = ObjectAnimator.ofFloat(view, c952703hC.LIZ, c952703hC.LIZLLL, c952703hC.LJ).setDuration(c952703hC.LIZIZ);
                    duration.setStartDelay(c952703hC.LIZJ);
                    duration.setInterpolator(new C1138540fcn());
                }
                if (c1136030fYk == null) {
                    c1136030fYk = new C1136030fYk() { // from class: X.0fYp
                        public DelegateAnimatorListener _d_p;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null);
                        }

                        @Override // X.C1136030fYk, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            view.setVisibility(0);
                        }
                    };
                    TimonTransmit.android_animation_Animator_addListener(duration, c1136030fYk);
                }
                if (valueAnimator == null) {
                    builderAfter = animatorSet.play(duration);
                } else if (c952703hC.LJI) {
                    if (builderAfter != null) {
                        builderAfter = builderAfter.with(duration);
                    } else {
                        builderAfter = null;
                    }
                } else {
                    builderAfter = animatorSet.play(duration).after(valueAnimator);
                }
                valueAnimator = duration;
            }
            animatorSet.setStartDelay(j);
            animatorSet.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0fYR] */
    public static final void LIZ(C1135880fYV c1135880fYV, final NewAnimationDelegate newAnimationDelegate, final C1136030fYk c1136030fYk, final List<C952703hC> list, final long j) {
        int iIntValue;
        LottieAnimationView lottieAnimationView;
        final Context applicationContext;
        Intrinsics.checkNotNullParameter(c1135880fYV, "<this>");
        if (newAnimationDelegate == 0) {
            return;
        }
        newAnimationDelegate.LJI();
        newAnimationDelegate.LIZIZ();
        newAnimationDelegate.LJIIL(8);
        newAnimationDelegate.LIZ(new C1136030fYk() { // from class: X.0fYR
            public DelegateAnimatorListener _d_p;

            @Override // X.C1136030fYk, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                C1137170faa.LIZ(4, "dataApply", "lottie:onAnimationStart");
                C1136030fYk c1136030fYk2 = c1136030fYk;
                if (c1136030fYk2 != null) {
                    c1136030fYk2.onAnimationStart(animation);
                }
            }

            @Override // X.C1136030fYk
            public final void LIZ(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (list != null && (!r0.isEmpty())) {
                    C1135690fYC.LIZIZ(list, C1135690fYC.LJII(newAnimationDelegate), c1136030fYk, j);
                    return;
                }
                C1136030fYk c1136030fYk2 = c1136030fYk;
                if (c1136030fYk2 == null) {
                    return;
                }
                c1136030fYk2.LIZ(animation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }
        });
        final C1135700fYD c1135700fYD = c1135880fYV.LIZ;
        Integer num = c1135880fYV.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        final long j2 = iIntValue;
        boolean z = c1135880fYV.LIZLLL;
        Intrinsics.checkNotNullParameter(c1135700fYD, "<this>");
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = newAnimationDelegate.LIZLLL;
        if ((textureViewSurfaceTextureListenerC2349141Gqj == null || (applicationContext = textureViewSurfaceTextureListenerC2349141Gqj.getContext()) == null) && ((lottieAnimationView = newAnimationDelegate.LIZJ) == null || (applicationContext = lottieAnimationView.getContext()) == null)) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (j2 > 0) {
            if (z) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                c1135700fYD.LIZ(applicationContext, newAnimationDelegate, new InterfaceC1130430fPi() { // from class: X.0fYf
                    @Override // X.InterfaceC1130430fPi
                    public final void invoke(boolean z2) {
                        if (z2) {
                            long jElapsedRealtime2 = j2 - (SystemClock.elapsedRealtime() - jElapsedRealtime);
                            if (jElapsedRealtime2 > 0) {
                                final NewAnimationDelegate newAnimationDelegate2 = newAnimationDelegate;
                                ThreadUtils.LIZJ(jElapsedRealtime2, new Runnable() { // from class: X.0fYm
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1137170faa.LIZ(4, "dataApply", "loadLottieFromServer play success");
                                        newAnimationDelegate2.LJIIL(0);
                                        newAnimationDelegate2.LJ();
                                    }
                                });
                            } else {
                                C1137170faa.LIZ(4, "dataApply", "loadLottieFromServer play success");
                                newAnimationDelegate.LJIIL(0);
                                newAnimationDelegate.LJ();
                            }
                        }
                    }
                });
                return;
            } else {
                ThreadUtils.LIZJ(j2, new Runnable() { // from class: X.0fYs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1135700fYD c1135700fYD2 = c1135700fYD;
                        Context context = applicationContext;
                        final NewAnimationDelegate newAnimationDelegate2 = newAnimationDelegate;
                        c1135700fYD2.LIZ(context, newAnimationDelegate2, new InterfaceC1130430fPi() { // from class: X.0fYt
                            @Override // X.InterfaceC1130430fPi
                            public final void invoke(boolean z2) {
                                if (z2) {
                                    C1137170faa.LIZ(4, "dataApply", "loadLottieFromServer play success");
                                    newAnimationDelegate2.LJIIL(0);
                                    newAnimationDelegate2.LJ();
                                }
                            }
                        });
                    }
                });
                return;
            }
        }
        c1135700fYD.LIZ(applicationContext, newAnimationDelegate, new InterfaceC1130430fPi() { // from class: X.0fYg
            @Override // X.InterfaceC1130430fPi
            public final void invoke(boolean z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadLottieFromServer play ");
                sb.append(z2);
                C1137170faa.LIZ(4, "dataApply", StringBuilderCache.release(sb));
                newAnimationDelegate.LJIIL(0);
                newAnimationDelegate.LJ();
            }
        });
    }
}
