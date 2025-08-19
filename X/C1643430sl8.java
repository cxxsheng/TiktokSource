package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643430sl8 {
    public static final C1643430sl8 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final InterfaceC1643440sl9 LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1643430sl8.class, "GIFT_ASSETS_FREQUENT_CALL_OPT", "getGIFT_ASSETS_FREQUENT_CALL_OPT()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v3/helper/GiftAssetsFrequentCallOpt;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        C1643430sl8 c1643430sl8 = new C1643430sl8();
        LIZ = c1643430sl8;
        C0Q60 c0q60 = new C0Q60("gift_assets_frequent_call_opt", C21248617yr.LIZLLL(InterfaceC1643440sl9.class), TypesJVMKt.getJavaType(Reflection.typeOf(InterfaceC1643440sl9.class)), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = readOnlyPropertyLIZ;
        InterfaceC1643440sl9 interfaceC1643440sl9 = (InterfaceC1643440sl9) readOnlyPropertyLIZ.getValue(c1643430sl8, kPropertyArr[0]);
        LIZLLL = interfaceC1643440sl9;
        LJ = interfaceC1643440sl9.getDelayDownLoadOpt();
        LJFF = interfaceC1643440sl9.getDisableDownloadMonitor();
        LJI = interfaceC1643440sl9.getEffectFilterOpt();
    }
}
