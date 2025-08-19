package com.bytedance.android.live.liveinteract;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.interactivity.PSOptConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ResCacheOpt {
    public static final ResCacheOpt LIZ = new ResCacheOpt();
    public static final SettingKey<PSOptConfig> LIZIZ;
    public static final boolean LIZJ;
    public static final Map<SettingKey<?>, Object> LIZLLL;
    public static final Map<Integer, String> LJ;
    public static final Map<Integer, Integer> LJFF;

    public static final boolean getEnabled() {
        return LIZJ;
    }

    static {
        SettingKey<PSOptConfig> settingKey = new SettingKey<>("live_interactivity_opt_config", "互动体验优化配置", new PSOptConfig(), new PSOptConfig());
        LIZIZ = settingKey;
        LIZJ = settingKey.getValue().getEnableOpt();
        LIZLLL = new HashMap();
        LJ = new HashMap();
        LJFF = new HashMap();
        new HashMap();
        new HashMap();
    }

    @JvmStatic
    public static final <T> T LIZIZ(SettingKey<T> setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (!LIZJ) {
            T value = setting.getValue();
            Intrinsics.checkNotNull(value);
            return value;
        }
        Map<SettingKey<?>, Object> map = LIZLLL;
        T value2 = (T) ((HashMap) map).get(setting);
        if (value2 == null) {
            value2 = setting.getValue();
            ((HashMap) map).put(setting, value2);
        }
        Intrinsics.checkNotNull(value2);
        return value2;
    }

    @JvmStatic
    public static final int LIZ(int i, Function0<Integer> func) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(func, "func");
        ResCacheOpt resCacheOpt = LIZ;
        Integer numValueOf = Integer.valueOf(i);
        Map<Integer, Integer> map = LJFF;
        resCacheOpt.getClass();
        if (!LIZJ) {
            objInvoke = func.invoke();
        } else {
            HashMap map2 = (HashMap) map;
            objInvoke = map2.get(numValueOf);
            if (objInvoke == null) {
                objInvoke = func.invoke();
                map2.put(numValueOf, objInvoke);
            }
        }
        return ((Number) objInvoke).intValue();
    }
}
