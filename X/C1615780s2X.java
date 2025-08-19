package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0s2X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615780s2X {
    public static final C1615780s2X LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static InterfaceC20879316gO LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1615780s2X.class, "jankOptConfig", "getJankOptConfig()Lcom/bytedance/android/live/revlink/impl/settings/opt/model/RevLinkJankOptConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        C1615780s2X c1615780s2X = new C1615780s2X();
        LIZ = c1615780s2X;
        C0Q60 c0q60 = new C0Q60("revenue_link_jank_opt_config", C21248617yr.LIZLLL(InterfaceC20879316gO.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20879316gO.class)), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = readOnlyPropertyLIZ;
        LIZLLL = (InterfaceC20879316gO) readOnlyPropertyLIZ.getValue(c1615780s2X, kPropertyArr[0]);
    }
}
