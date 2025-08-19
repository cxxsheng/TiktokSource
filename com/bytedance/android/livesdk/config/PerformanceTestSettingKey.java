package com.bytedance.android.livesdk.config;

import X.C937190aO2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes.dex */
public class PerformanceTestSettingKey<T> extends SettingKey<T> {
    public T mDefaultValue;

    @Override // com.bytedance.android.live.core.setting.SettingKey
    public T getValue() {
        Gson gson = C937190aO2.LIZ;
        return getDisableValue();
    }

    private T getDisableValue() {
        try {
            Class<?> cls = this.mDefaultValue.getClass();
            if (cls != Boolean.class && cls != Boolean.TYPE) {
                if (cls != Integer.class && cls != Integer.TYPE) {
                    if (cls != Long.class && cls != Long.TYPE) {
                        if (cls != Double.class && cls != Double.TYPE) {
                            if (cls != Float.class && cls != Float.TYPE) {
                                if (cls != String.class) {
                                    return null;
                                }
                                return "";
                            }
                            return (T) Float.valueOf(-1.0f);
                        }
                        return (T) Double.valueOf(-1.0d);
                    }
                    return (T) (-1L);
                }
                return (T) (-1);
            }
            return (T) Boolean.FALSE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.per8", "gdis4va", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public PerformanceTestSettingKey(String str, String str2, T t2, T t3) {
        super(str, str2, t2, t3);
        this.mDefaultValue = t2;
    }
}
