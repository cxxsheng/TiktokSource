package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0ZoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914960ZoB extends SSettingKey<List<? extends C319950CZi>> {
    public static final C914960ZoB LIZ;

    static {
        C914960ZoB c914960ZoB = new C914960ZoB();
        LIZ = c914960ZoB;
        c914960ZoB.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C914960ZoB() {
        super("ies_rewrite_schemes", "", new ArrayList(), new TypeToken<List<? extends C319950CZi>>() { // from class: X.0ZoC
        }.getType(), false, false);
    }
}
