package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q64, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q64 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0Q64.class, "giftCoreInterfaceRequestParamCheckList", "getGiftCoreInterfaceRequestParamCheckList()Ljava/util/Map;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        C0Q60 c0q60 = new C0Q60("gift_core_interface_request_param_validation_check_list", mapEmptyMap, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class)))))), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
