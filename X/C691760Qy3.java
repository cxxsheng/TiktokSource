package X;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qy3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691760Qy3 {
    public static final /* synthetic */ int LIZ = 0;

    public static CameraRecordMode LIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        int i = shortVideoContext.x2;
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 14) {
                            if (i != 15) {
                                if (i != 21) {
                                    switch (i) {
                                        case 8:
                                        case 10:
                                        case 11:
                                            break;
                                        case 9:
                                            break;
                                        default:
                                            switch (i) {
                                                case MotionEventCompat.AXIS_TILT /* 25 */:
                                                    return CameraRecordMode.NOW;
                                                case 26:
                                                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                    return CameraRecordMode.QUICK_SHOOT;
                                                default:
                                                    return CameraRecordMode.DISABLE;
                                            }
                                    }
                                } else {
                                    return CameraRecordMode.DUET;
                                }
                            }
                        }
                        if (shortVideoContext.LJLLLL()) {
                            return CameraRecordMode.DUET;
                        }
                        return CameraRecordMode.SPLIT_SHOOT;
                    }
                    return CameraRecordMode.LIVE;
                }
                return CameraRecordMode.QUICK_SHOOT;
            }
            return CameraRecordMode.QUICK_SHOOT;
        }
        return CameraRecordMode.QUICK_SHOOT;
    }
}
