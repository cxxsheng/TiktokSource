package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Ao9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277940Ao9 extends SSettingKey<Map<String, ? extends C274630Aio>> {
    public static final C277940Ao9 LIZ;

    static {
        C277940Ao9 c277940Ao9 = new C277940Ao9();
        LIZ = c277940Ao9;
        c277940Ao9.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C277940Ao9() {
        super("live_room_slide_up_tip_configs", new TypeToken<Map<String, ? extends C274630Aio>>() { // from class: X.0AoA
        }.getType(), new LinkedHashMap());
    }
}
