package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671130QEa {
    public static final C671130QEa LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final InterfaceC20885216hL LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C671130QEa.class, "measureOptConfig", "getMeasureOptConfig()Lcom/bytedance/android/live/revlink/impl/settings/opt/model/PkMeasureOptConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        C671130QEa c671130QEa = new C671130QEa();
        LIZ = c671130QEa;
        C0Q60 c0q60 = new C0Q60("pk_measure_opt_config", C21248617yr.LIZLLL(InterfaceC20885216hL.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20885216hL.class)), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = readOnlyPropertyLIZ;
        LIZLLL = (InterfaceC20885216hL) readOnlyPropertyLIZ.getValue(c671130QEa, kPropertyArr[0]);
    }
}
