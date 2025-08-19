package com.bytedance.android.livesdk.config;

import X.C908450Zdg;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import java.lang.reflect.Type;

/* loaded from: classes16.dex */
public class SSettingKey<T> extends SettingKey<T> {
    public static C908450Zdg<Object> NOT_SET = new C908450Zdg<>();
    public static Boolean enable;
    public static volatile IStrategyService strategyService;

    public SSettingKey(String str, String str2, T t2, Type type, boolean z, boolean z2) {
        super(str, str2, t2, type, z, z2);
    }

    public SSettingKey(String str, String str2, T t2, Type type, boolean z, boolean z2, boolean z3) {
        super(str, str2, t2, type, z, z2, z3);
    }

    public SSettingKey(String str, String str2, T t2, T t3, boolean z) {
        super(str, str2, t2, t3, z);
    }

    public SSettingKey(String str, String str2, T t2, T t3, T t4, boolean z) {
        super(str, str2, t2, t4, z);
    }

    public SSettingKey(String str, String str2, T t2, T t3, boolean z, String... strArr) {
        super(str, str2, t2, t3, z, strArr);
    }

    public SSettingKey(String str, Class<T> cls, String str2, T t2, T t3, boolean z) {
        super(str, cls, str2, t2, t3, z);
    }

    @Override // com.bytedance.android.live.core.setting.SettingKey
    public T getValue() {
        return getValue(true, true);
    }

    public SSettingKey(String str, T t2) {
        super(str, t2);
    }

    public SSettingKey(String str, Class<T> cls) {
        super(str, (Class) cls);
    }

    public T getValue(boolean z, boolean z2) {
        T value;
        T t2 = (T) super.getValue();
        if (isSticky()) {
            return t2;
        }
        if (enable == null) {
            enable = new SettingKey<Boolean>() { // from class: X.0Zui
                {
                    Boolean bool = Boolean.FALSE;
                    Boolean bool2 = Boolean.TRUE;
                }
            }.getValue();
        }
        if (!enable.booleanValue() || !ServiceManager.LJFF(IStrategyService.class)) {
            return t2;
        }
        if (strategyService == null) {
            strategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        }
        if (!enable.booleanValue() || strategyService == null || !strategyService.isStrategyFactor(getName())) {
            return t2;
        }
        Class<?> cls = t2.getClass();
        if (!cls.isPrimitive() && cls != Boolean.class && cls != Integer.class && cls != String.class && cls != Float.class && cls != Double.class) {
            value = (T) StrategyConvertHelper.getObjectStrategyValue(getName(), t2, z, z2);
        } else {
            LiveData<T> factor = strategyService.getFactor(getName(), (String) t2, z, z2);
            if (factor != null) {
                value = factor.getValue();
            }
        }
        return (value == null || value == NOT_SET.getValue()) ? t2 : value;
    }

    public SSettingKey(String str, Class<T> cls, String str2) {
        super(str, (Class) cls, str2);
    }

    public SSettingKey(String str, T t2, String str2) {
        super(str, t2, str2);
    }

    public SSettingKey(String str, Type type, T t2) {
        super(str, type, t2);
    }

    public SSettingKey(String str, T t2, String str2, String... strArr) {
        super(str, t2, str2, strArr);
    }

    public SSettingKey(String str, String str2, T t2, T t3) {
        super(str, str2, t2, t3);
    }

    public SSettingKey(String str, Class<T> cls, String str2, boolean z) {
        super(str, cls, str2, z);
    }

    public SSettingKey(String str, Class<T> cls, String str2, T t2, T t3) {
        super(str, cls, str2, t2, t3);
    }

    public SSettingKey(String str, String str2, T t2, T t3, String... strArr) {
        super(str, str2, t2, t3, strArr);
    }
}
