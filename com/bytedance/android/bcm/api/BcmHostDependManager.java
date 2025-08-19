package com.bytedance.android.bcm.api;

import com.bytedance.android.btm.api.util.LazySet;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class BcmHostDependManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final LazySet LIZIZ;
    public static final LazySet LIZJ;
    public static final LazySet LIZLLL;
    public static final BcmHostDependManager LJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BcmHostDependManager.class), "bcmCheckerGeckoDepend", "getBcmCheckerGeckoDepend()Lcom/bytedance/android/bcm/api/depend/IResourceDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BcmHostDependManager.class), "bcmConfigGeckoDepend", "getBcmConfigGeckoDepend()Lcom/bytedance/android/bcm/api/depend/IResourceDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BcmHostDependManager.class), "expressRunner", "getExpressRunner()Lcom/bytedance/android/bcm/api/checker/IExpressionRunner;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LJ = new BcmHostDependManager();
        LIZIZ = new LazySet(AFLambdaS348S0000000_50.get$arr$(2));
        LIZJ = new LazySet(AFLambdaS348S0000000_50.get$arr$(3));
        LIZLLL = new LazySet(AFLambdaS348S0000000_50.get$arr$(4));
    }
}
