package X;

import O.O;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ulT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720520ulT {
    public static final String LIZ = "#ff161616";
    public static final boolean LIZIZ = true;
    public static final boolean LIZJ = PlatformAbility.LIZIZ.getApplication().isNightMode();
    public static final int LIZLLL;

    static {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff161616");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.AbTestNightColorExp", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i(O.C("Parse color failed, value: ", LIZ));
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
        }
        LIZLLL = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
    }

    public static void LIZIZ(View view) {
        if (view != null && LIZJ) {
            view.setBackgroundColor(LIZLLL);
        }
    }

    public static void LIZJ(View view) {
        GradientDrawable gradientDrawable;
        if (view != null && LIZJ) {
            Drawable background = view.getBackground();
            Drawable drawableMutate = null;
            if (background != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setColor(LIZLLL);
            }
        }
    }

    @JvmStatic
    public static final void LIZ(int i, View view) {
        if (view == null) {
            return;
        }
        if (LIZJ) {
            view.setBackgroundColor(LIZLLL);
        } else {
            view.setBackgroundColor(i);
        }
    }

    public static void LIZLLL(int i, View view) {
        Drawable drawableMutate;
        LayerDrawable layerDrawable;
        GradientDrawable gradientDrawable;
        if (view != null && LIZJ) {
            Drawable background = view.getBackground();
            Drawable drawableMutate2 = null;
            if (background != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if ((drawableMutate instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) drawableMutate) != null && i < layerDrawable.getNumberOfLayers() && i >= 0) {
                Drawable drawable = layerDrawable.getDrawable(i);
                if (drawable != null) {
                    drawableMutate2 = drawable.mutate();
                }
                if ((drawableMutate2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate2) != null) {
                    gradientDrawable.setColor(LIZLLL);
                }
            }
        }
    }

    public static void LJ(float f, View view) {
        Drawable drawableMutate;
        if (view != null && LIZJ) {
            Drawable background = view.getBackground();
            GradientDrawable gradientDrawable = null;
            if (background != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if (drawableMutate instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) drawableMutate;
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (gradientDrawable != null) {
                gradientDrawable.setStroke((int) UIUtils.dip2Px(context, f), LIZLLL);
            }
        }
    }
}
