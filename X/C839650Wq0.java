package X;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839650Wq0 {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(ColorMatrixColorFilter colorMatrixColorFilter) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ColorMatrix colorMatrix;
        boolean z;
        if (Build.VERSION.SDK_INT >= 26) {
            colorMatrix = new ColorMatrix();
            colorMatrixColorFilter.getColorMatrix(colorMatrix);
        } else {
            try {
                Field declaredField = colorMatrixColorFilter.getClass().getDeclaredField("mMatrix");
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(colorMatrixColorFilter);
                if (obj instanceof ColorMatrix) {
                    colorMatrix = (ColorMatrix) obj;
                    if (colorMatrix != null) {
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.bot.ant15", "chcolfilsca1", "java/lang/Exception", ProfileManager.VERSION);
                C790970Utg.LIZIZ.LIZIZ("AntiBurnScreenCheckUtils", "checkColorFilterScale", e);
            }
            return null;
        }
        float[] array = colorMatrix.getArray();
        if (array != null && array.length == 20) {
            float f = array[0];
            float f2 = array[6];
            float f3 = array[12];
            float f4 = array[18];
            if (f == 1.0f && f2 == 1.0f && f3 == 1.0f && f4 == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            return new Pair(Boolean.valueOf(z), CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)}));
        }
        return null;
    }

    public static Pair LIZIZ(View view) {
        ColorFilter colorFilter;
        ColorFilter colorFilter2;
        Integer num;
        boolean z;
        ColorMatrixColorFilter colorMatrixColorFilter;
        ColorFilter colorFilter3;
        ColorMatrixColorFilter colorMatrixColorFilter2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof TextView) {
            TextPaint paint = ((TextView) view).getPaint();
            if (paint != null) {
                colorFilter3 = paint.getColorFilter();
            } else {
                colorFilter3 = null;
            }
            if ((colorFilter3 instanceof ColorMatrixColorFilter) && (colorMatrixColorFilter2 = (ColorMatrixColorFilter) colorFilter3) != null) {
                return LIZ(colorMatrixColorFilter2);
            }
        } else if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                colorFilter = drawable.getColorFilter();
            } else {
                colorFilter = null;
            }
            if ((colorFilter instanceof ColorMatrixColorFilter) && (colorMatrixColorFilter = (ColorMatrixColorFilter) colorFilter) != null) {
                return LIZ(colorMatrixColorFilter);
            }
            Drawable drawable2 = imageView.getDrawable();
            if (drawable2 != null) {
                colorFilter2 = drawable2.getColorFilter();
            } else {
                colorFilter2 = null;
            }
            if ((colorFilter2 instanceof PorterDuffColorFilter) && colorFilter2 != null) {
                try {
                    Method method = PorterDuffColorFilter.class.getMethod("getColor", new Class[0]);
                    if (method != null) {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, colorFilter2, new Object[0]);
                        if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) && (num = (Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) != null) {
                            int iIntValue = num.intValue();
                            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkColorFilterScale, color: ");
                            sb.append(iIntValue);
                            sb.append(", colorHexString: ");
                            sb.append(Integer.toHexString(iIntValue));
                            c2207811BMi.LIZLLL("AntiBurnScreenCheckUtils", StringBuilderCache.release(sb));
                            float f = (float) (((iIntValue >> 24) & 255) / 255.0d);
                            float f2 = (float) (((iIntValue >> 16) & 255) / 255.0d);
                            float f3 = (float) (((iIntValue >> 8) & 255) / 255.0d);
                            float f4 = (float) ((iIntValue & 255) / 255.0d);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkColorFilterScale, alpha: ");
                            sb2.append(f);
                            sb2.append(", red: ");
                            sb2.append(f2);
                            sb2.append(", green: ");
                            sb2.append(f3);
                            sb2.append(", blue: ");
                            sb2.append(f4);
                            c2207811BMi.LIZLLL("AntiBurnScreenCheckUtils", StringBuilderCache.release(sb2));
                            if (f2 == 1.0f && f3 == 1.0f && f4 == 1.0f && f == 1.0f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return new Pair(Boolean.valueOf(z), CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f)}));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.bot.ant15", "chcolfilsca1", "java/lang/Exception", ProfileManager.VERSION);
                    C2207811BMi.LIZIZ.LIZIZ("AntiBurnScreenCheckUtils", "checkColorFilterScale", e);
                    return null;
                }
            }
        }
        return null;
    }
}
