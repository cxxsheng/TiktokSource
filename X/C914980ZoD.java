package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0ZoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914980ZoD extends SSettingKey<List<? extends C0CUP>> {
    public static final C914980ZoD LIZ;

    static {
        C914980ZoD c914980ZoD = new C914980ZoD();
        LIZ = c914980ZoD;
        c914980ZoD.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C914980ZoD() {
        super("ies_stop_excute_schemes", "", new ArrayList(), new TypeToken<List<? extends C0CUP>>() { // from class: X.0ZoE
        }.getType(), false, false);
    }
}
