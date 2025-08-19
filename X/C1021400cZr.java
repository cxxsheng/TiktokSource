package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;

/* renamed from: X.0cZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021400cZr {
    public static final /* synthetic */ C1021400cZr LIZ = new C1021400cZr();

    public static String LIZ(int i) {
        switch (i) {
            case 1:
                return "SCENE_CODE_IS_ERROR";
            case 2:
                return "SCENE_EXCLUDED";
            case 3:
                return "SCENE_UNSUPPORTED";
            case 4:
                return "COMPONENT_VERIFY_FAILED";
            case 5:
                return "COLD_LAUNCH_CACHE_REPLACE";
            case 6:
                return "USER_ID_NOT_MATCH";
            case 7:
                return "ENTER_TAB";
            case 8:
                return "BASIC_CHECK_FAILED";
            case 9:
                return "FOLLOW_TAB_SWITCH_OFF";
            case 10:
                return "LOGIN_OR_LOGOUT";
            case 11:
                return "REPLACE_BY_NEW_LIST";
            case 12:
                return "BLOCK_BY_CLIENT";
            case 13:
                return "SHOW_BADGE_FAILED";
            case 14:
                return "SHOW_BUBBLE_FAILED";
            case 15:
                return "UNSUPPORTED_COMPONENT_STYLE";
            case 16:
                return "BLOCK_BY_SHOWING_SAME_PRIORITY";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "TAB_NOT_EXIST";
            case 18:
                return "TAB_REMOVED";
            case 19:
                return "MAIN_PAGE_NOT_EXISTS";
            case 20:
                return "SERVER_NOTICE_CLEAR";
            case 21:
                return "SIDE_BAR_EXTRA_FAILED";
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return "SIDE_BAR_TIME_EXPIRE";
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return "SIDE_BAR_EXTRA_SAME";
            case 24:
                return "SIDE_BAR_CONSUMED";
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return "SIDE_BAR_NO_NOTICE";
            case 26:
                return "CLIENT_NOTICE_CLEAR";
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return "SKIP_IF_PRE_BLOCK";
            case 28:
                return "BLOCK_BY_SHOWING_BUBBLE";
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UNKNOWN_REASON(");
                sb.append(i);
                sb.append(')');
                return StringBuilderCache.release(sb);
        }
    }
}
