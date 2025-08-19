package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QCX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QCX {
    public static final C0QCX LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    public final boolean LIZ() {
        return ((Boolean) LIZJ.getValue(this, LIZIZ[0])).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0QCX.class, "livePkApiTokenEnable", "getLivePkApiTokenEnable()Z", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C0QCX();
        C0Q60 c0q60 = new C0Q60("live_pk_api_token_enable", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
