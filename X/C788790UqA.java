package X;

import android.os.Message;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788790UqA {
    @JvmStatic
    public static final String LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.what;
        if (i != 255) {
            switch (i) {
                case 0:
                    return "RESET";
                case 1:
                    return "PREPARE";
                case 2:
                    return "PREPARED";
                case 3:
                    return "START";
                case 4:
                    return "RESUME";
                case 5:
                    return "PAUSE";
                case 6:
                    return "STOP";
                case 7:
                    return "RELEASE";
                case 8:
                    return "RENDER";
                case 9:
                    return "VOLUME";
                default:
                    switch (i) {
                        case 11:
                            return "SEEK";
                        case 12:
                            return "PLAY_PROGRESS";
                        case 13:
                            return "SET_VIEW_SIZE";
                        default:
                            switch (i) {
                                case 15:
                                    return "SURFACE";
                                case 16:
                                    return "INIT";
                                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                    return "CLEAN";
                                default:
                                    switch (i) {
                                        case 19:
                                            return "SLEEP";
                                        case 20:
                                            return "INIT_DECODER";
                                        case 21:
                                            return "SET_SURFACE";
                                        default:
                                            switch (i) {
                                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                    return "CONFIG_CROP_PARAM";
                                                case 24:
                                                    return "CONFIG_TEXTURE_LAYOUT_PARAM";
                                                case MotionEventCompat.AXIS_TILT /* 25 */:
                                                    return "SET_EFFECT";
                                                case 26:
                                                    return "AUDIO_PROCESSOR";
                                                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                    return "CONFIG_GAUSSIAN_PARAM";
                                                case 28:
                                                    return "PREPARE_AD";
                                                case 29:
                                                    return "SURFACE_AD";
                                                case 30:
                                                    return "SET_SURFACE_AD";
                                                case 31:
                                                    return "PLAY_AD_WITH_INITIAL_START";
                                                default:
                                                    return "UNKNOWN";
                                            }
                                    }
                            }
                    }
            }
        }
        Object objLJJJJZI = message.obj;
        if (objLJJJJZI instanceof InterfaceC788800UqB) {
            Intrinsics.checkNotNull(objLJJJJZI, "null cannot be cast to non-null type com.ss.android.ugc.playerkit.radar.SimRadar.IOwnerModule");
            objLJJJJZI = ((InterfaceC788800UqB) objLJJJJZI).LJJJJZI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EXEC_COMMAND: ");
        sb.append(objLJJJJZI);
        return StringBuilderCache.release(sb);
    }
}
