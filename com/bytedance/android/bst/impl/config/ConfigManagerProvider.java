package com.bytedance.android.bst.impl.config;

import X.C1257660iiv;
import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.android.btm.api.util.LazySet;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class ConfigManagerProvider {
    public static final /* synthetic */ KProperty[] LIZ;
    public static C1257660iiv LIZIZ;
    public static final LazySet LIZJ;
    public static final ConfigManagerProvider LIZLLL;

    public final IBstConfigProvider LIZ() {
        return (IBstConfigProvider) LIZJ.getValue(this, LIZ[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ConfigManagerProvider.class), "configProvider", "getConfigProvider()Lcom/bytedance/android/bst/api/config/IBstConfigProvider;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZLLL = new ConfigManagerProvider();
        LIZJ = new LazySet(AFLambdaS348S0000000_50.get$arr$(35));
    }
}
