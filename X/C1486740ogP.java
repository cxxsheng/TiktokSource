package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0ogP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486740ogP {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1486740ogP.class, "LIVE_WITHDRAW_IDENTIFY_V3", "getLIVE_WITHDRAW_IDENTIFY_V3()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1486740ogP.class, "LIVE_MULTIPLE_CERT_DEAL", "getLIVE_MULTIPLE_CERT_DEAL()Lcom/bytedance/android/live/wallet/model/MultipleCertDealConfig;", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C1486740ogP.class, "DOUYIN_CERTIFICATION_URL", "getDOUYIN_CERTIFICATION_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C1486740ogP.class, "DIAMOND_BUY_USE_REVENUE_NETWORK_API", "getDIAMOND_BUY_USE_REVENUE_NETWORK_API()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_withdraw_identify_v3", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("multiple_cert_deal", new C1435000nKx(), TypesJVMKt.getJavaType(Reflection.typeOf(C1435000nKx.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("douyin_certification_url", "sslocal://webcast_webview?url=https%3a%2f%2fwebcast.amemv.com%2ffalcon%2fwebcast_douyin%2fpage%2fcertification%2findex.html%3fhide_nav_bar%3d1%26hide_status_bar%3d0%26status_bar_color%3dwhite%26enter_from%3dwallet&__live_platform__=webcast", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("diamond_buy_use_revenue_network_api", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
    }
}
