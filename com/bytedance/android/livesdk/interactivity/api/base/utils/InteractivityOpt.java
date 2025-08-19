package com.bytedance.android.livesdk.interactivity.api.base.utils;

import X.C1621630sBy;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import com.bytedance.android.livesdk.config.interactivity.PSOptConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InteractivityOpt {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final Map<SettingKey<?>, Object> LIZLLL;
    public static final Map<Integer, Integer> LJ;
    public static final Map<Float, Integer> LJFF;

    static {
        boolean z;
        ResCacheOpt.LIZ.getClass();
        PSOptConfig value = ResCacheOpt.LIZIZ.getValue();
        boolean enableOpt = value.getEnableOpt();
        LIZ = enableOpt;
        boolean z2 = true;
        if (enableOpt && value.getEnableHWSubOpt()) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (!enableOpt || !value.getEnableEnterAnimAsyncProcess()) {
            z2 = false;
        }
        LIZJ = z2;
        LIZLLL = new HashMap();
        new HashMap();
        LJ = new HashMap();
        new HashMap();
        LJFF = new HashMap();
    }

    @JvmStatic
    public static final int LIZ(final float f) {
        Object objInvoke;
        Float fValueOf = Float.valueOf(f);
        Function0<Integer> function0 = new Function0<Integer>() { // from class: com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt$cachedDp2Px$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(C1621630sBy.LIZJ(f));
            }
        };
        Map<Float, Integer> map = LJFF;
        if (!LIZ) {
            objInvoke = function0.invoke();
        } else {
            HashMap map2 = (HashMap) map;
            objInvoke = map2.get(fValueOf);
            if (objInvoke == null) {
                objInvoke = function0.invoke();
                map2.put(fValueOf, objInvoke);
            }
        }
        return ((Number) objInvoke).intValue();
    }

    @JvmStatic
    public static final <T> T LIZJ(SettingKey<T> setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (!LIZ) {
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
    public static final int LIZIZ(int i, Function0<Integer> func) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(func, "func");
        Integer numValueOf = Integer.valueOf(i);
        Map<Integer, Integer> map = LJ;
        if (!LIZ) {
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
