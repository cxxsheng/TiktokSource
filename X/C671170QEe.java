package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671170QEe {
    public static final C671170QEe LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C671170QEe.class, "livePkToolbarRedDotSetting", "getLivePkToolbarRedDotSetting()I", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C671170QEe();
        C0Q60 c0q60 = new C0Q60("live_pk_show_reddot", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
