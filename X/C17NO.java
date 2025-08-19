package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17NO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NO {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C17NO.class, "ShareViewMinServiceCenterVersion", "getShareViewMinServiceCenterVersion()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C17NO.class, "ShareViewTriggerServiceCenterLoad", "getShareViewTriggerServiceCenterLoad()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C17NO.class, "ShareViewSharerSchema", "getShareViewSharerSchema()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C17NO.class, "ShareViewEnableStandaloneSharer", "getShareViewEnableStandaloneSharer()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C17NO.class, "ShareViewForceEnableStandaloneSharer", "getShareViewForceEnableStandaloneSharer()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("livesdk_share_view_min_service_center_version", "1.0.0.3745", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("livesdk_share_view_trigger_service_center_load", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("livesdk_share_view_sharer_schema", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_rank_list_douyin%2Fpages%2Fshare_view_sharer_speedy_v2%2Ftemplate.js&group=webcast_revenue&use_storage_group=1&mix_container_type=annie", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("livesdk_share_view_enable_standalone", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("livesdk_share_view_force_enable_standalone", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
    }
}
