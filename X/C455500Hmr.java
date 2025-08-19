package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Message;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.PackageManagerEntry;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.bpea.entry.api.device.info.SubscriptionManagerEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455500Hmr implements WeakHandler.IHandler {
    public final WeakHandler a;
    public boolean b;
    public final AtomicBoolean c;
    public final Context d;

    public static Account[] LIZ(AccountManager accountManager, String str) {
        if (HeliosOptimize.shouldSkip(102501, accountManager)) {
            return accountManager.getAccountsByType(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102501, accountManager, objArr)) {
            return accountManager.getAccountsByType(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)[Landroid/accounts/Account;");
        extraInfo.setHashTokenValue(-976919473);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102501, "android/accounts/AccountManager", "getAccountsByType", accountManager, objArr, "android.accounts.Account[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccountsByType(str);
    }

    public C455500Hmr(Context context) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "UniqueIdTask_<init>_mHandler");
        this.a = weakHandler;
        this.c = new AtomicBoolean(false);
        this.d = context;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        C455600Hn1.LIZ();
        if (message.what == 1) {
            Object obj = message.obj;
            if (obj instanceof JSONObject) {
                LIZIZ((JSONObject) obj);
            }
        }
    }

    public final void LIZLLL(JSONObject jSONObject) {
        if (jSONObject == null || this.c.getAndSet(true)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("aweme_uniqueid_settings");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (AnonymousClass0117.LIZ) {
            C455600Hn1.LIZ();
            LIZIZ(jSONObjectOptJSONObject);
        } else {
            Message messageObtainMessage = this.a.obtainMessage(1);
            messageObtainMessage.obj = jSONObjectOptJSONObject;
            this.a.sendMessage(messageObtainMessage);
        }
    }

    public final void LIZIZ(JSONObject jSONObject) {
        InterfaceC455570Hmy interfaceC455570Hmy;
        if (this.b) {
            return;
        }
        this.b = true;
        C455610Hn2.LIZIZ(InterfaceC455100HmD.class, new InterfaceC455100HmD() { // from class: X.0Hmx
            @Override // X.InterfaceC455100HmD
            public final void LIZJ() {
            }

            @Override // X.InterfaceC455100HmD
            public void onEvent(String str, JSONObject jSONObject2) {
            }
        });
        C455520Hmt.LIZ.put(InterfaceC455580Hmz.class, new C455340Hmb(new C454420Hl7()));
        KevaSpAopHook.getSharedPreferences(this.d, "aweme_ug_data_sdk_setting", 0).edit().putBoolean("has_uploaded_aplist", true).apply();
        C455610Hn2.LIZIZ(InterfaceC455380Hmf.class, new InterfaceC455380Hmf() { // from class: X.0Hmu
            @Override // X.InterfaceC455380Hmf
            public final boolean isBasicMode() {
                return ComplianceServiceProvider.businessService().isGuestMode();
            }

            @Override // X.InterfaceC455380Hmf
            public final boolean isTeenMode() {
                return TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
            }

            @Override // X.InterfaceC455380Hmf
            public final boolean LJIIIIZZ() {
                if (ComplianceServiceProvider.businessService().appListPermissionManager().LIZJ() == 0) {
                    return true;
                }
                return false;
            }
        });
        ((InterfaceC455540Hmv) C455520Hmt.LIZ(InterfaceC455540Hmv.class)).LIZJ((Application) AppContextManager.INSTANCE.getApplicationContext());
        C455610Hn2.LIZIZ(InterfaceC455020Hm5.class, new InterfaceC455020Hm5() { // from class: X.0Hjs
            public static final TokenCert b = TokenCert.Companion.with("bpea-device_info");

            @Override // X.InterfaceC455020Hm5
            public final List LJI() {
                TokenCert tokenCert = b;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                PackageManagerEntry.Companion companion = PackageManagerEntry.Companion;
                PackageManager packageManager = applicationContext.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                List<PackageInfo> installedPackages = companion.getInstalledPackages(packageManager, 0, tokenCert);
                if (installedPackages == null) {
                    return null;
                }
                return TypeIntrinsics.asMutableList(installedPackages);
            }

            @Override // X.InterfaceC455020Hm5
            public final String LIZ(SubscriptionInfo subscriptionInfo) {
                return C455710HnC.LIZ(subscriptionInfo, b);
            }

            @Override // X.InterfaceC455020Hm5
            public final List<SubscriptionInfo> LIZIZ(SubscriptionManager subscriptionManager) {
                List<SubscriptionInfo> activeSubscriptionInfoList;
                TokenCert tokenCert = b;
                if (subscriptionManager != null && (activeSubscriptionInfoList = SubscriptionManagerEntry.Companion.getActiveSubscriptionInfoList(subscriptionManager, tokenCert)) != null) {
                    return TypeIntrinsics.asMutableList(activeSubscriptionInfoList);
                }
                return null;
            }

            @Override // X.InterfaceC455020Hm5
            public final int getNetworkType(TelephonyManager manager) {
                TokenCert tokenCert = b;
                Intrinsics.checkNotNullParameter(manager, "manager");
                Integer networkType = TelephonyManagerEntry.Companion.getNetworkType(manager, tokenCert);
                if (networkType != null) {
                    return networkType.intValue();
                }
                return -1;
            }

            @Override // X.InterfaceC455020Hm5
            public final Sensor getDefaultSensor(SensorManager sensorManager, int i) {
                TokenCert tokenCert = b;
                if (sensorManager != null) {
                    return SensorEntry.Companion.getDefaultSensor(sensorManager, i, tokenCert);
                }
                return null;
            }
        });
        ((InterfaceC455550Hmw) C455520Hmt.LIZ(InterfaceC455550Hmw.class)).LIZLLL(jSONObject);
        boolean zIsTeenModeOn = TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if ((zIsTeenModeOn || zIsGuestMode) && ABManager.getInstance().getIntValue(false, "quit_applist_when_teenmode_gestmode", 31744, 1) != 0) {
            return;
        }
        if ((!ComplianceServiceProvider.businessService().appListPermissionManager().LIZIZ() || ComplianceServiceProvider.businessService().appListPermissionManager().LIZJ() == 0) && (interfaceC455570Hmy = (InterfaceC455570Hmy) C455520Hmt.LIZ(InterfaceC455580Hmz.class)) != null) {
            interfaceC455570Hmy.LIZ(this.d);
        }
    }

    public final void LIZJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("aweme_uniqueid_settings", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gro3.UniqueIdTask", "saveSettings", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            jSONObject3.put("ug_xid", jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.gro3.UniqueIdTask", "saveSettings", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        KevaSpAopHook.getSharedPreferences(this.d, "aweme_ug_data_sdk_setting", 0).edit().putString("settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)).apply();
    }
}
