package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.FoldButtonStyleInfo;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.abtest.experiment.TopOneCardFoldOptStyle;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207660hQH {
    public static final C1207660hQH LIZ = new C1207660hQH();

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:5:0x0005, B:8:0x0010, B:10:0x002e, B:12:0x0032, B:13:0x0036, B:15:0x003a, B:20:0x0044, B:21:0x004a, B:23:0x0050, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:29:0x0085, B:31:0x008b, B:7:0x000b), top: B:36:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:5:0x0005, B:8:0x0010, B:10:0x002e, B:12:0x0032, B:13:0x0036, B:15:0x003a, B:20:0x0044, B:21:0x004a, B:23:0x0050, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:29:0x0085, B:31:0x008b, B:7:0x000b), top: B:36:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:5:0x0005, B:8:0x0010, B:10:0x002e, B:12:0x0032, B:13:0x0036, B:15:0x003a, B:20:0x0044, B:21:0x004a, B:23:0x0050, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:29:0x0085, B:31:0x008b, B:7:0x000b), top: B:36:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:5:0x0005, B:8:0x0010, B:10:0x002e, B:12:0x0032, B:13:0x0036, B:15:0x003a, B:20:0x0044, B:21:0x004a, B:23:0x0050, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:29:0x0085, B:31:0x008b, B:7:0x000b), top: B:36:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:5:0x0005, B:8:0x0010, B:10:0x002e, B:12:0x0032, B:13:0x0036, B:15:0x003a, B:20:0x0044, B:21:0x004a, B:23:0x0050, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:29:0x0085, B:31:0x008b, B:7:0x000b), top: B:36:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:5:0x0005, B:8:0x0010, B:10:0x002e, B:12:0x0032, B:13:0x0036, B:15:0x003a, B:20:0x0044, B:21:0x004a, B:23:0x0050, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:29:0x0085, B:31:0x008b, B:7:0x000b), top: B:36:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000b A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:5:0x0005, B:8:0x0010, B:10:0x002e, B:12:0x0032, B:13:0x0036, B:15:0x003a, B:20:0x0044, B:21:0x004a, B:23:0x0050, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:29:0x0085, B:31:0x008b, B:7:0x000b), top: B:36:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.view.ViewGroup r6, com.ss.android.ugc.aweme.search.FoldableData r7) {
        /*
            if (r6 != 0) goto L3
            return
        L3:
            if (r7 == 0) goto Lb
            com.ss.android.ugc.aweme.search.FoldButtonStyleInfo r3 = r7.getFoldButtonStyleInfo()     // Catch: java.lang.Exception -> L8f
            if (r3 != 0) goto L10
        Lb:
            com.ss.android.ugc.aweme.search.FoldButtonStyleInfo r3 = new com.ss.android.ugc.aweme.search.FoldButtonStyleInfo     // Catch: java.lang.Exception -> L8f
            r3.<init>()     // Catch: java.lang.Exception -> L8f
        L10:
            int r0 = r3.getFoldButtonMaskHeight()     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L8f
            int r1 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(r0)     // Catch: java.lang.Exception -> L8f
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()     // Catch: java.lang.Exception -> L8f
            r0.height = r1     // Catch: java.lang.Exception -> L8f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r0)     // Catch: java.lang.Exception -> L8f
            android.view.ViewParent r4 = r6.getParent()     // Catch: java.lang.Exception -> L8f
            boolean r0 = r4 instanceof android.view.ViewGroup     // Catch: java.lang.Exception -> L8f
            r2 = 0
            if (r0 == 0) goto L3e
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4     // Catch: java.lang.Exception -> L8f
            if (r4 == 0) goto L3f
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()     // Catch: java.lang.Exception -> L8f
        L36:
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L41
            r2 = r1
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2     // Catch: java.lang.Exception -> L8f
            goto L41
        L3e:
            r4 = r2
        L3f:
            r1 = r2
            goto L36
        L41:
            r5 = -1
            if (r2 != 0) goto L4a
            android.view.ViewGroup$MarginLayoutParams r2 = new android.view.ViewGroup$MarginLayoutParams     // Catch: java.lang.Exception -> L8f
            r0 = -2
            r2.<init>(r5, r0)     // Catch: java.lang.Exception -> L8f
        L4a:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.TopOneCardFoldOptStyle.LIZJ()     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L6e
            X.0ZGx r1 = X.C901190ZGw.LIZ     // Catch: java.lang.Exception -> L8f
            int r0 = r1.LIZJ()     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L8f
            int r0 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(r0)     // Catch: java.lang.Exception -> L8f
            r2.leftMargin = r0     // Catch: java.lang.Exception -> L8f
            int r0 = r1.LIZJ()     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L8f
            int r0 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(r0)     // Catch: java.lang.Exception -> L8f
            r2.rightMargin = r0     // Catch: java.lang.Exception -> L8f
        L6e:
            int r0 = r3.getFoldHorizontalMargin()     // Catch: java.lang.Exception -> L8f
            if (r0 == r5) goto L80
            int r0 = r3.getFoldHorizontalMargin()     // Catch: java.lang.Exception -> L8f
            r2.leftMargin = r0     // Catch: java.lang.Exception -> L8f
            int r0 = r3.getFoldHorizontalMargin()     // Catch: java.lang.Exception -> L8f
            r2.rightMargin = r0     // Catch: java.lang.Exception -> L8f
        L80:
            if (r4 == 0) goto L85
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r2)     // Catch: java.lang.Exception -> L8f
        L85:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.TopOneCardFoldOptStyle.LIZ()     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto Lae
            LIZIZ(r6, r7, r3)     // Catch: java.lang.Exception -> L8f
            return
        L8f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.uti.TopOneUiHelper"
            java.lang.String r2 = "updateFoldUIByConfig"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "e: "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "TopOneUiHelper"
            X.C1181120gjT.LIZLLL(r0, r1)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1207660hQH.LIZ(android.view.ViewGroup, com.ss.android.ugc.aweme.search.FoldableData):void");
    }

    public static void LIZJ(ViewGroup viewGroup, int i, FoldableData foldableData) {
        FoldButtonStyleInfo foldButtonStyleInfo;
        Integer numValueOf;
        String arrowRightLight;
        String btnTxtColorDark;
        if (viewGroup == null) {
            return;
        }
        boolean zLIZ = C0Z8X.LIZ(viewGroup.getContext());
        if (foldableData == null || (foldButtonStyleInfo = foldableData.getFoldButtonStyleInfo()) == null) {
            foldButtonStyleInfo = new FoldButtonStyleInfo();
        }
        try {
            if (!zLIZ) {
                btnTxtColorDark = foldButtonStyleInfo.getBtnTxtColorLight();
            } else {
                btnTxtColorDark = foldButtonStyleInfo.getBtnTxtColorDark();
            }
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(btnTxtColorDark));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.uti.TopOneUiHelper", "updateRightArrowIcon", "java/lang/Exception", ProfileManager.VERSION);
            numValueOf = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h_0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Drawable drawable = AppCompatResources.getDrawable(viewGroup.getContext(), i);
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (drawable != null) {
                drawable.mutate();
                drawable.setTint(iIntValue);
                imageView.setImageDrawable(drawable);
            }
        } else if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        if (zLIZ) {
            arrowRightLight = foldButtonStyleInfo.getArrowRightDark();
        } else {
            arrowRightLight = foldButtonStyleInfo.getArrowRightLight();
        }
        if (DitoExtUtilsKt.isNotNullOrEmpty(arrowRightLight)) {
            Lighten.load((Object) arrowRightLight).loadBitmap(new C1190740gyz() { // from class: X.0gj4
                @Override // X.C1190740gyz, com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                }
            });
        }
    }

    public static void LIZIZ(ViewGroup viewGroup, FoldableData foldableData, FoldButtonStyleInfo foldButtonStyleInfo) {
        String[] strArr;
        int[] intArray;
        GradientDrawable gradientDrawable;
        int i;
        String btnTxtColorDark;
        String btnBgColorDark;
        float[] fArr;
        String[] maskBgColorsDark;
        int iLIZIZ = DimensUtilKt.LIZIZ(Integer.valueOf(foldButtonStyleInfo.getFoldButtonMaskHeight()));
        boolean zLIZ = C0Z8X.LIZ(viewGroup.getContext());
        if (TopOneCardFoldOptStyle.LIZJ()) {
            if (zLIZ) {
                strArr = new String[]{"#161823", "#161823", "#00000000"};
            } else {
                strArr = new String[]{"#FFFFFF", "#FFFFFF", "#00000000"};
            }
        } else if (zLIZ) {
            strArr = new String[]{"#0E0F1A", "#161823", "#161823", "#00161823"};
        } else {
            strArr = new String[]{"#F8F8F8", "#FFFFFF", "#FFFFFF", "#00FFFFFF"};
        }
        try {
            if (zLIZ) {
                maskBgColorsDark = foldButtonStyleInfo.getMaskBgColorsDark();
            } else {
                maskBgColorsDark = foldButtonStyleInfo.getMaskBgColorsLight();
            }
            if (maskBgColorsDark == null) {
                maskBgColorsDark = strArr;
            }
            if (maskBgColorsDark.length != strArr.length) {
                maskBgColorsDark = strArr;
            }
            ArrayList arrayList = new ArrayList(maskBgColorsDark.length);
            for (String str : maskBgColorsDark) {
                arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str)));
            }
            intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.uti.TopOneUiHelper", "getMaskBgColors", "java/lang/Exception", ProfileManager.VERSION);
            ArrayList arrayList2 = new ArrayList(strArr.length);
            for (String str2 : strArr) {
                arrayList2.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2)));
            }
            intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
        }
        if (intArray != null) {
            if (TopOneCardFoldOptStyle.LIZJ()) {
                fArr = new float[]{0.0f, 0.46f, 1.0f};
            } else {
                fArr = new float[]{0.0f, 0.17f, 0.657f, 1.0f};
            }
            final Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, iLIZIZ, 0.0f, 0.0f, intArray, fArr, Shader.TileMode.CLAMP));
            viewGroup.setBackground(new ShapeDrawable() { // from class: X.0OCY
                @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    canvas.drawRect(getBounds(), paint);
                }
            });
        }
        Drawable background = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.button).getBackground();
        if (background instanceof GradientDrawable) {
            gradientDrawable = (GradientDrawable) background;
        } else {
            gradientDrawable = null;
        }
        try {
            if (!zLIZ) {
                btnBgColorDark = foldButtonStyleInfo.getBtnBgColorLight();
            } else {
                btnBgColorDark = foldButtonStyleInfo.getBtnBgColorDark();
            }
            Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(btnBgColorDark));
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(iIntValue);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.uti.TopOneUiHelper", "updateNewFoldUiStyle", "java/lang/Exception", ProfileManager.VERSION);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hlx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        try {
            if (!zLIZ) {
                btnTxtColorDark = foldButtonStyleInfo.getBtnTxtColorLight();
            } else {
                btnTxtColorDark = foldButtonStyleInfo.getBtnTxtColorDark();
            }
            Integer numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(btnTxtColorDark));
            if (numValueOf2 != null) {
                textView.setTextColor(numValueOf2.intValue());
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.uti.TopOneUiHelper", "updateNewFoldUiStyle", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Build.VERSION.SDK_INT <= 26 && TopOneCardFoldOptStyle.LIZIZ()) {
            ((CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cuk)).setRadius(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (TopOneCardFoldOptStyle.LIZJ()) {
            i = R.drawable.__res_0x7f083071;
        } else {
            i = R.drawable.__res_0x7f083070;
        }
        LIZJ(viewGroup, i, foldableData);
        if (TopOneCardFoldOptStyle.LIZJ()) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.aww);
            if (zLIZ) {
                if (lottieAnimationView != null) {
                    lottieAnimationView.setAnimation("search_expand_button_loading_v2_dark.json");
                }
            } else {
                if (lottieAnimationView == null) {
                    return;
                }
                lottieAnimationView.setAnimation("search_expand_button_loading_v2.json");
            }
        }
    }
}
