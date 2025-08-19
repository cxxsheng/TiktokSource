package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

@SettingsKey("search_ai_monitor_merge")
/* renamed from: X.0hMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205580hMv {
    public static final C1205580hMv LIZ = new C1205580hMv();

    @Group(isDefault = true, value = "默认")
    public static final Map<String, String> LIZIZ;
    public static final Map<String, String> LIZJ;

    static {
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("ts_card_render_start", "min"), TuplesKt.to("ts_card_render_done", "max"), TuplesKt.to("ts_card_render_first_data", "min"), TuplesKt.to("ts_card_receive_first_data", "min"), TuplesKt.to("ts_card_receive_last_data", "max"), TuplesKt.to("ts_card_receive_first_word", "min"), TuplesKt.to("ts_card_receive_last_word", "max"), TuplesKt.to("ts_card_render_first_word", "min"), TuplesKt.to("ts_card_render_last_word", "max"), TuplesKt.to("ts_card_render_reference_done", "min"), TuplesKt.to("ts_card_think_end", "min"), TuplesKt.to("ts_card_content_start", "min"), TuplesKt.to("tc_card_render_time", "add"), TuplesKt.to("tc_card_render_text_time", "add"), TuplesKt.to("cnt_card_render_text_words", "add"), TuplesKt.to("cnt_card_render_origin_text_words", "add"), TuplesKt.to("card_render_status", "append"), TuplesKt.to("card_render_status_info", "append"), TuplesKt.to("tc_card_render_max_stuck_time", "max"), TuplesKt.to("tc_card_receive_text_time", "add"), TuplesKt.to("stuck_max_duration", "max"), TuplesKt.to("stuck_duration", "add"), TuplesKt.to("cnt_card_render_stuck_times", "add"), TuplesKt.to("cnt_card_render_text_stuck_times", "add"), TuplesKt.to("cnt_card_receive_text_words", "add"));
        LIZIZ = mapMapOf;
        Map<String, String> map = (Map) SettingsManager.getInstance().getValueSafely("search_ai_monitor_merge", Map.class, mapMapOf);
        if (map != null) {
            mapMapOf = map;
        }
        LIZJ = mapMapOf;
    }
}
