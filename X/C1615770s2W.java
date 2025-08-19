package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0s2W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615770s2W {
    public static final C1615770s2W LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    public final boolean LIZ() {
        return ((Boolean) LJ.getValue(this, LIZIZ[2])).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1615770s2W.class, "livePkChorusPerformanceLimit", "getLivePkChorusPerformanceLimit()F", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1615770s2W.class, "livePkEnableChorus", "getLivePkEnableChorus()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1615770s2W.class, "livePkChorusMuteBackupEnable", "getLivePkChorusMuteBackupEnable()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        LIZIZ = kPropertyArr;
        LIZ = new C1615770s2W();
        C0Q60 c0q60 = new C0Q60("live_pk_chorus_performance_limit", Float.valueOf(7.02f), TypesJVMKt.getJavaType(Reflection.typeOf(Float.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("live_pk_enable_chorus", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_pk_chorus_mute_back_up_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }
}
