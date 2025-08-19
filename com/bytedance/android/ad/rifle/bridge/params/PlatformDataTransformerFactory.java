package com.bytedance.android.ad.rifle.bridge.params;

import X.C1152880fzv;
import X.C1508080pEp;
import X.InterfaceC1515270pQQ;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class PlatformDataTransformerFactory {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final PlatformDataTransformerFactory LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PlatformDataTransformerFactory.class), "lynxDataTransformer", "getLynxDataTransformer()Lcom/bytedance/android/ad/rifle/bridge/params/IPlatformDataTransformer;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PlatformDataTransformerFactory.class), "webDataTransformer", "getWebDataTransformer()Lcom/bytedance/android/ad/rifle/bridge/params/WebDataTransformer;");
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LIZLLL = new PlatformDataTransformerFactory();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS329S0000000_31.get$arr$(9));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS329S0000000_31.get$arr$(10));
    }

    public static InterfaceC1515270pQQ LIZ(XBridgePlatformType xBridgePlatformType) {
        int i = C1152880fzv.LIZ[xBridgePlatformType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Lazy lazy = LIZJ;
                KProperty[] kPropertyArr = LIZ;
                return (C1508080pEp) lazy.getValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("platform ");
            sb.append(xBridgePlatformType.name());
            sb.append(" not supported");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        Lazy lazy2 = LIZIZ;
        KProperty[] kPropertyArr2 = LIZ;
        return (InterfaceC1515270pQQ) lazy2.getValue();
    }
}
