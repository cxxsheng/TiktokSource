package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QFE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QFE {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QFE.class, "LIVE_GIFT_LYNX_EFFECT_CONTAINER_USE_ANNIEX", "getLIVE_GIFT_LYNX_EFFECT_CONTAINER_USE_ANNIEX()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C0QFE.class, "LIVE_GIFT_LYNX_EFFECT_CONTAINER_LOAD_AMAZING", "getLIVE_GIFT_LYNX_EFFECT_CONTAINER_LOAD_AMAZING()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_gift_lynx_effect_container_use_anniex", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_lynx_effect_container_load_amazing", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
