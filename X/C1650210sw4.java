package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650210sw4 {
    public static final C1650210sw4 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static C1650070svq LIZLLL;

    public static boolean LIZ() {
        return LIZLLL.LJI();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1650210sw4.class, "giftPanelUILoadOptConfig", "getGiftPanelUILoadOptConfig()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v3/helper/GiftPanelUILoadOptConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C1650210sw4();
        C0Q60 c0q60 = new C0Q60("gift_panel_ui_load_opt_config", new C1901910zU2(), TypesJVMKt.getJavaType(Reflection.typeOf(C1901910zU2.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZLLL = (C1650070svq) GiftPreloadSettingsKt.LIZIZ.getValue(null, GiftPreloadSettingsKt.LIZ[0]);
    }
}
