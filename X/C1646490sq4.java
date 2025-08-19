package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646490sq4 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1646490sq4.class, "LIVE_ENABLE_GIFT_PANEL_HEIGHT_INCREASE", "getLIVE_ENABLE_GIFT_PANEL_HEIGHT_INCREASE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1646490sq4.class, "LIVE_GIFT_DEFAULT_SELECT_SWITCH", "getLIVE_GIFT_DEFAULT_SELECT_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C1646490sq4.class, "LIVE_GIFTPANEL_PROPERTY_EXPIRE_REMIND_II", "getLIVE_GIFTPANEL_PROPERTY_EXPIRE_REMIND_II()I", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C1646490sq4.class, "LIVE_GIFTPANEL_PROPERTY_UP_FLOW_OPEN", "getLIVE_GIFTPANEL_PROPERTY_UP_FLOW_OPEN()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_enable_gift_panel_height_increase", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool2 = Boolean.TRUE;
        C0Q60 c0q602 = new C0Q60("live_gift_default_select_switch", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_giftpanel_property_expire_remind_II", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("LIVE_GIFTPANEL_PROPERTY_UP_FLOW_OPEN", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
    }
}
