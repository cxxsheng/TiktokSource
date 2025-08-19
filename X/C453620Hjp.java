package X;

import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453620Hjp {
    @JvmStatic
    public static final Integer LIZ(Cert cert) {
        Object systemService = C442650HHg.LIZ().getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            return TelephonyManagerEntry.Companion.getNetworkType(telephonyManager, cert);
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager));
    }

    @JvmStatic
    public static final String LIZIZ(Cert cert) {
        Object systemService = C442650HHg.LIZ().getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            return TelephonyManagerEntry.Companion.getSimOperator(telephonyManager, cert);
        }
        if (!HeliosOptimize.shouldSkip(102021, telephonyManager)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(-755758800);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return (String) resultPreInvoke.getReturnValue();
                }
            }
        }
        return telephonyManager.getSimOperator();
    }

    @JvmStatic
    public static final void LIZJ(PhoneStateListener listener, int i, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object systemService = C442650HHg.LIZ().getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            TelephonyManagerEntry.Companion.listen(telephonyManager, listener, i, tokenCert);
            return;
        }
        if (!HeliosOptimize.shouldSkip(100913, telephonyManager)) {
            Object[] objArr = {listener, Integer.valueOf(i)};
            if (!HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
                extraInfo.setHashTokenValue(-1442481476);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        telephonyManager.listen(listener, i);
    }
}
