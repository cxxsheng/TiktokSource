package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

@SettingsKey("im_greet_familiar_feed_btn_text_setting")
/* renamed from: X.12p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19913812p3 {

    @Group(isDefault = true, value = "无作品")
    public static final Map<String, String>[] LIZ;
    public static final Map<String, String>[] LIZIZ;

    static {
        Map<String, String>[] mapArr = {MapsKt__MapsKt.mapOf(TuplesKt.to("conf_text", "早上好，跟--打个招呼"), TuplesKt.to("start_minute_of_day", "330"), TuplesKt.to("end_minute_of_day", "720")), MapsKt__MapsKt.mapOf(TuplesKt.to("conf_text", "晚上好，跟--打个招呼"), TuplesKt.to("start_minute_of_day", "1080"), TuplesKt.to("end_minute_of_day", "1320")), MapsKt__MapsKt.mapOf(TuplesKt.to("conf_text", "夜深了，提醒--早点睡"), TuplesKt.to("start_minute_of_day", "1320"), TuplesKt.to("end_minute_of_day", "180"))};
        LIZ = mapArr;
        Map<String, String>[] mapArr2 = (Map[]) SettingsManager.getInstance().getValueSafely("im_greet_familiar_feed_btn_text_setting", Map[].class, mapArr);
        if (mapArr2 == null) {
            mapArr2 = new Map[0];
        }
        LIZIZ = mapArr2;
    }
}
