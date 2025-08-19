package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0szB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652140szB {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    public static final InterfaceC21218017tv LIZ() {
        return (InterfaceC21218017tv) LIZJ.getValue(null, LIZ[1]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1652140szB.class, "LIVE_GIFT_LIST_PAGING_CONFIG", "getLIVE_GIFT_LIST_PAGING_CONFIG()Lcom/bytedance/android/livesdk/gift/configmodel/GiftListPagingConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1652140szB.class, "LIVE_GIFT_BUFF_AND_DIY_CARD_CONFIG", "getLIVE_GIFT_BUFF_AND_DIY_CARD_CONFIG()Lcom/bytedance/android/livesdk/gift/platform/business/config/BuffAndDiyCardConfig;", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_gift_list_paging_config", C21248617yr.LIZLLL(InterfaceC1652580szt.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC1652580szt.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_buff_and_diy_card_config", C21248617yr.LIZLLL(InterfaceC21218017tv.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC21218017tv.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
