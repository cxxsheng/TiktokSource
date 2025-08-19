package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* renamed from: X.0001, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0001 {
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "player_connect_fail_retry_count_exp", 31744, 0);
    }

    public static final int LIZIZ() {
        return ABManager.getInstance().getIntValue(true, "player_enable_heart_beat", 31744, 0);
    }

    public static final int LIZLLL() {
        return ABManager.getInstance().getIntValue(true, "player_option_speed_predict_out_type", 31744, 0);
    }

    public static final float LJ() {
        return ABManager.getInstance().getFloatValue(true, "player_option_speed_report_sampling_rate", 31744, 0.0f);
    }

    public static final int LJIIIIZZ() {
        return ABManager.getInstance().getIntValue(true, "preload_pcdn_first_frame_go_cdn_size", 31744, 0);
    }

    public static final boolean LJIIIZ() {
        return ABManager.getInstance().getBooleanValue(true, "player_sr_ignore_resolution_limit", 31744, true);
    }

    public static final int LIZJ() {
        return ABManager.getInstance().getIntValue(true, "player_enable_heart_beat_interval", 31744, 300);
    }

    public static final int LJFF() {
        return ABManager.getInstance().getIntValue(true, "player_play_fail_retry_count_exp", 31744, 30);
    }

    public static final int LJI() {
        return ABManager.getInstance().getIntValue(true, "player_sr_max_height", 31744, 1440);
    }

    public static final int LJII() {
        return ABManager.getInstance().getIntValue(true, "player_sr_max_width", 31744, OpenOptimizeTakePhotoMaxW.OPTION_W);
    }
}
