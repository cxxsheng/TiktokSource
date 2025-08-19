package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0s2G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615610s2G {
    public static final C1615610s2G LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1615610s2G.class, "multiAnchorEnterMessagePostUiThread", "getMultiAnchorEnterMessagePostUiThread()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1615610s2G.class, "liveMultiAnchorRandomTeamLayoutEnable", "getLiveMultiAnchorRandomTeamLayoutEnable()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2};
        LIZIZ = kPropertyArr;
        LIZ = new C1615610s2G();
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("multi_anchor_enter_message_post_ui_thread", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_multilinker_random_team_layout_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
