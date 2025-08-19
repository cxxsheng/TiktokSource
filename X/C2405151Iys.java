package X;

import android.graphics.BlendMode;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;

/* renamed from: X.1Iys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405151Iys {
    public static Object LIZ(BlendModeCompat blendModeCompat) {
        switch (C2401711ItK.LIZ[blendModeCompat.ordinal()]) {
            case 1:
                return BlendMode.CLEAR;
            case 2:
                return BlendMode.SRC;
            case 3:
                return BlendMode.DST;
            case 4:
                return BlendMode.SRC_OVER;
            case 5:
                return BlendMode.DST_OVER;
            case 6:
                return BlendMode.SRC_IN;
            case 7:
                return BlendMode.DST_IN;
            case 8:
                return BlendMode.SRC_OUT;
            case 9:
                return BlendMode.DST_OUT;
            case 10:
                return BlendMode.SRC_ATOP;
            case 11:
                return BlendMode.DST_ATOP;
            case 12:
                return BlendMode.XOR;
            case 13:
                return BlendMode.PLUS;
            case 14:
                return BlendMode.MODULATE;
            case 15:
                return BlendMode.SCREEN;
            case 16:
                return BlendMode.OVERLAY;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return BlendMode.DARKEN;
            case 18:
                return BlendMode.LIGHTEN;
            case 19:
                return BlendMode.COLOR_DODGE;
            case 20:
                return BlendMode.COLOR_BURN;
            case 21:
                return BlendMode.HARD_LIGHT;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return BlendMode.SOFT_LIGHT;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return BlendMode.DIFFERENCE;
            case 24:
                return BlendMode.EXCLUSION;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return BlendMode.MULTIPLY;
            case 26:
                return BlendMode.HUE;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return BlendMode.SATURATION;
            case 28:
                return BlendMode.COLOR;
            case 29:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }
}
