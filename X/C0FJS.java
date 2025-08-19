package X;

import android.graphics.BlendModeColorFilter;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;

/* renamed from: X.0FJS, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJS {
    public static final C0FJS LIZ = new C0FJS();

    public final C0FD8 LIZIZ(BlendModeColorFilter blendModeColorFilter) {
        int i;
        long jLIZIZ = C0FB9.LIZIZ(blendModeColorFilter.getColor());
        switch (C2405161Iyt.LIZ[blendModeColorFilter.getMode().ordinal()]) {
            case 1:
                i = 0;
                break;
            case 2:
                i = 1;
                break;
            case 3:
                i = 2;
                break;
            case 4:
            default:
                i = 3;
                break;
            case 5:
                i = 4;
                break;
            case 6:
                i = 5;
                break;
            case 7:
                i = 6;
                break;
            case 8:
                i = 7;
                break;
            case 9:
                i = 8;
                break;
            case 10:
                i = 9;
                break;
            case 11:
                i = 10;
                break;
            case 12:
                i = 11;
                break;
            case 13:
                i = 12;
                break;
            case 14:
                i = 13;
                break;
            case 15:
                i = 14;
                break;
            case 16:
                i = 15;
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                i = 16;
                break;
            case 18:
                i = 17;
                break;
            case 19:
                i = 18;
                break;
            case 20:
                i = 19;
                break;
            case 21:
                i = 20;
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                i = 21;
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                i = 22;
                break;
            case 24:
                i = 23;
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                i = 24;
                break;
            case 26:
                i = 25;
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                i = 26;
                break;
            case 28:
                i = 27;
                break;
            case 29:
                i = 28;
                break;
        }
        return new C0FD8(jLIZIZ, i, blendModeColorFilter);
    }

    public final BlendModeColorFilter LIZ(long j, int i) {
        return new BlendModeColorFilter(C0FB9.LJII(j), C2405171Iyu.LIZ(i));
    }
}
