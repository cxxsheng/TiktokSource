package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669040Q5z {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C669040Q5z.class, "LIVE_ROOM_MICSEAT_UNIFIED_ICON", "getLIVE_ROOM_MICSEAT_UNIFIED_ICON()Lcom/bytedance/android/livesdk/multilink/setting/model/InteractMicSeatConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C669040Q5z.class, "LIVE_MULTI_LINK_GUEST_PLAYER_VIEW_SEI_UPDATE_TIMEOUT_SWITCH_PREVIEW_V2", "getLIVE_MULTI_LINK_GUEST_PLAYER_VIEW_SEI_UPDATE_TIMEOUT_SWITCH_PREVIEW_V2()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_micseat_value_icon_unified", new C0Q62(), TypesJVMKt.getJavaType(Reflection.typeOf(C0Q62.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_multi_link_guest_player_view_sei_update_timeout_switch_preview_v2", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
