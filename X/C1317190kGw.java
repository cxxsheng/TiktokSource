package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0kGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317190kGw {
    public static final /* synthetic */ C1317190kGw LIZ = new C1317190kGw();

    public static String LIZ(int i) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(i);
        sb.append(']');
        switch (i) {
            case 0:
                str = "none";
                break;
            case 1:
                str = "push_notice";
                break;
            case 2:
                str = "cancellable_notice";
                break;
            case 3:
                str = "block_notice";
                break;
            case 4:
                str = "i_should_rest";
                break;
            case 5:
                str = "i_should_sleep";
                break;
            case 6:
                str = "certification_page";
                break;
            case 7:
                str = "teen_block_page";
                break;
            case 8:
                str = "teen_block_page_with_button";
                break;
            case 9:
                str = "time_manager_day_push";
                break;
            case 10:
                str = "time_manager_day_dialog";
                break;
            case 11:
                str = "time_manager_week_dialog";
                break;
            case 12:
                str = "time_lock";
                break;
            case 13:
                str = "anti_addict_video";
                break;
            case 14:
                str = "weak_anti_addict_video";
                break;
            case 15:
                str = "timing_close_dialog";
                break;
            case 16:
                str = "i_should_sleep_remind_later";
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                str = "on_time_relieve_video";
                break;
            default:
                str = "unknown";
                break;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
