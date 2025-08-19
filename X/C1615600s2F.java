package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0s2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615600s2F {
    public static final C1615600s2F LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final InterfaceC20885416hN LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1615600s2F.class, "layoutOptConfig", "getLayoutOptConfig()Lcom/bytedance/android/live/revlink/impl/settings/opt/model/RevLinkLayoutOptConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        C1615600s2F c1615600s2F = new C1615600s2F();
        LIZ = c1615600s2F;
        C0Q60 c0q60 = new C0Q60("revlink_layout_opt_config", C21248617yr.LIZLLL(InterfaceC20885416hN.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20885416hN.class)), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = readOnlyPropertyLIZ;
        LIZLLL = (InterfaceC20885416hN) readOnlyPropertyLIZ.getValue(c1615600s2F, kPropertyArr[0]);
    }
}
