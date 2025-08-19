package com.bytedance.alligator.tools.now.camera.utils;

import X.C1770770w4W;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@SettingsKey("familiar_now_camera_android_config")
/* loaded from: classes30.dex */
public final class NowCameraAndroidSettings {
    public static final NowCameraAndroidSettings LIZ = new NowCameraAndroidSettings();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS333S0000000_35.get$arr$(30));

    public static C1770770w4W LIZ() {
        return (C1770770w4W) LIZIZ.getValue();
    }
}
