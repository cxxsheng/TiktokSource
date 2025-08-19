package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.14wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20470614wf {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;

    public static final boolean LIZ() {
        return ((Boolean) LIZIZ.getValue(null, LIZ[0])).booleanValue();
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LIZLLL.getValue(null, LIZ[2])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C20470614wf.class, "LIVE_ASSETS_MANAGER_READ_SETTING_OPTIMIZE", "getLIVE_ASSETS_MANAGER_READ_SETTING_OPTIMIZE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C20470614wf.class, "LIVE_GIFT_MULTI_ASSET_FAST_PLAY_ENABLE", "getLIVE_GIFT_MULTI_ASSET_FAST_PLAY_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C20470614wf.class, "LIVE_GIFT_H265_RESOURCE_ENABLE", "getLIVE_GIFT_H265_RESOURCE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C20470614wf.class, "LIVE_GIFT_SUPER_IMAGE_RESOLUTION_ENABLE", "getLIVE_GIFT_SUPER_IMAGE_RESOLUTION_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C20470614wf.class, "LIVE_ASSET_CANCEL_DOWNLOAD_STORAGE_POOL", "getLIVE_ASSET_CANCEL_DOWNLOAD_STORAGE_POOL()I", 1);
        Reflection.property0(propertyReference0Impl5);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_assets_manager_read_setting_optimize", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool2 = Boolean.FALSE;
        C0Q60 c0q602 = new C0Q60("live_gift_multi_asset_fast_play_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("gift_h265_resource_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_gift_265_super_resource_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_asset_cancel_download_storage_pool", -1, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
    }
}
