package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670760QCp {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C670760QCp.class, "LIVE_GIFT_HARMONY_BIG_GIFT_DIALOG", "getLIVE_GIFT_HARMONY_BIG_GIFT_DIALOG()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C670760QCp.class, "HARMONY_ENABLE_GIFT_COMBO_NEW_STYLE", "getHARMONY_ENABLE_GIFT_COMBO_NEW_STYLE()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_gift_harmony_big_gift_dialog", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_gift_panel_harmony%2Fpages%2Fbig_gift_combo_dialog%2Ftemplate.js&enable_canvas=1&enable_canvas_optmize=1", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("harmony_enable_gift_combo_new_style", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
