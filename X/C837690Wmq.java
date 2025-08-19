package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Wmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837690Wmq {
    public static Bitmap LIZ(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            width = view.getMeasuredWidth();
            height = view.getMeasuredHeight();
            if (width <= 0 || height <= 0) {
                return null;
            }
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        if (view.getRight() > 0 && view.getBottom() > 0) {
            view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            view.draw(canvas);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        view.layout(0, 0, width, height);
        view.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Drawable LIZJ(Context context, String str) {
        C0HZA.LIZIZ("PushUiResourceHelper", "[getTargetAppDrawable]resName:custom_dialog_bg defPkg:" + str);
        try {
            Resources resources = context.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "custom_dialog_bg", "drawable", str);
            Drawable drawable = resources.getDrawable(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            C0HZA.LIZIZ("PushUiResourceHelper", "[getOtherAppDimension]resName:custom_dialog_bg id:" + iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier + " drawable:" + drawable);
            return drawable;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.h.PushUiResourceHelper", "getTargetAppDrawable", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("PushUiResourceHelper", "[getTargetAppDrawable]resName:custom_dialog_bg exception:" + th.getLocalizedMessage());
            return null;
        }
    }

    public static int LIZIZ(Context context, String str, String str2) {
        C0HZA.LIZIZ("PushUiResourceHelper", "[getOtherAppDimension]resName:" + str + " defPkg:" + str2);
        try {
            Resources resources = context.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, str, "dimen", str2);
            float dimension = resources.getDimension(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            C0HZA.LIZIZ("PushUiResourceHelper", "[getOtherAppDimension]resName:" + str + " id:" + iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier + " dimension:" + dimension);
            return (int) (dimension + 0.5f);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.h.PushUiResourceHelper", "getTargetAppDimension", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("PushUiResourceHelper", "[getOtherAppDimension]resName:" + str + " exception:" + th.getLocalizedMessage());
            return -1;
        }
    }

    public static Integer LIZLLL(Context context, String str, Resources resources) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("@")) {
                return Integer.valueOf((int) resources.getDimension(Integer.parseInt(str.substring(1))));
            }
            if (str.startsWith("0x")) {
                return Integer.valueOf(Integer.parseInt(str.substring(2), 16));
            }
            if (str.endsWith("dip")) {
                return Integer.valueOf(C451610Hga.LIZ(context, Float.parseFloat(str.substring(0, str.length() - 3))));
            }
            return Integer.valueOf(Integer.parseInt(str));
        }
        return null;
    }

    public static void LJ(Button button, Context context, Resources resources, TypedArray typedArray, int[] iArr) throws NumberFormatException {
        LJFF(button, context, resources, typedArray, iArr, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.widget.Button r6, android.content.Context r7, android.content.res.Resources r8, android.content.res.TypedArray r9, int[] r10, int r11) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C837690Wmq.LJFF(android.widget.Button, android.content.Context, android.content.res.Resources, android.content.res.TypedArray, int[], int):void");
    }
}
