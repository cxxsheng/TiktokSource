package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646510sq6 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1646510sq6.class, "LIVE_LANDSCAPE_OPT_CONFIG", "getLIVE_LANDSCAPE_OPT_CONFIG()Lcom/bytedance/android/livesdk/config/LiveLandscapeOptConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_landscape_opt_config", new C07C1(), TypesJVMKt.getJavaType(Reflection.typeOf(C07C1.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
