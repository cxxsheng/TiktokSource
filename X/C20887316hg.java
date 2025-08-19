package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20887316hg {
    public static final C20887316hg LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20887316hg.class, "roomLoadOptConfig", "getRoomLoadOptConfig()Lcom/bytedance/android/live/revlink/impl/settings/live/model/RevLinkRoomLoadOptConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20887316hg.class, "linkAnchorProfilePreciseExperiment", "getLinkAnchorProfilePreciseExperiment()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20887316hg.class, "linkAnchorProfileOptConsumeLevel", "getLinkAnchorProfileOptConsumeLevel()I", 0);
        Reflection.property1(propertyReference1Impl3);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        LIZIZ = kPropertyArr;
        LIZ = new C20887316hg();
        C0Q60 c0q60 = new C0Q60("revlink_room_load_opt_config", C21248617yr.LIZLLL(InterfaceC20880416gZ.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC20880416gZ.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("link_anchor_profile_precise_experiment", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("link_anchor_profile_opt_consume_level", -100, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }
}
