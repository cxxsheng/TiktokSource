package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QE0, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QE0 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QE0.class, "revenueFoldFixConfig", "getRevenueFoldFixConfig()Lcom/bytedance/android/live/revenue/common/settings/RevenueFoldFixConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_revenue_fold_fix_config", C21248617yr.LIZLLL(InterfaceC2424509Vg.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC2424509Vg.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
