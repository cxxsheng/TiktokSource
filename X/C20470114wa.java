package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.14wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20470114wa {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C20470114wa.class, "LIVE_INCENTIVE_INCOME_EXCHANGE_UI_STYLE", "getLIVE_INCENTIVE_INCOME_EXCHANGE_UI_STYLE()I", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C20470114wa.class, "LIVE_INCENTIVE_INCOME_EXCHANGE_PANEL_SCHEME", "getLIVE_INCENTIVE_INCOME_EXCHANGE_PANEL_SCHEME()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C20470114wa.class, "LIVE_INCENTIVE_INCOME_EXCHANGE_TAX_SAVING", "getLIVE_INCENTIVE_INCOME_EXCHANGE_TAX_SAVING()I", 1);
        Reflection.property0(propertyReference0Impl3);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3};
        LIZ = kPropertyArr;
        Class cls = Integer.TYPE;
        C0Q60 c0q60 = new C0Q60("live_incentive_income_exchange_ui_style", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_incentive_income_exchange_panel_scheme", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Frevenue_exchange_douyin%2Fpages%2Fexchange_panel%2Ftemplate.js&type=popup&height_percent=55&width_percent=100&gravity=bottom&enable_latch=1", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_incentive_income_exchange_tax_saving", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }
}
