package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18WZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WZ {
    public static ExecutorService LIZIZ;
    public static ExecutorService LIZJ;
    public static long LIZLLL;
    public static volatile C21360018bj LJI;
    public static Context LJII;
    public static C18X5 LJIIIIZZ;
    public static int LJIIIZ;
    public static volatile String LJIIL;
    public static C18TM LJIILLIIL;
    public static C18TP LJJIIJ;
    public static InterfaceC21334018Ud LJJIIJZLJL;
    public static C21339018Wb LJJIIZI;
    public static volatile Drawable LJJIJ;
    public static C21346918Zc LJJIJIIJI;
    public static volatile InterfaceC21348718Zu LJJIJIIJIL;
    public static volatile C18OO LJJIJIL;
    public static InterfaceC21332318Tm LJJIJL;
    public static C18X8 LJJIL;
    public static C18X9 LJJIZ;
    public static final String LIZ = String.valueOf(3013452);
    public static boolean LJ = false;
    public static volatile boolean LJFF = false;
    public static volatile boolean LJIIJ = false;
    public static volatile boolean LJIIJJI = false;
    public static volatile long LJIILIIL = 864000000;
    public static volatile boolean LJIILJJIL = true;
    public static boolean LJIILL = true;
    public static boolean LJIIZILJ = false;
    public static int LJIJ = 1;
    public static boolean LJIJI = true;
    public static long LJIJJ = 2000;
    public static long LJIJJLI = 2000;
    public static boolean LJIL = false;
    public static boolean LJJ = true;
    public static boolean LJJI = false;
    public static boolean LJJIFFI = false;
    public static boolean LJJII = false;
    public static long LJJIII = 0;
    public static final int LJJIIZ = -1;
    public static final List<InterfaceC21357518bK> LJJIJLIJ = new CopyOnWriteArrayList();

    public static C21360018bj LIZ() {
        if (LJI == null) {
            LJI = new C21360018bj();
        }
        return LJI;
    }

    public static ExecutorService LIZIZ() {
        if (LIZJ == null) {
            LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        return LIZJ;
    }

    public static InterfaceC21348718Zu LIZJ() {
        if (LJJIJIIJIL == null) {
            LJJIJIIJIL = new InterfaceC21348718Zu() { // from class: X.0HGm
                @Override // X.InterfaceC21348718Zu
                public final String LIZJ(TelephonyManager telephonyManager) {
                    if (telephonyManager != null) {
                        return telephonyManager.getNetworkOperator();
                    }
                    return null;
                }

                @Override // X.InterfaceC21348718Zu
                public final int getNetworkType(TelephonyManager telephonyManager) {
                    if (telephonyManager != null) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager);
                    }
                    return 0;
                }

                @Override // X.InterfaceC21348718Zu
                public final String LIZ(TelephonyManager telephonyManager) {
                    if (telephonyManager != null) {
                        if (!HeliosOptimize.shouldSkip(102047, telephonyManager)) {
                            Object[] objArr = new Object[0];
                            if (!HeliosOptimize.shouldSkip(102047, telephonyManager, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                                extraInfo.setHashTokenValue(304598508);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return (String) resultPreInvoke.getReturnValue();
                                }
                                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                                heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, networkOperatorName, extraInfo, true);
                                return networkOperatorName;
                            }
                        }
                        return telephonyManager.getNetworkOperatorName();
                    }
                    return null;
                }

                @Override // X.InterfaceC21348718Zu
                public final boolean LIZIZ(SensorEventListener listener, SensorManager sensorManager, int i, int i2) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, i);
                    if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor == null) {
                        return false;
                    }
                    if (!HeliosOptimize.shouldSkip(100700, sensorManager)) {
                        Object[] objArr = {listener, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, Integer.valueOf(i2)};
                        if (!HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                            extraInfo.setHashTokenValue(1937941234);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                            }
                        }
                    }
                    return sensorManager.registerListener(listener, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, i2);
                }
            };
        }
        return LJJIJIIJIL;
    }

    public static C21339018Wb LIZLLL() {
        if (LJJIIZI == null) {
            LJJIIZI = C21339018Wb.LIZ(null);
        }
        return LJJIIZI;
    }

    public static boolean LJ() {
        String strLIZIZ = LIZ().LIZIZ();
        if (strLIZIZ != null) {
            if (strLIZIZ.equals("2329") || strLIZIZ.equals("568863") || strLIZIZ.equals("299467")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
