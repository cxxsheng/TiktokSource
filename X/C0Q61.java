package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q61, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q61 {
    public static final C0Q61 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0Q61.class, "printRequestLayout", "getPrintRequestLayout()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0Q61.class, "printPkMeasureDuration", "getPrintPkMeasureDuration()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2};
        LIZIZ = kPropertyArr;
        C0Q61 c0q61 = new C0Q61();
        LIZ = c0q61;
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("pk_measure_debug_print_request_layout", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = readOnlyPropertyLIZ;
        C0Q60 c0q602 = new C0Q60("pk_measure_debug_print_duration", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        ReadOnlyProperty readOnlyPropertyLIZ2 = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        LIZLLL = readOnlyPropertyLIZ2;
        ((Boolean) readOnlyPropertyLIZ.getValue(c0q61, kPropertyArr[0])).booleanValue();
        ((Boolean) readOnlyPropertyLIZ2.getValue(c0q61, kPropertyArr[1])).booleanValue();
    }
}
