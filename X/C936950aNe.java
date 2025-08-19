package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0aNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936950aNe {
    public static final SettingKey<Boolean> LIZ;
    public static final List<String> LIZIZ;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new SettingKey<>("live_sdk_enable_slardar_sampled_report_key", "Slardar上报采样前置过滤", bool, bool, true);
        LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("ttlive_network_apm", "tlive_setting_monitor", "widget_unload_data_center_null", "ttlive_audience_enter_room_full_new_all");
    }
}
