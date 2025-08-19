package X;

import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.absettings.ECAmbientResultBackgroundImageScale;

/* renamed from: X.0gYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174550gYs {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.amb.h.ecs57", "pacolwdef", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static ScaleType LIZIZ(Integer num) {
        ScaleType scaleType;
        if (((Boolean) ECAmbientResultBackgroundImageScale.LIZ.getValue()).booleanValue()) {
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

    public static GradientDrawable LIZ(Integer num, int[] iArr) {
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
}
