package com.bytedance.android.ecom.arch.slice.render.util;

import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.widget.TextView;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcBasicTypesKt;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.widget.span.SlcTypefaceSpan;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class SlcTextUtilKt {
    public static final int LIZJ(boolean z, boolean z2) {
        return (z ? 1 : 0) | (z2 ? 2 : 0);
    }

    public static final SlcTypefaceSpan LIZIZ(int i, String str, String str2) {
        boolean z;
        boolean zIsFontBold = SlcBasicTypesKt.isFontBold(Integer.valueOf(i));
        if (str != null && "italic".equals(str)) {
            z = true;
        } else {
            z = false;
        }
        return new SlcTypefaceSpan(LIZJ(zIsFontBold, z), i, str2);
    }

    public static final void LIZ(TextPaint textPaint, boolean z, int i) {
        int style;
        float f;
        Typeface typefaceCreate;
        Typeface typeface = textPaint.getTypeface();
        if (typeface != null) {
            style = typeface.getStyle();
        } else {
            style = 0;
        }
        if (((~style) & i & 2) != 0) {
            f = -0.25f;
        } else {
            f = 0.0f;
        }
        textPaint.setTextSkewX(f);
        if (z && ((~style) & i & 1) != 0) {
            if (typeface == null) {
                typefaceCreate = Typeface.defaultFromStyle(i);
            } else {
                typefaceCreate = Typeface.create(typeface, i);
            }
            textPaint.setTypeface(typefaceCreate);
        }
    }

    public static final Typeface LJ(Typeface typeface, int i, int i2) {
        boolean z;
        int style = 0;
        if ((i2 & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        Typeface typefaceCreate = null;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                typefaceCreate = Typeface.create(typeface, i, z);
                return typefaceCreate;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.SlcTextUtilKt", "getTypefaceWrap", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    typefaceCreate = Typeface.create(typefaceCreate, i2);
                    return typefaceCreate;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.eco.arc.sl.ren.uti.SlcTextUtilKt", "getTypefaceWrap", "java/lang/Throwable", ProfileManager.VERSION);
                    return typefaceCreate;
                }
            }
        }
        if (typeface != null) {
            try {
                style = typeface.getStyle();
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.eco.arc.sl.ren.uti.SlcTextUtilKt", "getTypefaceWrap", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.assertNotPossible(th3, null);
                return null;
            }
        }
        int i3 = style | i2;
        if (typeface == null) {
            return Typeface.defaultFromStyle(i3);
        }
        return Typeface.create(typeface, i3);
    }

    public static final void LJFF(TextPaint textPaint, Integer num, int i) {
        boolean z;
        if (num != null) {
            i = num.intValue();
        }
        Typeface typeface = textPaint.getTypeface();
        boolean z2 = false;
        if (typeface != null && typeface.isItalic()) {
            z = true;
        } else {
            z = false;
        }
        Typeface typefaceLJ = LJ(typeface, i, LIZJ(SlcBasicTypesKt.isFontBold(Integer.valueOf(i)), z));
        boolean zIsFontBold = SlcBasicTypesKt.isFontBold(Integer.valueOf(i));
        if (typefaceLJ == null || typefaceLJ.isBold() != zIsFontBold) {
            if (typeface != null && typeface.isItalic()) {
                z2 = true;
            }
            int iLIZJ = LIZJ(zIsFontBold, z2);
            if (typefaceLJ == null) {
                typefaceLJ = Typeface.defaultFromStyle(iLIZJ);
            } else {
                typefaceLJ = Typeface.create(typefaceLJ, iLIZJ);
            }
        }
        textPaint.setTypeface(typefaceLJ);
    }

    public static final Typeface LIZLLL(Typeface typeface, int i, int i2, String str) {
        boolean z;
        ISliceRenderConfig config;
        Typeface typeface2;
        if ((i2 & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (str == null || StringsKt__StringsKt.isBlank(str) || 0 != 0 || (config = SliceRender.INSTANCE.getConfig()) == null || (typeface2 = config.getTypeface(str, i, z)) == null) {
            return LJ(typeface, i, i2);
        }
        return typeface2;
    }

    public static void setSlcFontWeight$default(TextView textView, Integer num, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 400;
        }
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            LJFF(paint, num, i);
        }
    }
}
