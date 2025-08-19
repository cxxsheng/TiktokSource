package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671250QEm {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    public static final C1638030scQ LIZ() {
        return (C1638030scQ) LIZIZ.getValue(null, LIZ[0]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C671250QEm.class, "liveSmallGiftTrayComboCountUpperBound", "getLiveSmallGiftTrayComboCountUpperBound()Lcom/bytedance/android/livesdk/gift/configmodel/SmallGiftMessageConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_small_gift_tray_combo_count_upper_bound", new C1638030scQ(), TypesJVMKt.getJavaType(Reflection.typeOf(C1638030scQ.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
