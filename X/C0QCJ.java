package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QCJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QCJ {
    public static final C0QCJ LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0QCJ.class, "linkKmpWidgetFixPure", "getLinkKmpWidgetFixPure()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0QCJ.class, "linkKmpWidgetFixLeak", "getLinkKmpWidgetFixLeak()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2};
        LIZIZ = kPropertyArr;
        LIZ = new C0QCJ();
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("link_kmp_widget_fix_pure", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("link_kmp_widget_fix_leak", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
