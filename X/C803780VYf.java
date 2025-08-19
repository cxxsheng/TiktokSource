package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import com.ss.android.badger.AccountBadger;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONObject;

/* renamed from: X.0VYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803780VYf implements InterfaceC802610VTs {
    public static volatile C803780VYf LIZJ;
    public static JSONObject LIZLLL;
    public final Context LIZ;
    public SharedPreferences LIZIZ;

    @Override // X.InterfaceC802610VTs
    public final JSONObject LIZ() {
        try {
            JSONObject jSONObjectLJFF = LJFF();
            if (jSONObjectLJFF != null) {
                return jSONObjectLJFF.optJSONObject("onekey_login_config");
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountSettingsManager", "getOnekeyLoginConfig", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // X.InterfaceC802610VTs
    public final JSONObject LJFF() {
        JSONObject jSONObject = LIZLLL;
        if (jSONObject != null) {
            return jSONObject;
        }
        Context context = this.LIZ;
        if (this.LIZIZ == null && context != null) {
            this.LIZIZ = KevaSpAopHook.getSharedPreferences(context, "account_sdk_settings_sp", 0);
        }
        SharedPreferences sharedPreferences = this.LIZIZ;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("account_sdk_settings", "{}");
            C0VYC.LIZLLL("BDAccountSettingsManager", O.C("getAccountSettingsConfig read from sp: ", string));
            try {
                LIZLLL = new JSONObject(string);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.im.BDAccountSettingsManager", "getAccountSettingsConfig", "java/lang/Throwable", ProfileManager.VERSION);
                C0VYC.LIZJ("BDAccountSettingsManager", "parse settings failed", th);
            }
        } else {
            C0VYC.LIZIZ("BDAccountSettingsManager", "getAccountSettingsConfig sp is null");
        }
        return LIZLLL;
    }

    public C803780VYf(Context context) {
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig == null) {
            this.LIZ = context.getApplicationContext();
        } else {
            this.LIZ = tTAccountConfig.getApplicationContext();
        }
    }

    public static InterfaceC802610VTs LJIIIIZZ(Context context) {
        if (LIZJ == null) {
            synchronized (C803780VYf.class) {
                if (LIZJ == null) {
                    LIZJ = new C803780VYf(context);
                }
            }
        }
        return LIZJ;
    }

    public final void LJIIIZ(JSONObject jSONObject) {
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        SharedPreferences.Editor editorEdit;
        try {
            StringBuilder sb = new StringBuilder("updateSettings: settingsJson=");
            if (jSONObject != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C0VYC.LIZ("BDAccountSettingsManager", sb.toString());
            if (jSONObject != null) {
                if (!jSONObject.has("data") || (jSONObject = jSONObject.optJSONObject("data")) != null) {
                    if (jSONObject.has("app")) {
                        jSONObject = jSONObject.optJSONObject("app");
                    } else {
                        if (jSONObject.has("settings")) {
                            jSONObject = jSONObject.optJSONObject("settings");
                        }
                        if (!jSONObject.has("sdk_key_accountSDK") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_accountSDK")) != null) {
                            C0VYC.LIZ("BDAccountSettingsManager", "updateSettings has account config, config length: " + jSONObjectOptJSONObject.length());
                            LIZLLL = jSONObjectOptJSONObject;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                                Context context = this.LIZ;
                                if (this.LIZIZ == null && context != null) {
                                    this.LIZIZ = KevaSpAopHook.getSharedPreferences(context, "account_sdk_settings_sp", 0);
                                }
                                SharedPreferences sharedPreferences = this.LIZIZ;
                                if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                                    editorEdit.putString("account_sdk_settings", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    editorEdit.apply();
                                }
                            }
                            if (C0VYY.LIZ() && TTTokenManager.LIZ) {
                                C0VZ8 c0vz8LJII = C0VZ8.LJII();
                                c0vz8LJII.getClass();
                                c0vz8LJII.LJJIII("settings_update", new C803790VYg(c0vz8LJII));
                            }
                            C440300H8f.LIZ();
                            AccountBadger.LIZ();
                            return;
                        }
                    }
                    if (jSONObject == null) {
                        return;
                    }
                    if (!jSONObject.has("sdk_key_accountSDK")) {
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountSettingsManager", "uset1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
