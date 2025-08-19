package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.base.Oaid;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465900I8r {
    public static void LIZIZ(Context context, StringBuilder sb) {
        if (DeviceRegisterManager.isTouristMode()) {
            return;
        }
        String[] strArrLJIJJ = C453330HjM.LJIJJ(context);
        if (strArrLJIJJ != null && strArrLJIJJ.length > 0) {
            String strRelease = strArrLJIJJ[0];
            for (int i = 1; i < strArrLJIJJ.length; i++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(strArrLJIJJ[i]);
                strRelease = StringBuilderCache.release(sb2);
            }
            LIZ(sb, "sim_serial_number", strRelease);
        }
        LIZ(sb, "build_serial", C453330HjM.LJIJ(context));
    }

    public static void LIZ(StringBuilder sb, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (sb.toString().indexOf(63) < 0) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            sb.append(str);
            sb.append("=");
            sb.append(Uri.encode(str2));
        }
    }

    public static void LIZJ(Context context, C0I8X c0i8x, JSONObject jSONObject, boolean z, boolean z2) throws JSONException {
        String[] strArrLJFF;
        int length;
        boolean z3;
        if (!z2) {
            SharedPreferences sharedPreferencesLIZ = C0I8S.LIZ(context);
            DeviceRegisterManager.getMacAddressApiCallback();
            String strLJIILIIL = C453330HjM.LJIILIIL(context);
            try {
                String string = sharedPreferencesLIZ.getString("mac_addr", null);
                if (StringUtils.isEmpty(string)) {
                    if (!StringUtils.isEmpty(strLJIILIIL)) {
                        z3 = true;
                    }
                    z3 = false;
                } else {
                    if (!StringUtils.isEmpty(strLJIILIIL)) {
                        if (!string.equals(strLJIILIIL)) {
                            z3 = true;
                        }
                    } else {
                        strLJIILIIL = string;
                    }
                    z3 = false;
                }
                if (!StringUtils.isEmpty(strLJIILIIL) && !DeviceRegisterManager.isNewUserMode(context)) {
                    jSONObject.put("mc", strLJIILIIL);
                }
                if (z3) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
                    editorEdit.putString("mac_addr", strLJIILIIL);
                    editorEdit.commit();
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.DrHelperWithRegion", "uhea", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (c0i8x != null) {
                try {
                    String strLJI = ((C0I8W) c0i8x.LJ).LJI();
                    if (!StringUtils.isEmpty(strLJI)) {
                        jSONObject.put("udid", strLJI);
                    }
                    JSONArray jSONArrayLJIIJJI = c0i8x.LJIIJJI();
                    if (jSONArrayLJIIJJI != null && (length = jSONArrayLJIIJJI.length()) > 0) {
                        int i = 0;
                        while (true) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayLJIIJJI.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("id"))) {
                                jSONObject.put("udid_list", jSONArrayLJIIJJI);
                                break;
                            } else {
                                i++;
                                if (i >= length) {
                                    break;
                                }
                            }
                        }
                    }
                    String strLJ = ((C0I8W) c0i8x.LJ).LJ();
                    if (!StringUtils.isEmpty(strLJ)) {
                        jSONObject.put("serial_number", strLJ);
                    }
                    if (z && (strArrLJFF = ((C0I8W) c0i8x.LJ).LJFF()) != null) {
                        JSONArray jSONArray = new JSONArray();
                        for (String str : strArrLJFF) {
                            try {
                                jSONArray.put(new JSONObject().put("sim_serial_number", str));
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.dev4.ba.DrHelperWithRegion", "uhea", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                        jSONObject.put("sim_serial_number", jSONArray);
                    }
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.dev4.ba.DrHelperWithRegion", "uhea", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
            if (!DeviceRegisterManager.isNewUserMode(context)) {
                try {
                    String strLJIJ = C453330HjM.LJIJ(context);
                    if (!TextUtils.isEmpty(strLJIJ)) {
                        jSONObject.put("build_serial", strLJIJ);
                    }
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.dev4.ba.DrHelperWithRegion", "uhea", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
        }
        try {
            if (!StringUtils.isEmpty(NetUtil.getAliyunUuid())) {
                jSONObject.put("aliyun_uuid", NetUtil.getAliyunUuid());
            }
        } catch (Exception e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.dev4.ba.DrHelperWithRegion", "uhea", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
        }
        try {
            Map<String, String> oaid = Oaid.instance(context).getOaid(DeviceRegisterManager.getAdIdConfig().LIZIZ());
            if (oaid != null) {
                jSONObject.put("oaid", new JSONObject(oaid));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.DrHelperWithRegion", "uhea", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            jSONObject.put("oaid_may_support", Oaid.instance(context).maySupport());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.dev4.ba.DrHelperWithRegion", "uhea", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }
}
