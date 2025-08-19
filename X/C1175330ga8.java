package X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.AmbientResultBackgroundImageScale;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundGradientConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ga8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175330ga8 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LJ(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.amb.new46.sea135", "pacolwdef", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static ScaleType LIZJ(Integer num) {
        ScaleType scaleType;
        if (AmbientResultBackgroundImageScale.LIZ()) {
            scaleType = ScaleType.FIT_XY;
        } else {
            scaleType = ScaleType.FIT_START;
        }
        if (num != null && num.intValue() != 0) {
            if (num.intValue() == 1) {
                return ScaleType.FIT_END;
            }
            if (num.intValue() != 2) {
                return scaleType;
            }
            return ScaleType.FIT_CENTER;
        }
        return scaleType;
    }

    public static int LIZLLL(int i, String str) {
        if (str != null) {
            try {
                i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.amb.new46.sea135", "pacolwdef", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public static GradientDrawable LIZIZ(Integer num, int[] iArr) {
        GradientDrawable.Orientation orientation;
        if (num != null && num.intValue() != 0 && num.intValue() != 1) {
            if (num.intValue() == 2) {
                orientation = GradientDrawable.Orientation.TL_BR;
            } else if (num.intValue() == 3) {
                orientation = GradientDrawable.Orientation.TR_BL;
            } else {
                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            }
        } else {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        return new GradientDrawable(orientation, iArr);
    }

    public static void LJFF(LinearLayout linearLayout, BackgroundGradientConfig backgroundGradientConfig) {
        String endColor;
        String centerColor;
        String startColor;
        if (linearLayout == null || backgroundGradientConfig == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 1);
        if (backgroundGradientConfig.getGradientLayoutType() != 1) {
            endColor = backgroundGradientConfig.getStartColor();
            centerColor = backgroundGradientConfig.getCenterColor();
            startColor = backgroundGradientConfig.getEndColor();
        } else {
            endColor = backgroundGradientConfig.getEndColor();
            centerColor = backgroundGradientConfig.getCenterColor();
            startColor = backgroundGradientConfig.getStartColor();
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(LIZIZ(Integer.valueOf(backgroundGradientConfig.getGradientLayoutType()), new int[]{LJ(endColor), LJ(centerColor)}));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setBackground(LIZIZ(Integer.valueOf(backgroundGradientConfig.getGradientLayoutType()), new int[]{LJ(centerColor), LJ(startColor)}));
        }
    }

    public static void LIZ(LinearLayout parent, BackgroundGradientConfig config) {
        int centerColorPosition;
        int i;
        int i2;
        int i3;
        String endColor;
        String centerColor;
        String startColor;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getCenterColorPxPosition() > 0) {
            centerColorPosition = (int) C938603ev.LIZ(config.getCenterColorPxPosition());
            if (config.getGradientLayoutType() != 1) {
                i = parent.getLayoutParams().height;
                i3 = centerColorPosition;
                centerColorPosition = i - centerColorPosition;
            } else {
                i2 = parent.getLayoutParams().height;
                i3 = i2 - centerColorPosition;
            }
        } else if (config.getGradientLayoutType() != 1) {
            centerColorPosition = (int) (parent.getLayoutParams().height * config.getCenterColorPosition());
            i2 = parent.getLayoutParams().height;
            i3 = i2 - centerColorPosition;
        } else {
            centerColorPosition = (int) (parent.getLayoutParams().height * config.getCenterColorPosition());
            i = parent.getLayoutParams().height;
            i3 = centerColorPosition;
            centerColorPosition = i - centerColorPosition;
        }
        if (config.getGradientLayoutType() != 1) {
            endColor = config.getStartColor();
            centerColor = config.getCenterColor();
            startColor = config.getEndColor();
        } else {
            endColor = config.getEndColor();
            centerColor = config.getCenterColor();
            startColor = config.getStartColor();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = new ImageView(parent.getContext());
            parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(LIZIZ(Integer.valueOf(config.getGradientLayoutType()), new int[]{LJ(endColor), LJ(centerColor)}));
        }
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = centerColorPosition;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, 1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = new ImageView(parent.getContext());
            parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setBackground(LIZIZ(Integer.valueOf(config.getGradientLayoutType()), new int[]{LJ(centerColor), LJ(startColor)}));
        }
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = -1;
            layoutParams2.height = i3;
        } else {
            layoutParams2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, layoutParams2);
    }
}
