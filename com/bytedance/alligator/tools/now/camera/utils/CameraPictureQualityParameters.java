package com.bytedance.alligator.tools.now.camera.utils;

import X.C777830UWk;
import com.ss.android.ugc.aweme.closefriends.api.model.FakeDualCameraConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

/* loaded from: classes30.dex */
public final class CameraPictureQualityParameters {
    public static final CameraPictureQualityParameters LIZ = new CameraPictureQualityParameters();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(26));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(27));

    public static FakeDualCameraConfig LIZ() {
        return (FakeDualCameraConfig) LIZJ.getValue();
    }

    public static C777830UWk LIZIZ(boolean z, boolean z2) {
        return new C777830UWk(LIZ().LIZJ(), (int) (LIZ().LIZJ() * 1.3333334f), LIZ().LIZLLL(), (int) (LIZ().LIZLLL() * 1.3333334f), z, z2);
    }

    public static C777830UWk LIZJ(boolean z, boolean z2) {
        return new C777830UWk(LIZ().LIZJ(), (int) (LIZ().LIZJ() * 1.0f), LIZ().LIZLLL(), (int) (LIZ().LIZLLL() * 1.0f), z, z2);
    }
}
