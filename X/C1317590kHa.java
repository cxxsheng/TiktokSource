package X;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RuleTypeV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317590kHa {
    public static final RuleTypeV2 LIZIZ(int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4 && i != 5) {
                    if (i != 10) {
                        switch (i) {
                            case 12:
                            case 15:
                            case 16:
                                return RuleTypeV2.UserForce;
                            case 13:
                            case 14:
                                break;
                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                return RuleTypeV2.OnTimeRemind;
                            default:
                                return RuleTypeV2.NONE;
                        }
                    }
                } else {
                    return RuleTypeV2.UserNormal;
                }
            } else {
                return RuleTypeV2.SystemForce;
            }
        }
        return RuleTypeV2.SystemNormal;
    }

    public static final String LIZ(RemindEvent remindEvent) {
        Intrinsics.checkNotNullParameter(remindEvent, "<this>");
        int iLJIIIZ = remindEvent.LJIIIZ();
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                if (iLJIIIZ != 3) {
                    if (iLJIIIZ != 4) {
                        if (iLJIIIZ != 5) {
                            if (iLJIIIZ != 10) {
                                switch (iLJIIIZ) {
                                    case 12:
                                        return "time_lock";
                                    case 13:
                                        return "notice_video";
                                    case 14:
                                        return "weak_notice_video";
                                    case 15:
                                        return "timing_close_dialog";
                                    case 16:
                                        return "sleep_mask_remind_later";
                                    default:
                                        return "";
                                }
                            }
                            return "half_alert";
                        }
                        return "sleep_mask";
                    }
                    return "rest_mask";
                }
                return "block_mask";
            }
            return "system_cancelable_mask";
        }
        String strLIZJ = remindEvent.LIZJ();
        if (Intrinsics.areEqual(strLIZJ, "dynamic")) {
            return "dynamic_toast";
        }
        if (Intrinsics.areEqual(strLIZJ, "midnight")) {
            return "midnight_toast";
        }
        return "threshold_toast";
    }
}
