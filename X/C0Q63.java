package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q63, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q63 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;

    public static final boolean LIZ() {
        return ((Boolean) LIZLLL.getValue(null, LIZ[2])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0Q63.class, "INTERACT_FULLLINK_POINT_BLACKLIST", "getINTERACT_FULLLINK_POINT_BLACKLIST()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C0Q63.class, "MULTI_LINK_BASE_COMMON_WINDOW_LAYOUT_ENABLE", "getMULTI_LINK_BASE_COMMON_WINDOW_LAYOUT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C0Q63.class, "LIVE_LINKMIC_ONLINE_FLOAT_WINDOW_RTC_BACKUP_SWITCH", "getLIVE_LINKMIC_ONLINE_FLOAT_WINDOW_RTC_BACKUP_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("interact_fulllink_point_blacklist", new ArrayList(), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(String.class))))), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("multi_link_base_common_window_layout_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_linkmic_online_float_window_rtc_backup_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }
}
