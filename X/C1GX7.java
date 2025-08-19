package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.salamander.anniex.SLEventType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GX7, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GX7 {
    public static final String LIZ(SLEventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        switch (C2377701Hvh.LIZ[eventType.ordinal()]) {
            case 1:
                return "navigation_start";
            case 2:
                return "fetch_error";
            case 3:
                return "jsb_error";
            case 4:
                return "jsb_perf";
            case 5:
                return "js_exception";
            case 6:
                return "performance";
            case 7:
                return "blank";
            case 8:
                return "jsb_pv";
            case 9:
                return "native_error";
            case 10:
                return "container_error";
            case 11:
                return "resource_performance";
            case 12:
                return "res_loader_perf";
            case 13:
                return "res_loader_perf_template";
            case 14:
                return "res_loader_error";
            case 15:
                return "res_loader_error_template";
            case 16:
                return "ajax";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "static";
            case 18:
                return "static_sri";
            case 19:
                return "end_to_end";
            case 20:
                return "custom";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
