package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646470sq2 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;

    static {
        String str;
        String str2;
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1646470sq2.class, "LIVE_RECHARGE_PATH_OPT", "getLIVE_RECHARGE_PATH_OPT()I", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1646470sq2.class, "LIVE_SEND_GIFT_CHECK_DIAMOND", "getLIVE_SEND_GIFT_CHECK_DIAMOND()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C1646470sq2.class, "VS_SEND_GIFT_FAIL_DIALOG_URL", "getVS_SEND_GIFT_FAIL_DIALOG_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C1646470sq2.class, "SEND_GIFT_FAIL_DIALOG_URL", "getSEND_GIFT_FAIL_DIALOG_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C1646470sq2.class, "SEND_GIFT_NOTFANS_DIALOG_ISOPEN", "getSEND_GIFT_NOTFANS_DIALOG_ISOPEN()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C1646470sq2.class, "GIFT_PANEL_INCOME_TO_COIN_OPTIMIZE", "getGIFT_PANEL_INCOME_TO_COIN_OPTIMIZE()Z", 1);
        Reflection.property0(propertyReference0Impl6);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_recharge_path_opt", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q602 = new C0Q60("live_send_gift_check_diamond", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        if (C1641000shD.LIZ()) {
            str = "https://s3.bytecdn.cn/ies/live/webcast_lynx_douyin/h5/pages/fansclub_vs/popup/index.html";
        } else {
            str = "https://s3.bytecdn.cn/ies/live/webcast_lynx_huoshan/h5/pages/fansclub_vs/popup/index.html";
        }
        C0Q60 c0q603 = new C0Q60("vs_send_gift_failed_not_fans_url", str, TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        if (C1641000shD.LIZ()) {
            str2 = "https://webcast.amemv.com/falcon/webcast_douyin/page/fansclub_2020/fansclub_popup/index.html";
        } else {
            str2 = "https://webcast.huoshan.com/falcon/webcast_huoshan/page/fansclub_popup/index.html";
        }
        C0Q60 c0q604 = new C0Q60("send_gift_failed_not_fans_url", str2, TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("send_gift_notfans_dialog_isopen", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("gift_panel_income_to_coin_optimize", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
    }
}
