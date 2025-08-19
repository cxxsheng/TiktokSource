package X;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.BuildEntry;
import com.bytedance.bpea.entry.api.device.info.NetworkInterfaceEntry;
import com.bytedance.bpea.entry.api.device.info.SubscriptionInfoEntry;
import com.bytedance.bpea.entry.api.device.info.SubscriptionManagerEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.bpea.entry.api.device.info.WifiManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;

/* renamed from: X.0Hjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453570Hjk implements InterfaceC453340HjN {
    public final Context LIZ;
    public final C453610Hjo LIZIZ;
    public final C453590Hjm LIZJ;
    public final C453600Hjn LIZLLL;

    @Override // X.InterfaceC453340HjN
    public final String LJ() {
        return LJIIL(1);
    }

    @Override // X.InterfaceC453340HjN
    public final String LJFF() {
        return LJIIL(0);
    }

    @Override // X.InterfaceC453340HjN
    public final String LJIIIZ() {
        return LJIILIIL(1);
    }

    @Override // X.InterfaceC453340HjN
    public final String LJIIJ() {
        return LJIILIIL(0);
    }

    @Override // X.InterfaceC453340HjN
    public final Enumeration<NetworkInterface> getNetworkInterfaces() {
        try {
            return NetworkInterfaceEntry.getNetworkInterfaces(TokenCert.with("bpea-device_register_networkInterfaces_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gnetint25", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC453340HjN
    public final String getSerial() {
        try {
            return BuildEntry.getSerial(TokenCert.with("bpea-device_register_serial_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gser4", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC453340HjN
    public final List<SubscriptionInfo> LIZJ() {
        Context context;
        if (LIZ() != null && (context = this.LIZ) != null && EzPermission.isGranted(context, "android.permission.READ_PHONE_STATE")) {
            try {
                return SubscriptionManagerEntry.getActiveSubscriptionInfoList(LIZ(), TokenCert.with("bpea-device_register_activeSubscriptionInfoList_did"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gact2sub4ili", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // X.InterfaceC453340HjN
    public final String LIZLLL() {
        if (LIZ() == null) {
            return "";
        }
        try {
            return TelephonyManagerEntry.getNetworkOperatorName(LIZ(), TokenCert.with("bpea-device_register_NetworkOperatorName_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gnetope2na", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC453340HjN
    public final String LJII() {
        if (LIZ() == null) {
            return "";
        }
        try {
            return TelephonyManagerEntry.getSimCountIso(LIZ(), TokenCert.with("bpea-device_register_simregion_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gsim1cou6iso", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC453340HjN
    public final WifiInfo LJIIIIZZ() {
        if (LIZ() == null) {
            return null;
        }
        try {
            return WifiManagerEntry.getConnectionInfo(LIZ(), TokenCert.with("bpea-device_register_wifiinfo_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gcon12i", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC453340HjN
    public final String getDeviceId() {
        if (LIZ() == null) {
            return "";
        }
        try {
            return TelephonyManagerEntry.getDeviceId(LIZ(), TokenCert.with("bpea-device_register_deviceId_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gdevid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC453340HjN
    public final String getNetworkOperator() {
        if (LIZ() == null) {
            return "";
        }
        try {
            return TelephonyManagerEntry.getNetworkOperator(LIZ(), TokenCert.with("bpea-device_register_NetworkOperator_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gnetope2", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC453340HjN
    public final byte[] LIZIZ(NetworkInterface networkInterface) {
        if (networkInterface == null) {
            return null;
        }
        try {
            return NetworkInterfaceEntry.getHardwareAddress(networkInterface, TokenCert.with("bpea-device_register_hardwareAddress_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gharadd", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC453340HjN
    public final String LJI(WifiInfo wifiInfo) {
        try {
            return WifiInfoEntry.getMacAddress(wifiInfo, TokenCert.with("bpea-device_register_mac_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gmacadd", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC453340HjN
    public final String LJIIJJI(WifiInfo wifiInfo) {
        if (wifiInfo == null) {
            return "";
        }
        try {
            return WifiInfoEntry.getSSID(wifiInfo, TokenCert.with("bpea-device_register_ssid_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gssid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC453340HjN
    public final String LIZ(SubscriptionInfo subscriptionInfo) {
        if (Build.VERSION.SDK_INT >= 30) {
            return "";
        }
        try {
            return SubscriptionInfoEntry.getIccId(subscriptionInfo, TokenCert.with("bpea-device_register_IccId_did"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "giccid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final String LJIIL(int i) {
        if (LIZ() != null && Build.VERSION.SDK_INT >= 26) {
            try {
                return TelephonyManagerEntry.getImei(LIZ(), i, TokenCert.with("bpea-device_register_imei_did"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gime", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    public final String LJIILIIL(int i) {
        if (LIZ() != null && Build.VERSION.SDK_INT >= 26) {
            try {
                return TelephonyManagerEntry.getMeid(LIZ(), i, TokenCert.with("bpea-device_register_Meid_did"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "gmei1", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Hjm] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Hjn] */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, android.net.wifi.WifiManager] */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, android.telephony.TelephonyManager] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, android.telephony.SubscriptionManager] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Hjl, X.0Hjo] */
    public C453570Hjk(Context context, boolean z) {
        ?? r1 = new AbstractC453580Hjl<TelephonyManager>() { // from class: X.0Hjo
            /* JADX WARN: Type inference failed for: r0v3, types: [android.telephony.TelephonyManager, java.lang.Object] */
            @Override // X.AbstractC453580Hjl
            public final TelephonyManager LIZIZ() {
                Context context2 = this.LIZLLL.LIZ;
                if (context2 != null) {
                    return context2.getSystemService("phone");
                }
                return null;
            }
        };
        this.LIZIZ = r1;
        this.LIZJ = new AbstractC453580Hjl<WifiManager>() { // from class: X.0Hjm
            /* JADX WARN: Type inference failed for: r0v4, types: [android.net.wifi.WifiManager, java.lang.Object] */
            @Override // X.AbstractC453580Hjl
            public final WifiManager LIZIZ() {
                Context context2 = this.LIZLLL.LIZ;
                if (context2 != null) {
                    return context2.getApplicationContext().getSystemService("wifi");
                }
                return null;
            }
        };
        this.LIZLLL = new AbstractC453580Hjl<SubscriptionManager>() { // from class: X.0Hjn
            @Override // X.AbstractC453580Hjl
            public final SubscriptionManager LIZIZ() {
                Context context2 = this.LIZLLL.LIZ;
                if (context2 != null) {
                    return SubscriptionManager.from(context2);
                }
                return null;
            }
        };
        this.LIZ = context;
        if (z && context != null) {
            try {
                r1.LIZJ = (TelephonyManager) context.getSystemService("phone");
                r1.LIZ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.sen", "pre", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                C453590Hjm c453590Hjm = this.LIZJ;
                c453590Hjm.LIZJ = (WifiManager) this.LIZ.getApplicationContext().getSystemService("wifi");
                c453590Hjm.LIZ = true;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.u.sta5.sen", "pre", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                C453600Hjn c453600Hjn = this.LIZLLL;
                c453600Hjn.LIZJ = SubscriptionManager.from(this.LIZ);
                c453600Hjn.LIZ = true;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.u.sta5.sen", "pre", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
