package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20887216hf {
    public static final C20887216hf LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;

    public final InterfaceC20885816hR LIZ() {
        return (InterfaceC20885816hR) LIZLLL.getValue(this, LIZIZ[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20887216hf.class, "liveSceneGiftSyncConfigSetting", "getLiveSceneGiftSyncConfigSetting()Lcom/bytedance/android/livesdk/configmodel/LiveSceneGiftSyncConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20887216hf.class, "liveAiGiftAsyncSortConfig", "getLiveAiGiftAsyncSortConfig()Lcom/bytedance/android/live/revlink/impl/config/LiveGiftAsyncSortConfig;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20887216hf.class, "livePostPkUiThread", "getLivePostPkUiThread()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20887216hf.class, "connectionTypeGetOpt", "getConnectionTypeGetOpt()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        LIZIZ = kPropertyArr;
        LIZ = new C20887216hf();
        C0Q60 c0q60 = new C0Q60("live_scene_gift_sync_config_setting", C21248617yr.LIZLLL(InterfaceC20886016hT.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20886016hT.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_ai_gift_async_sort_config", C21248617yr.LIZLLL(InterfaceC20885816hR.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20885816hR.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q603 = new C0Q60("live_post_pk_thread", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_connection_type_get_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
    }
}
