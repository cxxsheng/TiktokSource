package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q6Q, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q6Q {
    public static final C0Q6Q LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    public final int LIZ() {
        return ((Number) LIZJ.getValue(this, LIZIZ[0])).intValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0Q6Q.class, "liveFlexActivityEntrance", "getLiveFlexActivityEntrance()I", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C0Q6Q();
        C0Q60 c0q60 = new C0Q60("live_flex_activity_entrance", 1, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), true);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
