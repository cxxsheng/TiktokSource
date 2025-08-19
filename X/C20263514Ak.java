package X;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.ttvideoengine.Resolution;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20263514Ak {
    public static final /* synthetic */ int LIZ = 0;

    public static Resolution LIZ(IResolution iResolution) {
        if (iResolution != null) {
            switch (C20263314Ai.LIZ[iResolution.ordinal()]) {
                case 1:
                    return Resolution.Undefine;
                case 2:
                    return Resolution.Standard;
                case 3:
                    return Resolution.High;
                case 4:
                    return Resolution.SuperHigh;
                case 5:
                    return Resolution.ExtremelyHigh;
                case 6:
                    return Resolution.FourK;
                case 7:
                    return Resolution.HDR;
                case 8:
                    return Resolution.Auto;
                case 9:
                    return Resolution.L_Standard;
                case 10:
                    return Resolution.H_High;
                case 11:
                    return Resolution.TwoK;
                case 12:
                    return Resolution.ExtremelyHigh_50F;
                case 13:
                    return Resolution.TwoK_50F;
                case 14:
                    return Resolution.FourK_50F;
                case 15:
                    return Resolution.ExtremelyHigh_60F;
                case 16:
                    return Resolution.TwoK_60F;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    return Resolution.FourK_60F;
                case 18:
                    return Resolution.ExtremelyHigh_120F;
                case 19:
                    return Resolution.TwoK_120F;
                case 20:
                    return Resolution.FourK_120F;
                case 21:
                    return Resolution.QuadHigh;
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    return Resolution.UltraHigh;
            }
        }
        return Resolution.Undefine;
    }

    public static IResolution LIZIZ(Resolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        switch (C20263314Ai.LIZIZ[resolution.ordinal()]) {
            case 1:
                return IResolution.Undefine;
            case 2:
                return IResolution.Standard;
            case 3:
                return IResolution.High;
            case 4:
                return IResolution.SuperHigh;
            case 5:
                return IResolution.ExtremelyHigh;
            case 6:
                return IResolution.FourK;
            case 7:
                return IResolution.HDR;
            case 8:
                return IResolution.Auto;
            case 9:
                return IResolution.L_Standard;
            case 10:
                return IResolution.H_High;
            case 11:
                return IResolution.TwoK;
            case 12:
                return IResolution.ExtremelyHigh_50F;
            case 13:
                return IResolution.TwoK_50F;
            case 14:
                return IResolution.FourK_50F;
            case 15:
                return IResolution.ExtremelyHigh_60F;
            case 16:
                return IResolution.TwoK_60F;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return IResolution.FourK_60F;
            case 18:
                return IResolution.ExtremelyHigh_120F;
            case 19:
                return IResolution.TwoK_120F;
            case 20:
                return IResolution.FourK_120F;
            case 21:
                return IResolution.QuadHigh;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return IResolution.UltraHigh;
            default:
                return IResolution.Undefine;
        }
    }
}
