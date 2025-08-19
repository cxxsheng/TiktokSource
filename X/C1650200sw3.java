package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650200sw3 {
    public static final C1650200sw3 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static C1650480swV LJ;

    public static boolean LIZ() {
        return LJ.LIZIZ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1650200sw3.class, "LIVE_GIFT_PANEL_ANYA_OPT", "getLIVE_GIFT_PANEL_ANYA_OPT()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v3/helper/GiftPanelAnyaOptConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1650200sw3.class, "LIVE_GIFT_PANEL_VM_DELAY_DISPOSE", "getLIVE_GIFT_PANEL_VM_DELAY_DISPOSE()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2};
        LIZIZ = kPropertyArr;
        C1650200sw3 c1650200sw3 = new C1650200sw3();
        LIZ = c1650200sw3;
        C0Q60 c0q60 = new C0Q60("live_gift_panel_anya_opt", new C1650480swV(), TypesJVMKt.getJavaType(Reflection.typeOf(C1650480swV.class)), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = readOnlyPropertyLIZ;
        C0Q60 c0q602 = new C0Q60("live_gift_panel_vm_delay_dispose", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        LJ = (C1650480swV) readOnlyPropertyLIZ.getValue(c1650200sw3, kPropertyArr[0]);
    }
}
