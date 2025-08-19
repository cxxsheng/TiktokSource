package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C1627510sLS;
import X.C951570alE;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class RealTimeChorusGlobalDataContext extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS413S0000000_53.get$arr$(102));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RealTimeChorusGlobalDataContext.class, "realTimeChorusAdminService", "getRealTimeChorusAdminService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RealTimeChorusGlobalDataContext.class, "userInfoCenter", "getUserInfoCenter()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RealTimeChorusGlobalDataContext.class, "subWidgetManager", "getSubWidgetManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }
}
