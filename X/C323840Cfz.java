package X;

import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityTime;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityVO;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Cfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323840Cfz {
    static {
        new C323840Cfz();
    }

    @JvmStatic
    public static final boolean LIZ(ActivityVO activityVO) {
        boolean z;
        long serverTime;
        long preStartTime;
        long startTime;
        long endTime;
        if (activityVO == null) {
            return false;
        }
        if (activityVO.getSubsidy() != null) {
            return true;
        }
        if (activityVO.getActivityBgUrl() != null && activityVO.getPrice() != null) {
            z = true;
        } else {
            z = false;
        }
        ActivityTime activityTime = activityVO.getActivityTime();
        if (activityTime != null) {
            serverTime = activityTime.getServerTime();
        } else {
            serverTime = 0;
        }
        ActivityTime activityTime2 = activityVO.getActivityTime();
        if (activityTime2 != null) {
            preStartTime = activityTime2.getPreStartTime();
        } else {
            preStartTime = 0;
        }
        ActivityTime activityTime3 = activityVO.getActivityTime();
        if (activityTime3 != null) {
            startTime = activityTime3.getStartTime();
        } else {
            startTime = 0;
        }
        ActivityTime activityTime4 = activityVO.getActivityTime();
        if (activityTime4 != null) {
            endTime = activityTime4.getEndTime();
        } else {
            endTime = 0;
        }
        ActivityTime activityTime5 = activityVO.getActivityTime();
        if (activityTime5 != null) {
            activityTime5.getRestBeginTime();
        }
        ActivityTime activityTime6 = activityVO.getActivityTime();
        if (activityTime6 != null) {
            activityTime6.getRestEndTime();
        }
        if (preStartTime <= 0) {
            if (startTime <= 0 && endTime > 0) {
                if (!z || serverTime > endTime) {
                    return false;
                }
                return true;
            }
        } else if (serverTime > 0 && startTime <= 0 && endTime <= 0) {
            if (!z || preStartTime < serverTime) {
                return false;
            }
            return true;
        }
        return z;
    }
}
