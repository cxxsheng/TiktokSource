package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.ArrayList;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q75, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q75 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;

    public static final boolean LIZ() {
        return ((Boolean) LIZLLL.getValue(null, LIZ[2])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0Q75.class, "multiAnchorCrossChannelCheckEnable", "getMultiAnchorCrossChannelCheckEnable()I", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C0Q75.class, "multiAnchorChannelTimer", "getMultiAnchorChannelTimer()I", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C0Q75.class, "pkTraceLogEnable", "getPkTraceLogEnable()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C0Q75.class, "linkMediaInfoChangeEnable", "getLinkMediaInfoChangeEnable()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C0Q75.class, "interactFullLinkPointBlackList", "getInteractFullLinkPointBlackList()Ljava/util/ArrayList;", 1);
        Reflection.property0(propertyReference0Impl5);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5};
        LIZ = kPropertyArr;
        Class cls = Integer.TYPE;
        C0Q60 c0q60 = new C0Q60("multi_anchor_cross_channel_check_enable", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("multi_anchor_cross_channel_backup_timer_duration", 8, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Boolean bool = Boolean.FALSE;
        Class cls2 = Boolean.TYPE;
        C0Q60 c0q603 = new C0Q60("pk_trance_log_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_link_media_info_change_callback_enable", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("interact_fulllink_point_blacklist", new ArrayList(), TypesJVMKt.getJavaType(Reflection.typeOf(ArrayList.class, KTypeProjection.Companion.invariant(Reflection.typeOf(String.class)))), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
    }
}
