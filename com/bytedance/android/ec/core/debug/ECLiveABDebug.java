package com.bytedance.android.ec.core.debug;

import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECLiveABDebug {
    public static final ECLiveABDebug INSTANCE = new ECLiveABDebug();

    public final <T> T getLiveSettingsValue(String key, T defaultValue, Function0<? extends T> origin) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(origin, "origin");
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService == null || (t2 = (T) eCLocalService.getLiveSettingsValue(key, defaultValue, origin)) == null) {
            return origin.invoke();
        }
        return t2;
    }
}
