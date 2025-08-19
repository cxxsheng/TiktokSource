package com.bytedance.android.ecom.bcm.track.api;

import X.C212595181m;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class TrackHostDependManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final C212595181m LIZIZ;
    public static final C212595181m LIZJ;
    public static final TrackHostDependManager LIZLLL;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackHostDependManager.class), "settingDepend", "getSettingDepend()Lcom/bytedance/android/btm/api/depend/ISettingDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackHostDependManager.class), "experimentDepend", "getExperimentDepend()Lcom/bytedance/android/ecom/bcm/track/api/inner/IExperimentDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZLLL = new TrackHostDependManager();
        LIZIZ = new C212595181m(AFLambdaS348S0000000_50.get$arr$(216));
        LIZJ = new C212595181m(AFLambdaS348S0000000_50.get$arr$(215));
    }
}
