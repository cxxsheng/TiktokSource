package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QF6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QF6 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QF6.class, "networkBackPressureConfig", "getNetworkBackPressureConfig()Lcom/bytedance/android/live/revenue/platform/network/impl/BackPressureConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("revenue_network_request_backpressure_config", new C0QF7(), TypesJVMKt.getJavaType(Reflection.typeOf(C0QF7.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
