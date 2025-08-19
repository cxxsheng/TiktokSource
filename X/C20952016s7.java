package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16s7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20952016s7 {
    public static final C20952016s7 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;
    public static final ReadOnlyProperty LJIIIIZZ;
    public static final ReadOnlyProperty LJIIIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20952016s7.class, "multiAnchorEnableSelfMicPanel", "getMultiAnchorEnableSelfMicPanel()[Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20952016s7.class, "multiAnchorEnableMicPanel", "getMultiAnchorEnableMicPanel()[Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20952016s7.class, "multiAnchorEnlargeCountControl", "getMultiAnchorEnlargeCountControl()[Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20952016s7.class, "multiAnchorEnableAllEnlarge", "getMultiAnchorEnableAllEnlarge()Z", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20952016s7.class, "multiAnchorEnableSelfEnlarge", "getMultiAnchorEnableSelfEnlarge()Z", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C20952016s7.class, "multiAnchorBlockDigg", "getMultiAnchorBlockDigg()Z", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C20952016s7.class, "anchorLinkFullLayoutEnable", "getAnchorLinkFullLayoutEnable()Z", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C20952016s7.class, "multiAnchorEnlargeFrequenceControl", "getMultiAnchorEnlargeFrequenceControl()J", 0);
        Reflection.property1(propertyReference1Impl8);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        LIZIZ = kPropertyArr;
        LIZ = new C20952016s7();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        Class cls = Integer.TYPE;
        C0Q60 c0q60 = new C0Q60("multi_anchor_enable_self_mic_panel", new Integer[]{4, 5, 6, 7, 8, 9}, TypesJVMKt.getJavaType(Reflection.typeOf(Integer[].class, companion.invariant(Reflection.typeOf(cls)))), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("multi_anchor_enable_mic_panel", new Integer[]{3, 4, 5, 6, 7, 8, 9}, TypesJVMKt.getJavaType(Reflection.typeOf(Integer[].class, companion.invariant(Reflection.typeOf(cls)))), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("multi_anchor_enlarge_count_control", new Integer[]{4, 5, 6, 7, 8, 9}, TypesJVMKt.getJavaType(Reflection.typeOf(Integer[].class, companion.invariant(Reflection.typeOf(cls)))), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        Boolean bool = Boolean.TRUE;
        Class cls2 = Boolean.TYPE;
        C0Q60 c0q604 = new C0Q60("live_multilinker_focus_layout_in_all", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_multilinker_focus_layout_in_self", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("multi_anchor_block_digg", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_multilinker_large_layout", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("live_multilinker_focus_layout_action_interval", Long.valueOf(PageSessionHandleDelay.DEFAULT), TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
    }

    public final boolean LIZ(boolean z) {
        if (z) {
            return false;
        }
        return ((Boolean) LJIIIIZZ.getValue(this, LIZIZ[6])).booleanValue();
    }
}
